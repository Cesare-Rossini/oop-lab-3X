package it.unibo.encapsulation.interfaces;

public class TestBankAccount {

    private TestBankAccount() {
    }

    public static void main() {
        /*
         * 1) Creare l' AccountHolder relativo a Andrea Rossi con id 1
         */
        final var rossi = new AccountHolder("Andrea", "Rossi", 1);

        /*
         * 2) Creare l' AccountHolder relativo a Alex Bianchi con id 2
         */
        final var bianchi = new AccountHolder("Alex", "Bianchi", 2);

        /*
         * 3) Dichiarare due variabili di tipo BankAccount ed inizializzarle,
         * rispettivamente, con oggetti di tipo SimpleBankAccount per il conto di
         * Rossi (ammontare iniziale = 0), e di tipo StrictBankAccount per il conto di
         * Bianchi (ammontare iniziale = 0)
         */
        final BankAccount rossiAccount = new SimpleBankAccount(rossi.getUserID(), 0);
        final BankAccount bianchiAccount = new StrictBankAccount(bianchi.getUserID(), 0);

        /*
         * 5) Depositare €10000 in entrambi i conti
         */
        rossiAccount.deposit(rossi.getUserID(), 10_000);
        bianchiAccount.deposit(bianchi.getUserID(), 10_000);

        /*
         * 6) Prelevare €15000$ da entrambi i conti
         */
        rossiAccount.withdraw(rossi.getUserID(), 15_000);
        bianchiAccount.withdraw(bianchi.getUserID(), 15_000);

        /*
         * 7) Stampare in stdout l'ammontare corrente
         */
        IO.println("Saldo Rossi: " + rossiAccount.getBalance());
        IO.println("Saldo Bianchi: " + bianchiAccount.getBalance());

        /*
         * 9) Depositare nuovamente €10000 in entrambi i conti
         */
        rossiAccount.deposit(rossi.getUserID(), 10_000);
        bianchiAccount.deposit(bianchi.getUserID(), 10_000);

        /*
         * 10) Invocare il metodo computeManagementFees su entrambi i conti
         */
        rossiAccount.chargeManagementFees(rossi.getUserID());
        bianchiAccount.chargeManagementFees(bianchi.getUserID());

        /*
         * 11) Stampare a video l'ammontare corrente
         */
        IO.println("Saldo Rossi dopo spese di gestione: " + rossiAccount.getBalance());
        IO.println("Saldo Bianchi dopo spese di gestione: " + bianchiAccount.getBalance());
    }
}
