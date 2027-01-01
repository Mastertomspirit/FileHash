# FileHash

[![GitHub Release](https://img.shields.io/github/v/release/Mastertomspirit/FileHash?style=flat&logo=github)](https://github.com/Mastertomspirit/FileHash/releases/latest)
[![Java 25](https://img.shields.io/badge/Java-25-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![CI Build](https://img.shields.io/github/actions/workflow/status/Mastertomspirit/FileHash/build.yaml?branch=main&label=Build&style=flat&logo=githubactions&logoColor=white)](https://github.com/Mastertomspirit/FileHash/actions/workflows/build.yaml)
[![License: GPL-3.0-or-later](https://img.shields.io/badge/License-GPL--3.0--or--later-blue?style=flat&logo=gnu&logoColor=white)](LICENSE)

A lightweight, cross-platform desktop application for computing and verifying file checksums against a reference hash value. Built with Java Swing and native system file dialogs, FileHash keeps integrity checks quick and straightforward without command-line overhead.

## Features

- **Multiple Hash Algorithms:** Compute and compare checksums using **MD5**, **SHA**, **SHA-2**, and **SHA-3**.
- **Reference Comparison:** Paste an expected hash value to check directly whether a file matches.
- **Customizable Appearance:** Switch the **background** and **color scheme** directly within the application.
- **Modern Swing Interface:** Clean layout with a custom title bar, reliable window dragging across multiple displays, and the bundled **Love Ya Like A Sister** font (`LoveYaLikeASister-Regular.ttf`) for consistent appearance across operating systems.
- **Native System File Dialogs:** Uses the operating system's native file picker (via LWJGL/NFD) on Windows and Linux.
- **Transparent Build Info:** Release packages include an `info.xml` file documenting version, Java runtime, OS, Git commit, and GPG signing metadata.

## Screenshots

<div align="center">
	<img src="config/img/filehash-default.webp" title="FileHash app with default font" alt="Default font" width=300 height=175 />&emsp;
	<img src="config/img/filehash-green.webp" title="FileHash app with green fong" alt="Green font" width=300 height=175 />
</div>

## Getting Started (Users)

Download the latest release archive for your platform from the [Releases](https://github.com/Mastertomspirit/FileHash/releases/latest) page:

- **Application Image (`filehash-image`):** Self-contained bundle with its own runtime—no separate Java installation required.
  - **Windows (`.zip`):** Extract the archive and run `filehash.exe` directly from the extracted folder.
  - **Linux (`.tar.gz`):** Extract the archive and run `bin/filehash` inside the extracted folder.
- **JAR + Runtime (`filehash-jar`):** Contains `filehash.jar` alongside the bundled `jlink` runtime image (plus `filehash.jar.asc` when signed).

> [!NOTE]
> When running the JAR directly, you must grant native access and add the LWJGL native modules:
>
> ```bash
> ./bin/java --enable-native-access=org.lwjgl,org.lwjgl.nfd --add-modules=org.lwjgl.natives,org.lwjgl.nfd.natives -jar filehash.jar
> ```
>
> *On Windows, use `.\bin\java.exe` instead of `./bin/java`.*

### Platform Notes

- **Build Environment:** Prebuilt release artifacts are compiled on **Windows 11** and **Debian Trixie** *(see the bundled `info.xml` for full OS, JVM, and Git build metadata)*.
- **Linux:** Native file dialogs require an active desktop session with system **GLib/GTK** libraries. Distributions older than Debian Trixie may run into library compatibility differences (e.g., `glibc`).
- **File Dialog Behavior:** Native OS dialogs use the operating system's default folder memory, sorting, and grouping without application-specific file filters.

### Verifying Downloads

**Always verify every downloaded file before extracting or running it** to confirm its integrity and authenticity. Release artifacts ship with detached ASCII-armored GPG signatures (`.asc`) signed with the author's key:

- **Owner:** `The Spirit <thespirit@spiritscorp.network>`
- **Key ID:** `4946A1BD46D461AD`
- **Fingerprint:** `568C 24CF 3DCC 522D CF3C 585A 4946 A1BD 46D4 61AD`
- **Algorithm:** `ED25519`

1. Import the author's public key *(once)* over an encrypted keyserver connection:

  ```bash
  gpg --keyserver hkps://keys.openpgp.org --recv-keys 4946A1BD46D461AD
  ```

2. Verify the downloaded file against its matching `.asc` signature:

  ```bash
  gpg --verify <file>.asc <file>
  ```

Make sure the output reports a **`Good signature`** matching the fingerprint `568C 24CF 3DCC 522D CF3C 585A 4946 A1BD 46D4 61AD` *(a warning that the key is not certified with a trusted signature is normal until you trust it locally — what matters is the exact fingerprint match)*. **Do not extract or run the file if verification fails or reports a bad signature.**

---

## Building from Source (Keynotes)

### Requirements

- **JDK 25** (including `jlink` and `jpackage`)
- **Maven 3.9+** (or the included `./mvnw` wrapper)
- **Git** (for commit metadata in `info.xml`)

### Standard Build & Tests

| Task | Command |
| :--- | :--- |
| Compile & run unit tests | `./mvnw clean test` |
| Build JAR, `jlink` runtime, `jpackage` image & archives | `./mvnw -DskipTests=true clean package` |
| Run unit + integration tests (`failsafe`) | `./mvnw verify` |
| Build signed release artifacts | See [sign with wrapper](config/sign-with-wrapper.md) for secure signing |

*Set `JPACKAGE_HOME` to a JDK 25 installation with `jpackage` when required by your environment.*

### Output Locations

- Modular JAR: `target/filehash.jar` *(requires LWJGL dependencies on the module path)*
- Runtime image: `target/maven-jlink/classifiers/runtime` (attached archive: `target/filehash-runtime.zip`)
- Release bundles & archives: `target/filehash-<version>/jar/` and `target/filehash-<version>/image/`
- GPG signatures: `target/*.asc` (`filehash.jar.asc` is also copied into the `jar` bundle)
- Build metadata: `info.xml` (bundled in both package outputs)
- Dependency trees: `target/filehash-dependency-tree.txt` (`compile`) & `target/failsafe-dependency-tree.txt` (`integration-test`)
- License header checks run automatically during `validate`.

### Skipping Steps

```bash
./mvnw -Dlicense.skip=true -DskipTests=true -DskipITs=true -Dgpg.skip=false package
```

##### Defaults:

- `-DskipTests=false` – skip Surefire unit tests
- `-DskipITs=false` – skip Failsafe integration tests
- `-Dgpg.skip=true` – skip GPG signing *(default)*
- `-Dlicense.skip=false` – skip license-header validation
- `-Dmaven.test.skip=false` – skip compiling and running tests

## License

FileHash is distributed under the **GNU General Public License, version 3 or later**. See [LICENSE](LICENSE) for full details.