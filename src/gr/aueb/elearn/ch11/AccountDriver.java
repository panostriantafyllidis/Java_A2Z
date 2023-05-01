package gr.aueb.elearn.ch11;



public class AccountDriver {

    public static void main(String[] args) {
        AccountPOJO alice= new AccountPOJO();
        alice.setFirstName("Alice");
        alice.setLastName("Wonderland");
        alice.setBalance(100);
        alice.setIban("GR354673283747");
        alice.setIdCard("F123456");

        alice.deposit(900);
        System.out.println();

        alice.withdraw(500, "F123456");
        System.out.println();

        alice.withdraw(100, "D123456");
        System.out.println();
    }
}
