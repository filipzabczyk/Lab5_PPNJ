# Nieograniczony problem plecakowy (Java)

Projekt realizowany w celach laboratorium Platform Programistycznych .NET i Java

## Opis projektu

Aplikacja implementuje rozwiązanie **nieograniczonego problemu plecakowego (Unbounded Knapsack Problem)**.

Projekt składa się z:

- generatora losowych instancji problemu,
- implementacji algorytmu aproksymacyjnego Dantziga,
- aplikacji konsolowej umożliwiającej rozwiązanie problemu,
- testów jednostkowych JUnit.

## Struktura projektu

```text
src/main/java/org/knapsack/
├── Main.java
├── Problem.java
├── Item.java
└── Result.java

src/test/java/org/knapsack/
└── ProblemTest.java
```

## Opis działania programu

Program rozwiązuje nieograniczony problem plecakowy (Unbounded Knapsack Problem).

W przeciwieństwie do klasycznego problemu plecakowego, każdy rodzaj przedmiotu może zostać wybrany dowolną liczbę razy, pod warunkiem że całkowita waga nie przekroczy pojemności plecaka.

## Zasada działania

### 1. Generowanie instancji problemu

Użytkownik podaje:

- liczbę rodzajów przedmiotów,
- wartość ziarna generatora (seed),
- pojemność plecaka.

Na podstawie podanego ziarna generator pseudolosowy tworzy określoną liczbę przedmiotów.

Każdy przedmiot posiada:

- numer identyfikacyjny,
- wartość (value),
- wagę (weight).

Wartości oraz wagi są losowane z przedziału od 1 do 10.

### 2. Sortowanie przedmiotów

Program oblicza dla każdego przedmiotu współczynnik opłacalności:

```text
value / weight
```

Następnie wszystkie przedmioty są sortowane malejąco według tego współczynnika.

Przedmioty o największej wartości przypadającej na jednostkę wagi są rozpatrywane jako pierwsze.

### 3. Rozwiązywanie problemu

Program wykorzystuje algorytm aproksymacyjny Dantziga.

Algorytm działa w następujący sposób:

1. Wybiera najbardziej opłacalny przedmiot.
2. Dodaje go do plecaka tak długo, jak pozwala na to pozostała pojemność.
3. Po wyczerpaniu możliwości przechodzi do kolejnego przedmiotu.
4. Proces trwa do momentu zapełnienia plecaka lub przejrzenia wszystkich przedmiotów.

### 4. Prezentacja wyników

Program wyświetla:

- wszystkie wygenerowane przedmioty,
- przedmioty wybrane do plecaka,
- sumaryczną wagę,
- sumaryczną wartość rozwiązania.

## Wykorzystane klasy

### Main.java

Odpowiada za komunikację z użytkownikiem oraz uruchomienie algorytmu.

### Problem.java

Odpowiada za:

- generowanie instancji problemu,
- przechowywanie listy przedmiotów,
- implementację algorytmu rozwiązującego problem.

### Item.java

Reprezentuje pojedynczy przedmiot przechowywany w problemie plecakowym.

### Result.java

Przechowuje wynik działania algorytmu:

- wybrane przedmioty,
- całkowitą wagę,
- całkowitą wartość rozwiązania.

### ProblemTest.java

Zawiera testy jednostkowe JUnit sprawdzające poprawność działania programu.

## Wymagania

- Java 17 (OpenJDK)
- Maven
- JUnit 5

## Uruchomienie projektu

1. Otworzyć projekt w IntelliJ IDEA.
2. Załadować zależności Maven.
3. Uruchomić klasę `Main.java`.
4. Wprowadzić:
   - liczbę przedmiotów,
   - seed,
   - pojemność plecaka.

Testy jednostkowe można uruchomić poprzez klasę `ProblemTest.java`.
