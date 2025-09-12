# batch_file_creator.py
content = """@echo off
start notepad.exe
start calc.exe
"""

with open("my_batch.bat", "w", encoding="utf-8") as f:
    f.write(content)

print("my_batch.bat created successfully!")
