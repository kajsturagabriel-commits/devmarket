# 🎮 DevMarket - Plugin Sklepu dla Minecraft

Najlepszy plugin sklepu z pięknymi gradientami dla serwera Minecraft Paper 1.20.1!

## ✨ Funkcje

- 💎 **Piękne GUI** z gradientami i mini-caps czcionką
- 💰 **System ekonomii** - monety, przelewy, balans
- 🛒 **Kategorie sklepu** - Bloki, Narzędzia, Jedzenie
- 🎨 **Gradient lore** - każdy przedmiot wygląda profesjonalnie
- 🇵🇱 **Pełne spolszczenie**
- ⚡ **Automatyczna kompilacja** przez GitHub Actions

## 📦 Instalacja

### Metoda 1: Pobierz gotowy .jar (NAJŁATWIEJSZA)

1. Wejdź w zakładkę **Actions** na GitHubie
2. Kliknij na ostatni build
3. Pobierz plik `DevMarket` z sekcji Artifacts
4. Wrzuć plik .jar do folderu `plugins/` na serwerze
5. Zrestartuj serwer

### Metoda 2: Kompilacja ręczna

Jeśli masz Javę 17+:

\`\`\`bash
mvn clean package
\`\`\`

Plik .jar znajdziesz w folderze `target/`

## 🎮 Komendy

| Komenda | Opis | Uprawnienie |
|---------|------|-------------|
| `/sklep` | Otwiera główne menu sklepu | `devmarket.shop.use` |
| `/monety [gracz]` | Sprawdź stan konta | `devmarket.money.see` |
| `/pay <gracz> <ilość>` | Przelej monety | `devmarket.money.pay` |
| `/devmarket reload` | Przeładuj konfigurację | `devmarket.admin` |

## ⚙️ Konfiguracja

Edytuj `config.yml` aby:
- Zmienić startowe monety dla nowych graczy
- Dodać własne przedmioty do sklepu
- Dostosować ceny
- Zmienić nazwy kategorii
- Edytować wiadomości

## 🎨 Zrzuty ekranu

Plugin używa:
- Gradient text z MiniMessage
- Small caps (ᴍɪɴɪ-ᴄᴀᴘs)
- Piękne lore z ramkami
- Kolorowe GUI

## 💡 Wymagania

- **Minecraft**: 1.20.1
- **Serwer**: Paper (lub Fork Paper'a jak Purpur)
- **Java**: 17+

## 📝 Licencja

Free to use - korzystaj jak chcesz!

---

Made with ❤️ by v0
