#!/usr/bin/env python3
"""
APK Obfuscation Validation Tool
Run this on your LOCAL MACHINE after decompiling APKs with JADX

Usage:
    python3 validate_obfuscation.py
    
Directory structure expected:
    apk/
    ├── app-debug-no-obfuscation.apk
    ├── app-release-full.apk
    ├── app-release-minimal.apk
    apk-validation-tools/
    ├── dex-tools-v2.4/
    ├── jd-gui-osx-1.6.6/
    └── validate_obfuscation.py (this file)
    output/
    ├── output-debug/sources/
    ├── output-full/sources/
    └── output-minimal/sources/
"""

import os
import sys
from pathlib import Path
import subprocess

def analyze_obfuscation(debug_path, release_path, build_type="release"):
    """
    Compare debug and release builds to verify obfuscation
    
    Args:
        debug_path: Path to decompiled debug APK sources
        release_path: Path to decompiled release APK sources
        build_type: Type of build being analyzed (for display)
    
    Returns:
        bool: True if obfuscation is effective
    """
    print(f"🔍 Analyzing {build_type} build obfuscation...\n")
    
    # Extract class names from debug build
    debug_classes = set()
    debug_file_count = 0
    
    for root, dirs, files in os.walk(debug_path):
        for file in files:
            if file.endswith('.java'):
                debug_file_count += 1
                class_name = file[:-5]  # Remove .java extension
                debug_classes.add(class_name)
    
    print(f"📊 Debug build: {debug_file_count} Java files found")
    print(f"📊 Unique class names: {len(debug_classes)}\n")
    
    # Check for these names in release build
    exposed_classes = []
    release_file_count = 0
    obfuscated_count = 0
    
    for root, dirs, files in os.walk(release_path):
        for file in files:
            if file.endswith('.java'):
                release_file_count += 1
                class_name = file[:-5]
                
                # Count obfuscated classes (single letter or very short names)
                if len(class_name) <= 2:
                    obfuscated_count += 1
                
                # Check if this class name exists in debug AND is meaningful (>2 chars)
                if class_name in debug_classes and len(class_name) > 2:
                    exposed_classes.append(class_name)
    
    print(f"📊 {build_type.capitalize()} build: {release_file_count} Java files found")
    print(f"📊 Obfuscated classes (1-2 char names): {obfuscated_count}")
    print(f"📊 Obfuscation rate: {(obfuscated_count/release_file_count*100):.1f}%\n")
    
    # Report results
    if exposed_classes:
        print(f"⚠️  WARNING: {len(exposed_classes)} classes NOT obfuscated!\n")
        print("Exposed classes (showing first 30):")
        for i, cls in enumerate(exposed_classes[:30], 1):
            print(f"  {i:2d}. {cls}")
        
        if len(exposed_classes) > 30:
            print(f"  ... and {len(exposed_classes) - 30} more")
        
        print(f"\n❌ {build_type.upper()} OBFUSCATION VALIDATION FAILED")
        print("Action required: Review your ProGuard rules\n")
        
        # Common exposed classes that are expected
        expected_exposed = {'BuildConfig', 'R', 'Manifest'}
        unexpected = [cls for cls in exposed_classes if cls not in expected_exposed]
        
        if unexpected:
            print(f"⚠️  {len(unexpected)} unexpected exposed classes (excluding BuildConfig, R, Manifest)")
        
        return False
    else:
        print("✅ SUCCESS: No recognizable class names found")
        print(f"✅ {build_type.upper()} OBFUSCATION VALIDATION PASSED")
        return True

