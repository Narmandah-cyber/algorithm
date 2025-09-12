import hashlib
from cryptography.hazmat.primitives.asymmetric import rsa, padding
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.backends import default_backend


def hash_file(file_path, algorithm):
    """Hash a file with the given algorithm (MD5, SHA-256)."""
    with open(file_path, "rb") as f:
        file_bytes = f.read()
    if algorithm.lower() == "md5":
        h = hashlib.md5()
    elif algorithm.lower() in ["sha-256", "sha256"]:
        h = hashlib.sha256()
    else:
        raise ValueError("Unsupported algorithm: " + algorithm)
    h.update(file_bytes)
    return h.hexdigest()


def sign_file(file_path, private_key):
    """Sign a file with RSA private key using SHA256."""
    with open(file_path, "rb") as f:
        file_bytes = f.read()
    signature = private_key.sign(
        file_bytes,
        padding.PKCS1v15(),
        hashes.SHA256()
    )
    return signature


def verify_file(file_path, signature, public_key):
    """Verify file signature with RSA public key using SHA256."""
    with open(file_path, "rb") as f:
        file_bytes = f.read()
    try:
        public_key.verify(
            signature,
            file_bytes,
            padding.PKCS1v15(),
            hashes.SHA256()
        )
        return True
    except Exception:
        return False


def main():
    file1 = input("Enter a main file: ").strip()

    # Generate RSA key pair
    key_pair = rsa.generate_private_key(
        public_exponent=65537,
        key_size=2048,
        backend=default_backend()
    )

    private_key = key_pair
    public_key = key_pair.public_key()

    signature = sign_file(file1, private_key)

    main_md5 = hash_file(file1, "MD5")
    main_sha256 = hash_file(file1, "SHA-256")

    print("Main MD5:     ", main_md5)
    print("Main SHA-256: ", main_sha256)

    file2 = input("Enter a test file: ").strip()

    tester_md5 = hash_file(file2, "MD5")
    tester_sha256 = hash_file(file2, "SHA-256")

    print("Tester MD5:   ", tester_md5)
    print("Tester SHA-256:", tester_sha256)

    valid = verify_file(file2, signature, public_key)
    print("Signature valid for test file?", valid)


if __name__ == "__main__":
    main()
