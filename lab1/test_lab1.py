import unittest
import os
from lab1 import read_file

class TestReadFile(unittest.TestCase):

    def setUp(self):
        self.test_file = "test_message.txt"
        with open(self.test_file, "w", encoding="utf-8") as f:
            f.write("Hello, World!\nThis is a test file.")

    def tearDown(self):
        if os.path.exists(self.test_file):
            os.remove(self.test_file)

    def test_read_existing_file(self):
        content = read_file(self.test_file)
        self.assertIn("Hello, World!", content)

    def test_file_not_found(self):
        with self.assertRaises(FileNotFoundError):
            read_file("no_such_file.txt")

if __name__ == "__main__":
    unittest.main()
