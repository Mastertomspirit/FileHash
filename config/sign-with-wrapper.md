# Sign without History-Entry

## 1. PowerShell (Windows)

```powershell
$sec = Read-Host -AsSecureString "GPG Passphrase"
$ptr = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($sec)
try {
    $env:GPG_PASSPHRASE = [System.Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)
    ./mvnw "-Dgpg.skip=false" "-Dlicense.skip=true" -DskipTests=true -DskipITs=true clean verify
} finally {
    [System.Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr)
    Remove-Item Env:GPG_PASSPHRASE -ErrorAction SilentlyContinue
}
```

## 2. Bash (Linux / Git Bash)


```bash
read -rs -p "GPG Passphrase: " GPG_PASSPHRASE; echo
export GPG_PASSPHRASE
./mvnw -Dgpg.skip=false -Dlicense.skip=true -DskipTests=true -DskipITs=true clean verify
unset GPG_PASSPHRASE
```
