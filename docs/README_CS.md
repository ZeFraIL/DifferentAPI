# 📱 Dokumentace aplikace pro Android (ÚROVEŇ 10/10)

________________________________________
## 🧾 Obecné informace
**Název projektu:**
DifferentAPI
**Autor(i):**
Zeev Fraiman
**Datum:**
Květen 2026
**Jazyk:**
Java
**Vývojové prostředí:**
Android Studio
**Verze Android (minSdk / targetSdk):**
28 / 36

________________________________________
## 🎯 Cíl projektu
- **Jaký problém aplikace řeší?**
Aplikace poskytuje sjednocený portál pro přístup k rozmanitým informacím z různých veřejných rozhraní API (NASA, Počasí, Knihy, Slovník atd.) a demonstruje, jak integrovat více zdrojů dat do jednoho uživatelského rozhraní.
- **Proč je tento úkol důležitý?**
Ukazuje praktickou implementaci využívání REST API, parsování JSON a asynchronního programování v Androidu, což jsou základní dovednosti pro mobilní vývojáře.
- **Cílová skupina:**
Vývojáři hledající příklady integrace API a uživatelé, kteří chtějí multifunkční informační aplikaci.

________________________________________
## 📌 Požadavky na aplikaci
### Funkční požadavky
- Zobrazení NASA "Astronomického snímku dne" (APOD).
- Vyhledávání knih pomocí Google Books API.
- Poskytování aktuálního počasí a předpovědí.
- Zobrazení seznamu lidí, kteří jsou aktuálně ve vesmíru.
- Získávání náhodných vtipů, citátů a postav ze seriálu Rick & Morty.
- Převod měn a vyhledávání ve slovníku.
### Nefunkční požadavky
- **Výkon:** Plynulé uživatelské rozhraní během síťových operací díky použití vláken na pozadí.
- **Použitelnost:** Intuitivní navigace přes centrální uzel „Junction“ a tematické rozbalovací seznamy (Spinner).
- **Spolehlivost:** Robustní zpracování chyb při selhání sítě nebo prázdných odpovědích API.

________________________________________
## 🧠 Celková architektura
- **Zvolený přístup:**
Zjednodušený MVC / Vzor Activity-Fragment.
- **Proč byl zvolen:**
Vzhledem k rozmanitosti nezávislých funkcí umožňuje přístup založený na fragmentech modulární vývoj a snadné přepínání mezi různými nástroji API v rámci tematických aktivit.
- **Hlavní komponenty systému:**
    - `Start`: Úvodní obrazovka s videem.
    - `Junction`: Hlavní rozcestník pro navigaci.
    - `Tematické aktivity` (Education, Trips, FreeTime, SomethingOriginal): Hostitelské aktivity spravující fragmenty.
    - `Fragmenty`: Specializované komponenty pro každé konkrétní API.

________________________________________
## 🧩 UML diagram
[Start] --(přehraje video)--> [Junction]
[Junction] --(vybere kategorii)--> [Education / Trips / FreeTime / SomethingOriginal]
[Category Activity] --(výběr ve Spinneru)--> [Konkrétní fragment (např. ApodFragment)]
[Fragment] <--> [REST API (přes Executor/Handler)]

________________________________________
## 🧩 Podrobný popis tříd
### 📌 Třída: Start
**Role:**
Vstupní bod aplikace.
**Odpovědnost:**
Poskytnout vizuální úvod (video) a přechod do hlavního menu.
**Hlavní metody:**
- `onCreate()` — inicializuje VideoView a posluchač dokončení videa.
**Interakce:**
Spouští aktivitu `Junction`.

### 📌 Třída: Junction
**Role:**
Navigační centrum.
**Odpovědnost:**
Směrovat uživatele do různých funkčních kategorií (Vzdělávání, Výlety atd.).
**Hlavní metody:**
- `goToEducation()`, `goToTrips()` atd. — navigace pomocí Intent.

### 📌 Třída: ApodFragment (Příklad fragmentu API)
**Role:**
Zobrazení pro NASA APOD API.
**Odpovědnost:**
Získat data z API NASA, stáhnout obrázek a zobrazit popis.
**Hlavní metody:**
- `fetchApod()` — provádí síťový požadavek na pozadí.
- `downloadImage()` — pomocná metoda pro získávání binárních dat.

