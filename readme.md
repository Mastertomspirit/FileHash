# FileHash

A small Swing application for checking the hash of a file against a reference value. It supports MD5, SHA, SHA-2, and SHA-3 algorithms.

## Requirements

- Java 25 for JVM builds.
- GraalVM for JDK 25 with Native Image for native executables.
- Maven 3.9 or newer.
- Git for build metadata.
- Native Image also needs the platform toolchain: Visual Studio/MSVC on Windows and the usual Native Image prerequisites on Linux.

## JVM build

```bash
mvn clean verify
```

The JAR is written to `target/filehash-1.2.0-SNAPSHOT.jar` and can be started with:

```bash
java -jar target/filehash-1.2.0-SNAPSHOT.jar
```

## Native build

```bash
mvn -Pnative clean verify
```

The native executable is written to `target/filehash` on Linux or `target/filehash.exe` on Windows. Native Image is platform-specific; build separately on Windows and Linux.

The native build includes the application resources, disables the JVM fallback, and uses optimization level 2. Reachability metadata for resources is stored in `src/META-INF/native-image/reachability-metadata.json`.

With Oracle GraalVM for JDK 25, the optional enterprise profile additionally emits a build report and generates an SBOM:

```bash
mvn -Pnative,native-enterprise clean verify
```

These two options are not available in GraalVM Community Edition and are therefore not part of the default build.

Native Image does not create a Windows Authenticode signature or Windows file-details metadata. FileHash instead writes public build metadata to `target/filehash-build.properties` and to the JAR manifest. The sidecar contains the version, commit, branch, Java release, build time, and optionally the GPG key fingerprint. No private key is written.

## Tests and reports

- Surefire unit tests: `mvn test`
- Failsafe integration tests: `mvn verify`
- Unit-test dependency tree: `target/surefire-dependency-tree.txt`
- Integration-test dependency tree: `target/failsafe-dependency-tree.txt`
- Third-party license report: `target/generated-sources/license/THIRD-PARTY.txt`

The CI workflow currently builds Windows and Linux native images with tests and signing disabled. Its standalone test steps are commented out until the test suites are ready.

## Skipping steps

```bash
mvn -Pnative -DskipTests=true -DskipITs=true -Dgpg.skip=true package
```

- `-DskipTests=true` skips Surefire unit tests.
- `-DskipITs=true` skips Failsafe integration tests.
- `-Dgpg.skip=true` skips GPG signing; signing is disabled by default.
- `-Dlicense.skipAddThirdParty=true` skips the third-party license report.
- `-Dmaven.test.skip=true` also skips test compilation.

To enable signing locally, use `-Dgpg.skip=false` and provide the key through the local GPG agent or the `MAVEN_GPG_PASSPHRASE` environment variable. For CI, use GitHub Secrets rather than committing key material. The sidecar fingerprint can be supplied with `-Dgpg.fingerprint=<fingerprint>`.

## License

FileHash is distributed under the GNU General Public License, version 3 or later. See `LICENSE`.
