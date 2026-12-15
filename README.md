# Scenario Quality Checker

Projekt realizowany na przedmiot Inżynieria Oprogramowania.

Scenario Quality Checker to aplikacja służąca do sprawdzania scenariuszy. W pierwszym Sprincie zajmujemy się tworzeniem podstawowych funkcji, takich jak liczenie kroków i sprawdzanie ich poprawności.

## Zespół i jego capacity (tygodniowe)

- Amelia Michalska [164042] - 3h
- Martyna Wyrobek [164128] - 3h
- Olga Kycia [164091] - 3h
- Izabela Jasiukiewicz [164071] - 3h

Łącznie: 12h tygodniowo.

## Role

- Product Owner - dr inż. Wojciech Complak
- Scrum Master - Amelia Michalska
- Proxy Product Owner - Martyna Wyrobek

## Dokumentacja projektu

Arkusz kalkulacyjny zawierający opis projektu, Product Backlog oraz Sprint Backlog:

[Scenario Quality Checker](https://docs.google.com/spreadsheets/d/1_0_cREuXOONatJELLZjr_d3oV6aZGjtv/edit?usp=sharing&ouid=105592648523547721352&rtpof=true&sd=true)

## Zakres Sprintu

Do Sprintu #1 wybrano:

- PB1 - REST API
- PB2 - Zliczanie wszystkich kroków scenariusza
- PB3 - Zliczanie kroków ze słowami kluczowymi
- PB4 - Wykrywanie kroków nierozpoczynających się od aktora

Łączna wartość Business Value: 4.

Dodatkowo w ramach Sprintu #1 zrealizowano:

- PB5 - Generowanie tekstowej postaci scenariusza z numeracją kroków
- PB6 - Ograniczanie scenariusza do wybranego poziomu zagnieżdżenia

## Notacja scenariuszy

- Scenariusz zawiera nagłówek określający jego tytuł i aktorów (zewnętrznych oraz system)
- Scenariusz składa się z kroków (każdy krok zawiera tekst)
- Kroki mogą zawierać pod-scenariusze (dowolny poziom zagłębień)
- Kroki mogą się zaczynać od słów kluczowych: IF, ELSE, FOR EACH

### Przykład

**Tytuł:** Dodanie książki  
**Aktorzy:** Bibliotekarz  
**Aktor systemowy:** System

- Bibliotekarz wybiera opcje dodania nowej pozycji książkowej
- Wyświetla się formularz.
- Bibliotekarz podaje dane książki.
- IF: Bibliotekarz pragnie dodać egzemplarze książki
  - Bibliotekarz wybiera opcję definiowania egzemplarzy
  - System prezentuje zdefiniowane egzemplarze
  - FOR EACH egzemplarz:
    - Bibliotekarz wybiera opcję dodania egzemplarza
    - System prosi o podanie danych egzemplarza
    - Bibliotekarz podaje dane egzemplarza i zatwierdza.
    - System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.
- Bibliotekarz zatwierdza dodanie książki.
- System informuje o poprawnym dodaniu książki.


## Wymagania środowiskowe

- Java JDK 11
- Maven

Projekt wykorzystuje Spring Boot 2.3.3.RELEASE.
Konfiguracja projektu znajduje się w pliku `pom.xml`.

## Budowanie i uruchamianie projektu

Budowanie projektu:

`mvn verify`

Uruchamianie aplikacji:

`mvn spring-boot:run`

Lub poprzez Jar:

`java -jar scenario-quality-checker-0.1.jar`

Rozpakowanie pliku Javadoc:

`unzip -o scenario-quality-checker-0.1-javadoc.jar -d javadoc`

Aplikacja jest dostępna pod adresem:
http://localhost:8080

## REST API

Aplikacja udostępnia następujące endpointy:

    POST /scenario/count - zliczanie wszystkich kroków scenariusza

    POST /scenario/keywords - zliczanie kroków rozpoczynających się od słów kluczowych

    POST /scenario/invalid - wyszukiwanie kroków nierozpoczynających się od aktora

    POST /scenario/numbered - generowanie scenariusza z numeracją kroków

    POST /scenario/limit?level=N - ograniczanie scenariusza do wybranego poziomu zagnieżdżenia

Przykładowy JSON:
```
{
  "title": "Test",
  "actors": ["Anna"],
  "systemActor": "System",
  "steps": [
    {
      "text": "Anna zaczyna",
      "subSteps": [
        {
          "text": "System odpowiada",
          "subSteps": []
        }
      ]
    }
  ]
}
```
Przykładowe wywołanie endpointu zliczającego kroki:
```
curl --json '{"title":"Test","actors":["Anna"],"systemActor":"System","steps":[{"text":"Anna zaczyna","subSteps":[{"text":"System odpowiada","subSteps":[]}]}]}' http://localhost:8080/scenario/count
```
Dla powyższego przykładu oczekiwanym wynikiem jest:
```
2
```
Endpointy REST zostały również sprawdzone ręcznie przy użyciu curl oraz Postmana.

## Continuous Integration

Projekt korzysta z GitHub Actions. Po zmianach przesłanych do repozytorium automatycznie uruchamiany jest proces budowania projektu za pomocą Mavena.

## Dokumentacja kodu

Dokumentacja Javadoc jest generowana automatycznie podczas budowania projektu.

Pełną dokumentację techniczną przygotowano dla:

    Scenario

    Step

    CountStepsVisitor

    ScenarioVisitor

## Wzorzec projektowy

Do analizy scenariuszy wykorzystano wzorzec Visitor. Pozwala on wykonywać różne operacje na scenariuszu i jego zagnieżdżonych krokach bez dodawania każdej operacji bezpośrednio do klas modelu.

## Daily Scrum

Spotkania Daily Scrum odbywają się zdalnie w środy i niedziele o godzinie 20:00.
