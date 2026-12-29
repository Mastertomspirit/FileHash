# FileHash

A small Swing application for checking the hash of a file against a reference value. It supports MD5, SHA, SHA-2, and SHA-3 algorithms.

## Requirements

- JDK 25 with `jlink` and `jpackage` for JVM and application-image builds.
- Maven 3.9 or newer.
- Git for build metadata.

## JVM build

```bash
mvn clean verify
```

The self-contained JAR is written to `target/filehash.jar`. It includes the LWJGL classes and the native libraries for the build operating system, so it can be started directly with:

```bash
java -jar target/filehash.jar
```

The original modular JAR remains available as `target/original-filehash.jar` for the `jlink` build. The native file dialog uses the operating system's current directory and does not apply application-specific sorting or filters.

## Application image with jlink and jpackage

```bash
mvn -Pjpackage clean verify
```

The `module-info.java` descriptor declares the `de.spiritscorp.filehash` module and its `java.desktop` dependency. The packaging profile first runs `jlink` to create `target/customjre` with the application module, LWJGL modules, and launcher. Native libraries are copied into the runtime library directory and LWJGL is configured to use them. `jpackage` then writes the application image to `target/jpackage`.

The Windows profile uses `src/main/resources/jpackage_icon.ico`; the Linux profile uses `src/main/resources/jpackage_icon.png`. `filehash-build.properties` and `LICENSE` are copied into the application payload through the JPackage input directory. A native dialog requires a desktop session; Linux also requires the system GLib/GTK libraries.

The sidecar also remains available at `target/filehash-build.properties`. It contains the version, commit, branch, Java release, build time, and optionally the GPG key fingerprint. No private key is written.

## Tests and reports

- Surefire unit tests: `mvn test`
- Failsafe integration tests: `mvn verify`
- Unit-test dependency tree: `target/surefire-dependency-tree.txt`
- Integration-test dependency tree: `target/failsafe-dependency-tree.txt`
- License-header validation runs during the `validate` phase.

The CI workflow runs the unit and integration tests and builds Windows and Linux application images with signing disabled. Packaging tests verify that the standalone JAR contains LWJGL and that the custom runtime contains its native libraries.

## Skipping steps

```bash
mvn -Pjpackage -DskipTests=true -DskipITs=true -Dgpg.skip=true package
```

- `-DskipTests=true` skips Surefire unit tests.
- `-DskipITs=true` skips Failsafe integration tests.
- `-Dgpg.skip=true` skips GPG signing; signing is disabled by default.
- `-Dlicense.skip=true` skips license-header validation.
- `-Dmaven.test.skip=true` also skips test compilation.

To enable signing locally, use `-Dgpg.skip=false -Dgpg.key=<key-id>` and provide the passphrase through the `GPG_PASSPHRASE` environment variable or the local GPG agent. For CI, use GitHub Secrets rather than committing key material. The sidecar fingerprint can be supplied with `-Dgpg.fingerprint=<fingerprint>`.

## License

FileHash is distributed under the GNU General Public License, version 3 or later. See `LICENSE`.
