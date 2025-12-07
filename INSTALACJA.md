# 🚀 Instrukcja Instalacji DevMarket

## Metoda 1: GitHub Actions (ZALECANA - NAJŁATWIEJSZA)

### Krok 1: Wrzuć kod na GitHub

1. Stwórz nowe repozytorium na GitHubie
2. Pobierz ZIP z v0 (przycisk w prawym górnym rogu)
3. Rozpakuj i wgraj do repozytorium:

\`\`\`bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/TWOJA_NAZWA/devmarket.git
git push -u origin main
\`\`\`

### Krok 2: Pobierz gotowy plugin

1. Na GitHubie wejdź w zakładkę **Actions**
2. Poczekaj aż build się skończy (zielony ptaszek ✓)
3. Kliknij na build
4. Przewiń na dół i pobierz plik **DevMarket** z sekcji **Artifacts**
5. Rozpakuj ZIP - w środku będzie plik `DevMarket-1.0.0.jar`

### Krok 3: Instalacja na serwerze

1. Wrzuć plik `.jar` do folderu `plugins/` na serwerze
2. Zrestartuj serwer
3. Gotowe! ✨

---

## Metoda 2: Kompilacja lokalna (KLIKNIJ I GOTOWE!)

### 🎯 NAJŁATWIEJ - Kliknij plik .bat (WINDOWS):

1. Pobierz ZIP z v0 i rozpakuj
2. **Kliknij 2x na plik `KOMPILUJ.bat`**
3. Poczekaj aż się skompiluje (kilka minut przy pierwszym razie)
4. Gotowy plik `DevMarket-1.0.jar` pojawi się w głównym folderze!

**Wymagania:** Java 17 lub nowsza (pobierz z https://adoptium.net/)

**Szybsza wersja:** Użyj `KOMPILUJ-SZYBKO.bat` - pomija testy

### Ręczna kompilacja:

#### Windows:

\`\`\`bash
mvnw.cmd clean package
\`\`\`

#### Linux/Mac:

\`\`\`bash
./mvnw clean package
\`\`\`

Plik znajdziesz w: `target/DevMarket-1.0.0.jar`

---

## 🎮 Pierwsze uruchomienie

Po instalacji:

1. Uruchom serwer
2. Wpisz `/sklep` w grze
3. Ciesz się pięknym sklepem! 💎

Plugin automatycznie stworzy:
- `plugins/DevMarket/config.yml` - konfiguracja
- `plugins/DevMarket/balances.yml` - balanse graczy

---

## ❓ Problemy?

### Plugin się nie ładuje

- Sprawdź czy używasz Paper 1.20.1
- Sprawdź czy masz Javę 17+
- Zobacz logi w `logs/latest.log`

### GitHub Actions nie działa

- Sprawdź czy włączyłeś Actions w ustawieniach repo
- Poczekaj kilka minut na pierwszy build
- Sprawdź zakładkę Actions czy są błędy

---

## 🎨 Dostosowanie

Edytuj `src/main/resources/config.yml` aby zmienić:
- Przedmioty w sklepie
- Ceny
- Gradienty kolorów
- Startowe monety
- Wiadomości

Po zmianach użyj `/devmarket reload` lub przekompiluj plugin.

---

**Gotowe!** Masz teraz najlepszy sklep z gradientami na serwerze! 🎉
