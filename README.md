# Chipher Library

## What it is

CipherLibrary is a simple Java library for performing encryption and hashing operations.

## Installation

To use this library in your project, clone this repository and build the project using Maven:

```bash
git clone https://github.com/your-username/CipherLibrary.git
cd CipherLibrary
mvn clean install
```

Then, you can add the dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>org.cipherLibrary</groupId>
    <artifactId>CipherLibrary</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Methods

The library is divided into two main classes: `AESCipherLibrary` and `HashingLibrary`.

### AESCipherLibrary

This class provides methods for encryption and decryption using the AES algorithm.

- **`generarClaveSecretaAES(String... semilla)`**: Generates a 128-bit AES secret key. Optionally, you can pass a seed as a `String` to generate a deterministic key.

- **`cifrarAES(String mensaje, SecretKey clave)`**: Encrypts a `String` using an AES secret key. It returns the encrypted message as a byte array (`byte[]`).

- **`decifrarAES(byte[] mensajeCifrado, SecretKey clave)`**: Decrypts a byte array (`byte[]`) using an AES secret key. It returns the original message as a `String`.

### HashingLibrary

This class provides methods for generating hashes using the SHA-256 algorithm.

- **`hash(String input)`**: Generates a SHA-256 hash from a `String`. It returns the hash as a byte array (`byte[]`).

- **`toHexString(byte[] bytes)`**: Converts a byte array (`byte[]`) to its hexadecimal `String` representation.

## Technology Stack

*   **Language**: `Java 17`
*   **Build Tool**: `Maven`

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.