def analyze_package_structure(debug_path, release_path, build_type="release"):
    """Analyze package depth to verify flattening"""
    print("\n" + "="*70)
    print(f"📦 Analyzing {build_type} package structure...\n")
    
    def get_depth_stats(path):
        depths = []
        packages = set()
        
        for root, dirs, files in os.walk(path):
            for file in files:
                if file.endswith('.java'):
                    relative_path = os.path.relpath(root, path)
                    depth = relative_path.count(os.sep)
                    depths.append(depth)
                    
                    # Extract package name
                    if relative_path != '.':
                        packages.add(relative_path)
        
        if not depths:
            return 0, 0, 0, 0
        
        return {
            'avg': sum(depths) / len(depths),
            'max': max(depths),
            'min': min(depths),
            'packages': len(packages)
        }
    
    debug_stats = get_depth_stats(debug_path)
    release_stats = get_depth_stats(release_path)
    
    print(f"Debug build:")
    print(f"  • Average depth: {debug_stats['avg']:.2f} levels")
    print(f"  • Max depth:     {debug_stats['max']} levels")
    print(f"  • Packages:      {debug_stats['packages']}\n")
    
    print(f"{build_type.capitalize()} build:")
    print(f"  • Average depth: {release_stats['avg']:.2f} levels")
    print(f"  • Max depth:     {release_stats['max']} levels")
    print(f"  • Packages:      {release_stats['packages']}\n")
    
    reduction = ((debug_stats['avg'] - release_stats['avg']) / debug_stats['avg'] * 100)
    print(f"Depth reduction: {reduction:.1f}%")
    
    if release_stats['avg'] < 2.0:
        print("✅ Excellent: Package structure is well flattened")
    elif release_stats['avg'] < debug_stats['avg']:
        print("⚠️  Fair: Some flattening occurred but could be better")
    else:
        print("❌ Poor: Package structure not flattened")
    
    # Save structure to text file
    structure_file = f"structure-{build_type}.txt"
    save_structure(release_path, structure_file)
    print(f"\n📄 Structure saved to: {structure_file}")

def save_structure(path, output_file):
    """Save directory structure to text file"""
    with open(output_file, 'w') as f:
        for root, dirs, files in os.walk(path):
            level = root.replace(path, '').count(os.sep)
            indent = ' ' * 2 * level
            f.write(f'{indent}{os.path.basename(root)}/\n')
            subindent = ' ' * 2 * (level + 1)
            for file in files:
                if file.endswith('.java'):
                    f.write(f'{subindent}{file}\n')

def check_string_exposure(apk_path, build_type="release"):
    """Check for exposed sensitive strings"""
    print("\n" + "="*70)
    print(f"🔤 Checking {build_type} APK for sensitive string exposure...\n")
    
    if not os.path.exists(apk_path):
        print(f"⚠️  APK not found: {apk_path}")
        print("Skipping string analysis...\n")
        return
    
    # Extract strings
    try:
        result = subprocess.run(
            ['strings', apk_path],
            capture_output=True,
            text=True,
            timeout=30
        )
        
        strings_output = result.stdout.lower()  # Case-insensitive search
        
        # Search for potentially sensitive patterns
        sensitive_patterns = {
            'HTTP URLs': 'http://',
            'HTTPS URLs': 'https://',
            'API endpoints': 'api.',
            'API keys': 'api_key',
            'API key (alt)': 'apikey',
            'Tokens': 'token',
            'Bearer tokens': 'bearer',
            'Passwords': 'password',
            'Secrets': 'secret',
            'AWS keys': 'akia',
            'Private keys': 'private_key',
            'Database': 'database',
            'SQL': 'select ',
        }
        
        findings = {}
        for pattern_name, pattern in sensitive_patterns.items():
            count = strings_output.count(pattern)
            if count > 0:
                findings[pattern_name] = count
        
        if findings:
            print("⚠️  Potentially sensitive strings found:")
            for pattern_name, count in sorted(findings.items(), key=lambda x: x[1], reverse=True):
                print(f"  • {pattern_name:20s}: {count:3d} occurrences")
            print("\n⚠️  Recommendation: Implement string encryption for sensitive data")
        else:
            print("✅ No obvious sensitive strings found")
            
    except FileNotFoundError:
        print("⚠️  'strings' command not found.")
        print("   Install binutils:")
        print("   • Ubuntu/Debian: sudo apt-get install binutils")
        print("   • macOS: brew install binutils")
        print("   • Windows: Use WSL or Git Bash with binutils")
    except subprocess.TimeoutExpired:
        print("⚠️  String extraction timed out (APK too large)")
    except Exception as e:
        print(f"⚠️  Could not analyze strings: {e}")

def compare_builds():
    """Compare all three build variants"""
    print("\n" + "="*70)
    print("📊 COMPARATIVE ANALYSIS\n")
    
    builds = {
        'debug': 'output/output-debug/sources',
        'minimal': 'output/output-minimal/sources',
        'full': 'output/output-full/sources'
    }
    
    stats = {}
    for build_name, path in builds.items():
        if os.path.exists(path):
            file_count = sum(1 for root, dirs, files in os.walk(path) 
                           for file in files if file.endswith('.java'))
            short_names = sum(1 for root, dirs, files in os.walk(path) 
                            for file in files 
                            if file.endswith('.java') and len(file[:-5]) <= 2)
            stats[build_name] = {
                'files': file_count,
                'obfuscated': short_names,
                'rate': (short_names/file_count*100) if file_count > 0 else 0
            }
    
    if stats:
        print(f"{'Build Type':<15} {'Files':>8} {'Obfuscated':>12} {'Rate':>8}")
        print("-" * 70)
        for build_name, data in stats.items():
            print(f"{build_name.capitalize():<15} {data['files']:>8} "
                  f"{data['obfuscated']:>12} {data['rate']:>7.1f}%")

