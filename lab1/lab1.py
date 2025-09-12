import sys
sys.stdout.reconfigure(encoding="utf-8")

def read_file(file_path: str) -> str:
    try:
        with open(file_path, "r", encoding="utf-8") as file:
            content = file.read()
            print("Файл амжилттай уншлаа!\n")
            print(content)
            return content
    except FileNotFoundError:
        raise FileNotFoundError("Файл олдсонгүй: " + file_path)
    except PermissionError:
        raise PermissionError("Файлд хандах зөвшөөрөлгүй: " + file_path)
    except Exception as e:
        raise Exception(f"Алдаа гарлаа: {e}")

file = input("Файлаа оруулна уу.\n")

read_file(file)
