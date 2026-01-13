import re
import os

def analyze_obfuscation(debug_path, release_path):
    # Extract class names from debug build
    debug_classes = set()
    for root, dirs, files in os.walk(debug_path):
        for file in files:
            if file.endswith('.java'):
                debug_classes.add(file[:-5])  # Remove .java extension
    
    # Check for these names in release build
    exposed_classes = []
    for root, dirs, files in os.walk(release_path):
        for file in files:
            if file.endswith('.java'):
                class_name = file[:-5]
                if class_name in debug_classes and len(class_name) > 2:
                    exposed_classes.append(class_name)
    
    if exposed_classes:
        print(f"WARNING: {len(exposed_classes)} classes not obfuscated:")
        for cls in exposed_classes[:10]:  # Show first 10
            print(f"  - {cls}")
    else:
        print("✓ No recognizable class names found")
    
    return len(exposed_classes) == 0

# Usage - Fixed paths based on your directory structure
is_obfuscated = analyze_obfuscation(
    '../output/output-debug/sources',
    '../output/output-full/sources'
)