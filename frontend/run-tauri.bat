@echo off
echo Configurando ambiente Rust/Cargo...
set PATH=%USERPROFILE%\.cargo\bin;%PATH%

echo Verificando versões:
cargo --version
rustc --version

echo.
echo Executando Tauri Dev...
npm run tauri dev