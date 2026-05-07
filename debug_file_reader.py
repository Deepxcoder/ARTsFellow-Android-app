import os

file_path = r"D:\Application\Antigravity data\ARTsFellow Android app\app\src\main\java\com\artsfellow\app\presentation\account\ProfileScreen.kt"
output_path = r"D:\Application\Antigravity data\ARTsFellow Android app\debug_profile_screen.txt"

if os.path.exists(file_path):
    with open(file_path, 'r') as f:
        lines = f.readlines()
    with open(output_path, 'w') as f:
        for i, line in enumerate(lines):
            f.write(f"{i+1}: {line}")
    print(f"File written to {output_path}")
else:
    print(f"File not found: {file_path}")
