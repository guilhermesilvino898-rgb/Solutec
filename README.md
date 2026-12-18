# SOLUTEC — Intelligent Service Management

Projeto inicial da plataforma SOLUTEC, com aplicativo Android nativo (Kotlin + Jetpack Compose) e API backend (Python + Django REST Framework).

## Estrutura
- `android/`: aplicativo Android nativo.
- `backend/`: API REST Django.
- `.github/workflows/android.yml`: compilação automática do APK no GitHub Actions.

## Requisitos
- Android Studio/Gradle para desenvolvimento Android.
- JDK 17.
- Python 3.10+ para o backend.
- Git.

## Android
Abra a pasta `android/` no Android Studio ou compile com Gradle 8.9 e JDK 17:
```bash
cd android
gradle assembleDebug
```
O APK de depuração será gerado em:
`android/app/build/outputs/apk/debug/app-debug.apk`

> O projeto inclui configuração Gradle, mas não inclui o Gradle Wrapper. No GitHub Actions, a compilação usa Gradle instalado pela action.

## Backend
```bash
cd backend
python -m venv .venv
# Linux/macOS/Termux:
source .venv/bin/activate
pip install -r requirements.txt
python manage.py migrate
python manage.py runserver 0.0.0.0:8000
```
API inicial: `http://127.0.0.1:8000/api/tickets/`

## Observações importantes
- Esta é uma base inicial funcional para evolução, não um sistema empresarial pronto para produção.
- O app Android usa dados demonstrativos locais nesta primeira entrega.
- A API tem CRUD básico de chamados e SQLite para desenvolvimento.
- Orion está preparado como tela de assistente, mas ainda não chama um modelo de IA. Para isso será necessária uma API e uma chave mantida no backend, nunca embutida no APK.
- Antes de publicar, configure autenticação, HTTPS, permissões, backups e políticas de privacidade.
