package it.unibo.encapsulation.interfaces;

public class TestSimpleBankAccount {

    private TestSimpleBankAccount() {
        /*
         * Prevents object creation from the outside.
         */
    }

    public static void main() {
        // 1) Creare l' AccountHolder relativo a Andrea Rossi con id 1
        final AccountHolder rossi = new AccountHolder("Andrea", "Rossi", 1);

        // 2) Creare l' AccountHolder relativo a Alex Bianchi con id 2
        final AccountHolder bianchi = new AccountHolder("Alex", "Bianchi", 2);

        // 3) Creare i due SimpleBankAccount corrispondenti
        final BankAccount rossiAccount = new SimpleBankAccount(rossi.getUserID(), 0);
        final BankAccount bianchiAccount = new SimpleBankAccount(bianchi.getUserID(), 0);

        // 4) Effettuare una serie di depositi e prelievi
        rossiAccount.deposit(rossi.getUserID(), 10000);
        rossiAccount.withdraw(rossi.getUserID(), 15000); // Tentativo di prelievo oltre il saldo (o con scoperto)

        bianchiAccount.deposit(bianchi.getUserID(), 5000);
        bianchiAccount.withdraw(bianchi.getUserID(), 2000);

        /*
         * 5) Stampare a video l'ammontare dei due conti e verificare la
         * correttezza del risultato
         */
        IO.println("Saldo Rossi: " + rossiAccount.getBalance());
        IO.println("Saldo Bianchi: " + bianchiAccount.getBalance());

        // 6) Provare a prelevare fornendo un id utente sbagliato
        rossiAccount.withdraw(bianchi.getUserID(), 1000);
        bianchiAccount.withdraw(rossi.getUserID(), 500);

        // 7) Controllare nuovamente l'ammontare
        IO.println("Saldo Rossi dopo prelievo non autorizzato: " + rossiAccount.getBalance());
        IO.println("Saldo Bianchi dopo prelievo non autorizzato: " + bianchiAccount.getBalance());
    }
}