def main():
    """Main validation workflow"""
    print("="*70)
    print("        APK OBFUSCATION VALIDATION TOOL")
    print("="*70 + "\n")
    
    # Define paths based on your directory structure
    base_dir = Path.cwd()
    apk_dir = base_dir.parent / "apk"
    output_dir = base_dir.parent / "output"
    
    # APK paths
    debug_apk = apk_dir / "app-debug-no-obfuscation.apk"
    minimal_apk = apk_dir / "app-release-minimal.apk"
    full_apk = apk_dir / "app-release-full.apk"
    
    # Decompiled source paths
    debug_sources = output_dir / "output-debug" / "sources"
    minimal_sources = output_dir / "output-minimal" / "sources"
    full_sources = output_dir / "output-full" / "sources"
    
    # Check if decompiled sources exist
    missing_sources = []
    if not debug_sources.exists():
        missing_sources.append(("debug", debug_apk, "output-debug"))
    if not minimal_sources.exists():
        missing_sources.append(("minimal", minimal_apk, "output-minimal"))
    if not full_sources.exists():
        missing_sources.append(("full", full_apk, "output-full"))
    
    if missing_sources:
        print("❌ Missing decompiled sources!\n")
        print("Please decompile APKs first using JADX:\n")
        
        jadx_path = base_dir / "jadx" / "bin" / "jadx"
        if not jadx_path.exists():
            jadx_path = "../jadx/bin/jadx"  # Alternative path
        
        for build_type, apk_path, output_name in missing_sources:
            rel_apk = apk_path.relative_to(base_dir.parent)
            print(f"  # Decompile {build_type} build:")
            print(f"  {jadx_path} -d ../output/{output_name} ../{rel_apk}\n")
        
        sys.exit(1)
    
    print("✅ All decompiled sources found\n")
    print("="*70 + "\n")
    
    # Validate minimal obfuscation
    print("🔵 VALIDATING MINIMAL OBFUSCATION BUILD")
    print("="*70)
    minimal_valid = analyze_obfuscation(
        str(debug_sources), 
        str(minimal_sources),
        "minimal"
    )
    analyze_package_structure(
        str(debug_sources),
        str(minimal_sources),
        "minimal"
    )
    check_string_exposure(str(minimal_apk), "minimal")
    
    print("\n" + "="*70 + "\n")
    
    # Validate full obfuscation
    print("🟢 VALIDATING FULL OBFUSCATION BUILD")
    print("="*70)
    full_valid = analyze_obfuscation(
        str(debug_sources),
        str(full_sources),
        "full"
    )
    analyze_package_structure(
        str(debug_sources),
        str(full_sources),
        "full"
    )
    check_string_exposure(str(full_apk), "full")
    
    # Comparative analysis
    compare_builds()
    
    # Final summary
    print("\n" + "="*70)
    print("                    VALIDATION SUMMARY")
    print("="*70)
    
    print(f"\n{'Build Type':<20} {'Status':<15} {'Recommendation'}")
    print("-" * 70)
    
    print(f"{'Minimal Obfuscation':<20} ", end="")
    if minimal_valid:
        print(f"{'✅ PASSED':<15} Use for testing/QA")
    else:
        print(f"{'⚠️  NEEDS WORK':<15} Review ProGuard rules")
    
    print(f"{'Full Obfuscation':<20} ", end="")
    if full_valid:
        print(f"{'✅ PASSED':<15} Ready for production")
    else:
        print(f"{'❌ FAILED':<15} Fix before release!")
    
    print("\n" + "="*70)
    
    if full_valid:
        print("\n✅ Overall: PASSED - Obfuscation is effective")
        print("   Ready for production release")
        sys.exit(0)
    else:
        print("\n❌ Overall: FAILED - Obfuscation needs improvement")
        print("   Review ProGuard rules before releasing")
        sys.exit(1)

if __name__ == "__main__":
    main()