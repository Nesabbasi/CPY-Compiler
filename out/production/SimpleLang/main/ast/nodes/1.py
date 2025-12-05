import os

def collect_java_files_and_write(folder_path, output_filename):
    java_files = [f for f in os.listdir(folder_path) if f.endswith(".java") and os.path.isfile(os.path.join(folder_path, f))]
    
    if not java_files:
        return

    with open(output_filename, "w", encoding="utf-8") as outfile:
        for file in java_files:
            file_path = os.path.join(folder_path, file)
            outfile.write(f"\n\n// ===== File: {file_path} =====\n")
            try:
                with open(file_path, "r", encoding="utf-8") as infile:
                    outfile.write(infile.read())
            except Exception as e:
                print(f"Could not read {file_path}: {e}")

    print(f"Wrote contents of {folder_path} to {output_filename}")

# Go through all folders including the root (current) directory
for root, dirs, files in os.walk("."):
    folder_name = os.path.basename(root) if os.path.basename(root) else "root"
    output_file = f"{folder_name}_output.txt"
    collect_java_files_and_write(root, output_file)
