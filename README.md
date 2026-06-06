# Rozwiązanie Problemu Komiwojażera (TSP) - Symulacja i Wizualizacja

Implementacja algorytmu lokalnego przeszukiwania (z elementami Hill Climbing) rozwiązująca dyskretny Problem Komiwojażera (TSP). Projekt zawiera backend napisany w Spring Boot (Java) oraz frontend w HTML/JS (Canvas) służący do krokowej wizualizacji działania algorytmu w czasie rzeczywistym.

## 🛠 Wymagania systemowe

* **Java:** wersja 17 lub nowsza
* **Maven:** do zarządzania zależnościami i uruchomienia projektu
* **Przeglądarka internetowa:** polecana nowsza wersja Chrome/Firefox/Edge (ze wsparciem dla HTML5 Canvas)

## 📦 Dane wejściowe (TSPlib)

Wszystkie wymagane pliki z definicjami problemów (zgodne z formatem `NODE_COORD_SECTION`) **zostały już dołączone do projektu** i znajdują się w katalogu `src/main/resources/`. Są to:
* `lin318.tsp` (318 miast)
* `fl417.tsp` (417 miast)
* `pr439.tsp` (439 miast)
* `pcb442.tsp` (442 miast)
* `rat575.tsp` (575 miast)

## 🚀 Uruchomienie aplikacji

Aplikację można uruchomić na dwa sposoby:

### Sposób A: Przez terminal (Maven)
W głównym folderze rozpakowanego projektu (tam, gdzie znajduje się plik `pom.xml`) otwórz terminal i wpisz komendę:
```bash
mvn spring-boot:run
```

### Sposób B: Przez środowisko IDE (IntelliJ IDEA / Eclipse)
1. Zaimportuj wypakowany projekt do swojego środowiska programistycznego jako projekt typu **Maven**.
2. Znajdź główną klasę aplikacji (jest oznaczona adnotacją `@SpringBootApplication`, nazywa się `IoTspApplication`).
3. Uruchom projekt, klikając ikonę "Run" (zielony trójkąt) przy deklaracji tej klasy.

## 🎮 Korzystanie z aplikacji

1. Po poprawnym uruchomieniu serwera otwórz przeglądarkę internetową.
2. Przejdź pod adres: **http://localhost:8080**
3. Z rozwijanej listy wybierz jedną z 5 dostępnych instancji problemu.
4. Kliknij przycisk **"Inicjalizuj"**. Zobaczysz początkowy, losowy zarys trasy, a status pod przyciskami zmieni się na "Zainicjalizowano".
5. Kliknij **"Start / Stop Symulacji"**, aby rozpocząć działanie algorytmu.
6. Na ekranie na bieżąco będzie rysowana:
   * najlepsza znaleziona do tej pory trasa,
   * aktualna iteracja algorytmu,
   * całkowity dystans (długość trasy),
   * **błąd procentowy w stosunku do optymalnego rozwiązania**.