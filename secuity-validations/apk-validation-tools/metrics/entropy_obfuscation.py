from collections import Counter
import math
import re
import os

def extract_identifiers(source_path):
    """
    Extract all class names, method names, and field names from decompiled Java code
    """
    identifiers = []
    
    for root, dirs, files in os.walk(source_path):
        for file in files:
            if file.endswith('.java'):
                file_path = os.path.join(root, file)
                
                try:
                    with open(file_path, 'r', encoding='utf-8', errors='ignore') as f:
                        content = f.read()
                        
                        # Extract class names from file names
                        class_name = file[:-5]  # Remove .java
                        identifiers.append(class_name)
                        
                        # Extract method names (simple pattern)
                        # Matches: public/private/protected ... methodName(
                        method_pattern = r'(?:public|private|protected|static|final|\s)+[\w<>\[\]]+\s+(\w+)\s*\('
                        methods = re.findall(method_pattern, content)
                        identifiers.extend(methods)
                        
                        # Extract field names (simple pattern)
                        # Matches: private/public Type fieldName;
                        field_pattern = r'(?:public|private|protected|static|final|\s)+[\w<>\[\]]+\s+(\w+)\s*[;=]'
                        fields = re.findall(field_pattern, content)
                        identifiers.extend(fields)
                        
                except Exception as e:
                    # Skip files that can't be read
                    continue
    
    # Filter out common Java keywords and very short names
    keywords = {'public', 'private', 'protected', 'static', 'final', 'class', 
                'void', 'return', 'if', 'else', 'for', 'while', 'new', 'this',
                'super', 'int', 'String', 'boolean', 'long', 'double', 'float'}
    
    filtered_identifiers = [id for id in identifiers 
                           if id not in keywords and len(id) > 0]
    
    return filtered_identifiers

def calculate_entropy(identifiers):
    """Calculate Shannon entropy of identifier distribution"""
    freq = Counter(identifiers)
    total = len(identifiers)
    entropy = -sum((count/total) * math.log2(count/total) 
                   for count in freq.values())
    return entropy
# Extract identifiers from decompiled code
release_identifiers = extract_identifiers('../../output/output-full/sources')
entropy = calculate_entropy(release_identifiers)
print(f"Identifier entropy: {entropy:.2f} bits")
# Higher entropy = better obfuscation
# Target: >3.5 bits for good obfuscation