________________________________________
## 🔄 Pracovní postup aplikace
1. Uživatel spustí aplikaci a shlédne krátké úvodní video.
2. Uživatel se dostane na „Junction“ (rozcestník) a vybere kategorii (např. „Education“).
3. V sekci „Education“ vybere uživatel ze Spinneru položku „People in Space“.
4. Aktivita `Education` nahradí kontejner fragmentem `PeopleInSpaceFragment`.
5. Fragment spustí `Executor` pro získání JSON z API.
6. `Handler` odešle výsledky zpět do hlavního (UI) vlákna pro aktualizaci obrazovky.

________________________________________
## 🎨 Analýza UI/UX
- **Filozofie designu:**
Čistý a jednoduchý design. Použití centrálního rozcestníku zabraňuje nepřehlednosti.
- **Použité principy:**
    - **Jednoduchost:** Minimální počet kroků k dosažení jakékoli funkce.
    - **Logické seskupování:** Funkce jsou seskupeny do smysluplných kategorií.
    - **Vizuální zpětná vazba:** Indikátory průběhu (Progress bar) během načítání.
- **Možná vylepšení:**
Implementace tmavého režimu a modernějšího BottomNavigationView namísto Spinnerů.

________________________________________
## ⚙️ Správa vláken
- **Použito:**
    - `ExecutorService` (Executors.newSingleThreadExecutor())
    - `Handler` (Looper.getMainLooper())
- **Proč:**
Nativní přístup Java pro úlohy na pozadí bez složitosti externích knihoven, vhodný pro jednoduché cykly požadavek-odpověď.
- **Prevence:**
    - **Zásek (ANR):** Veškeré síťové I/O operace jsou přesunuty do vláken na pozadí.
    - **Úniky paměti:** Použití transakcí fragmentů s ohledem na životní cyklus.

________________________________________
## 💾 Správa dat
- **Uložiště:**
Většinou dočasné (RAM). Některá data předávaná přes Intenty.
- **Proč:**
Aplikace se zaměřuje na data v reálném čase z API spíše než na lokální trvalé ukládání.
- **Zajištění správnosti:**
Validace JSON a bloky try-catch během parsování.

________________________________________
## 🌐 Síťová komunikace
- **Metoda:** `HttpURLConnection`.
- **Zpracování chyb:** Bloky try-catch zachycující `IOException`.
- **Bez internetu:** Toast zprávy a chybová hlášení informují uživatele o selhání připojení.

________________________________________
## 🔐 Bezpečnost
- **Citlivá data:** API klíče (např. NASA).
- **Ochrana:** Základní obfuskace nebo uchování ve zdrojovém kódu (pro vzdělávací účely).

________________________________________
## 🧪 Testování
- **Unit testy:** Ověření logiky parsování JSON.
- **UI testy:** Manuální testování navigace Spinneru a zobrazování dat.

________________________________________
## 🐞 Zpracování chyb
- **Výjimky:** `MalformedURLException`, `IOException`, `JSONException`.
- **Reakce:** Uživatelsky přívětivé zprávy (Toast) a resetování stavů UI.

________________________________________
## ⚡ Výkon
- **Optimalizace:** Efektivní stahování a dekódování obrázků.
- **Úzká hrdla:** Pomalé síťové připojení nebo objemné odpovědi API.

________________________________________
## 🚀 Možnosti rozšíření
- **Vývoj:** Velmi snadné přidávání nových fragmentů pro nová API.
- **Funkce:** Možnost přidání offline mezipaměti (Room) nebo sekce „Oblíbené“.

________________________________________
## 📊 Sebehodnocení projektu
| Kritérium | Hodnocení (1–10) |
| :--- | :--- |
| Architektura | 8 |
| Kód | 9 |
| UI/UX | 7 |
| Spolehlivost | 8 |
| **Celková úroveň** | **8** |

________________________________________
## 🏁 Závěr
- **Úspěchy:** Široká škála úspěšně integrovaných API.
- **Výzvy:** Správa více API klíčů a různorodých struktur JSON.
- **Získané dovednosti:** Pokročilá správa fragmentů, multithreading, integrace REST API.

________________________________________
## 📎 Přílohy
- **Snímky obrazovky:** [Zde přidejte snímky]
- **Repozitář:** [Odkaz na GitHub/GitLab]
