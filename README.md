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

Cilj je napraviti korisnički račun na stranici. Testni slučaj prolazi ako je nakon klika na gumb "Register" otvorena stranica za login, a ne prolazi ako postoji ikakva greška u unosu podataka ili već postoji korisnički račun.

#### Koraci

1. Kliknuti na "Sign in"
2. Kliknuti na "Register your account"
3. Unijeti korisničke podatke
4. Kliknuti na "Register"
5. Pronaći element s id-jem "email"

### SelectItemsAndPayOrderTest

Cilj je ispitati može li se artikl dodati u košaricu i platiti. Ako je artikl dostupan, može se dodati u košaricu i platiti te postoji korisnički račin, test prolazi. U suprotnom, kada artikl nije dostupan ili kad korisnik nema korisnički račun, test ne prolazi.

#### Koraci

1. Kliknuti na željeni artikl
2. Kliknuti na "Add to cart"
3. Kliknuti na košaricu
4. Kliknuti na "Proceed to checkout"
5. Unijeti podatke korisničkog računa
6. Kliknuti na "Proceed to checkout"
7. Odabrati metodu plaćanja
8. Unijeti podatke za plaćanje
9. Potvrditi podatke i narudžbu

### ContactStoreTest

Cilj je ispitati može li se poslati poruka prodavaču. Test prolazi ako su svi podaci uneseni ispravno i točno i pojavljuje se poruka "Thanks for your message! We will contact you shortly.", u suprotnom ne prolazi.

#### Koraci

1. Kliknuti na "Contact"
2. Unijeti korisničke podatke
3. Odabrati "Subject"
4. Unijeti podatke za "Message"
5. Kliknuti na "Send"
6. Provjeriti postoji li poruka "Thanks for your message! We will contact you shortly."

### ChangeUserInfoTest

Cilj je ispitati mogu li se izmijeniti korisničke informacije. Test prolazi ako postoji korisnički račun i pojavljuje se poruka "Your profile is successfully updated!", a u suprotnom ne prolazi.

#### Koraci

1. Kliknuti na "Sign in"
2. Unijeti korisničke podatke
3. Kliknuti "Login"
4. Kliknuti na "Profile"
5. Promijeniti željene podatke
6. Kliknuti "Update Profile"
7. Provjeriti postoji li poruka "Your profile is successfully updated!"

### AddRemoveFromFavorites

Cilj je ispitati dodavanje i uklanjanje artikala sa liste favorita. Test prolazi ako je korisnik ulogiran, i može se ukloniti artikl s liste.

#### Koraci

1. Kliknuti na željeni artikl
2. Kliknuti na "Add to favorites"
3. Kliknuti na ime korisnika
4. Kliknuti na "My favorites"
5. Kliknuti na simbol X
