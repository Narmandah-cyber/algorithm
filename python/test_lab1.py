import unittest
import os
from cryptography.hazmat.primitives.asymmetric import rsa
from lab1 import hash_file, sign_file, verify_file  # import from your checker.py


MAIN_FILE = "main.txt"
TESTER_FILE = "tester.txt"


class TestReadFile(unittest.TestCase):

    def setUp(self):
        with open(MAIN_FILE, "w") as f:
            f.write("Hello, world!")
        with open(TESTER_FILE, "w") as f:
            f.write("Hello, world!")

    def test_matching_files(self):
        main_md5 = hash_file(MAIN_FILE, "MD5")
        tester_md5 = hash_file(TESTER_FILE, "MD5")
        self.assertEqual(main_md5, tester_md5, "MD5 hashes should match")

        main_sha256 = hash_file(MAIN_FILE, "SHA-256")
        tester_sha256 = hash_file(TESTER_FILE, "SHA-256")
        self.assertEqual(main_sha256, tester_sha256, "SHA-256 hashes should match")

    def test_different_files(self):
        # Overwrite tester.txt with different content
        with open(TESTER_FILE, "w") as f:
            f.write("Goodbye!")

        main_md5 = hash_file(MAIN_FILE, "MD5")
        tester_md5 = hash_file(TESTER_FILE, "MD5")
        self.assertNotEqual(main_md5, tester_md5, "MD5 hashes should NOT match")

        main_sha256 = hash_file(MAIN_FILE, "SHA-256")
        tester_sha256 = hash_file(TESTER_FILE, "SHA-256")
        self.assertNotEqual(main_sha256, tester_sha256, "SHA-256 hashes should NOT match")

    def test_signature_verification(self):
        key_pair = rsa.generate_private_key(
            public_exponent=65537,
            key_size=2048,
        )

        signature = sign_file(MAIN_FILE, key_pair)

        self.assertTrue(verify_file(MAIN_FILE, signature, key_pair.public_key()))

        with open(TESTER_FILE, "w") as f:
            f.write("Tampered content")

        self.assertFalse(verify_file(TESTER_FILE, signature, key_pair.public_key()))


if __name__ == "__main__":
    unittest.main()
