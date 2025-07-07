Opis dziedzinowy:
System informatyczny sieci kin, do wesprcia sprzedaży i rezerwacji biletów dwoma kanałami: w kasie lub przez stronę WWW.
Zaprojektuj bazę danych, która wesprze wykonanie takiego systemu i pozwoli na gromadzenie i zarządzanie danymi:
1.	Różnymi oddziałami kina. W jednym mieście może być kilka oddziałów.
2.	Każdy oddział posiada kilka rodzajów sal kinowych, które są przygotowane do seansów 2D, 3D, 4D, IMAX.
3.	Każda sala ma przypisane miejsca, które posiadają swój rząd i numer. Miejsca są różnego typu – zwykłe, miejsce VIP itd. Ceny na różne miejsca mogą się różnić
4.	Firma wykupuje prawa do emitowania konkretnych filmów. Każdy z filmów posiada informację: nazwa, rok produkcji, kategoria filmu, kategoria wiekowa, od kiedy i do kiedy może być emitowany
5.	Co pewien czas, oddział publikuje i aktualizuje seanse. „Seans” reprezentuje konkretną emisję filmu: konkretny oddział, konkretna sala, konkretny dzień, konkretna godzina
6.	Klient może dokonać rezerwację w kasie lub na stronie WWW. Rezerwacja blokuje konkretne miejsca na seans dla rezerwującego. Firma chciałaby mieć możliwość łatwego „odblokowywania rezerwacji” np. na 30 minut przed rozpoczęciem seansu (niezrealizowane rezerwacje są usuwane – miejsca nie są blokowane)
7.	Klient może zakupić bilet w kasie lub na stronie WWW. Zakupiony bilet reprezentuje konkretne miejsca na seans
8.	Ceny biletów mogą się różnić, w zależności od rodzaju sali (2D, 3D itd.), rodzaju miejsc (zwykłe, VIP itd.) lub nawet od dnia tygodnia (promocja na wtorki itd.)

Zadania:
a)	Stworzyć model encji wraz z relacjami według schematu - model obiektowy JPA (czyli encje i relacje miedzy nimi) (ręcznie, bez użycia generatorów)
b)	Stworzyć serwisy CRUDowe i DAO do każdej encji. Dao powinny zwracać i operować na encjach, natomiast serwisy powinny operować na TO (transport object) i je zwracać:
    •	Obsługi kina - dodaj/usuń/modyfikuj/odczytaj: oddział; salę kinową; miejsca w sali kinowej. 
        i.	Sala kinowa musi być przypisana do oddziału kina, a miejsce do konkretnej sali
    •	Wyszukaj Sale Kinowe przypisane do danego Kina
    •	Obsługi  filmów - dodaj/usun/modyfikuj/odczytaj film, seans, rezerwację. 
        i.	Seans musi być przypisany do konkretnego filmu, a rezerwacja do seansu, kina, sali i miejsca w niej)
    •	Dodaj do odpowiedniego serwisu funkcjonalności wyszukiwania: 
        i.	rezerwacji po sali kinowej, 
        ii.	rezerwacji po miejscu w danej sali, 
        iii.	rezerwacji seansie konkretnego filmu
        iv.	rezerwacji po filmie
    •	Klasy typu *Service powinny mieć testy jednostkowe - integracyjne dla CRUD oraz dla ewentualnych pozostałych metod zawierających logikę
    •	Do klas DAO napisz testy jednostkowe Junit oznaczone @Transactional
    
c)	Usunięcie seansu filmu wiąże się z usunięciem informacji o wszystkich jego rezerwacjach (kaskada, lecz bez usunięcia np. samego filmu i pozostałych logicznie odseparowanych danych). 
Usunięcie filmu ma kaskadowo usuwać jego seanse. Usunięcie Kina ma kaskadowo usuwać sale.
    •	Przetestuj Kaskady przy użyciu testów serwisowych; stan bazy do asercji możesz sprawdzać przy użyciu DAO lub EntityManagera
d)	Znajdź rezerwacje według następujących kryteriów (wykorzystując Criteria API): 
    •	sali
    •	miejsca
    •	zakresu dat (create date)
    •	filmu
Nie wszystkie kryteria muszą być zdefiniowane (utwórz obiekt reprezentujący szukane informacje BookingSearchCriteria).
e)	Użyj JPQL lub Criteria API, do zrealizowania zapytań:
f)	Znajdź seanse, w których conajmniej 10 rezerwacji zostało anulowanych
g)	Policz rezerwacje, zostały zlecone w danym przedziale czasowym (status jest nieistotny) 
h)	Zapytania z podpunktów e) f) g) powinny być stestowane na poziomie DAO lub Serwisu (do wyboru)
i)	Wszystkie testy powinny być uruchamialne na HSQL
j)	Uruchomienie aplikacji powinno wygenerować odpowiedni model dla bazy MySQL 
