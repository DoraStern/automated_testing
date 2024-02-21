# Projekt Automatsko Testiranje Web aplikacije

## Osnovne informacije

Ovo je projekt napravljen za kolegij Metode i tehnike testiranja programske podrške u kojem se automatski testira web aplikacija na lokaciji https://practicesoftwaretesting.com/.

## Preduvjeti

U ovom projektu su korištene tehnologije:

- Programski jezik Java
- IntelliJ IDEA, Maven, Selenium - izrada testova
- chromedriver, geckodriver, operadriver - izvođenje testova
- TestNG - upravljanje testovima

Prije izvođenja testova potrebno je drivere svih preglednika staviti u root projekta.

## Testni slučajevi

Za web aplikaciju je napravljeno 5 testnih slučajeva koji se testiraju na tri preglednika (Opera, Google Chrome, Mozilla Firefox).
Testni slučajevi su: SignUpTest, SelectItemsAndPayOrderTest, ContactStoreTest, ChangeUserInfoTest, AddRemoveFromFavorites.

### SignUpTest

Cilj je napraviti korisnički račun na stranici. Testni slučaj prolazi ako

### SelectItemsAndPayOrderTest

Cilj je ispitati može li se artikl dodati u košaricu i platiti. Ako je artikl dostupan, može se dodati u košaricu i platiti te postoji korisnički račin, test prolazi. U suprotnom, kada artikl nije dostupan ili kad korisnik nema korisnički račun, test ne prolazi.

#### Koraci

1. Kliknuti na željeni artikl
2. Kliknuti

### ContactStoreTest

### ChangeUserInfoTest

### AddRemoveFromFavorites

## Izvedba testova
