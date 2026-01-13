import os

def analyze_package_depth(source_path):
    depths = []
    for root, dirs, files in os.walk(source_path):
        for file in files:
            if file.endswith('.java'):
                relative_path = os.path.relpath(root, source_path)
                depth = relative_path.count(os.sep)
                depths.append(depth)
    
    return {
        'avg_depth': sum(depths) / len(depths),
        'max_depth': max(depths),
        'min_depth': min(depths)
    }

debug_depth = analyze_package_depth('../../output/output-debug/sources')
release_depth = analyze_package_depth('../../output/output-full/sources')
print(f"Package depth reduction: {debug_depth['avg_depth']:.1f} → {release_depth['avg_depth']:.1f}")
# Target: <2.0 average depth for well-obfuscated apps
