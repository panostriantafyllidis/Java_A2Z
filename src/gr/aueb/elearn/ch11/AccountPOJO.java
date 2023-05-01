package gr.aueb.elearn.ch11;

public class AccountPOJO {

    //Fields
    private String firstName;
    private String lastName;
    private String iban;
    private String idCard;
    private double balance;


    //Default Constructor
    public AccountPOJO(){}

    //Overloaded Constructor
    public AccountPOJO(String firstName, String lastName, String iban, String idCard, double balance) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.iban = iban;
        this.idCard = idCard;
        this.balance = balance;
    }

    //Setters/Getters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    //Business Logic and Services
    /**
     * Deposits an amount of money into the balance of the owner of the account
     * @param amount
     */
    public void deposit(double amount){
        if (amount>0){
            balance+=amount;
            System.out.println("The deposit was successful");
        }else{
            System.out.println("The deposit failed");
            System.out.println("The amount is negative or Zero");
        }
    }

    public void  withdraw(double amount,String idCard){
        if((idCardIsValid(idCard)) && (amount<=balance)){
            balance-=amount;
            System.out.println("Successfully withdraw amount");
        }else{
            System.out.println("The withdraw failed");
            System.out.println("Wrong Card number or the amount is negative or Zero");
        }
    }

    //Check if a customer's ID is valid
    private boolean idCardIsValid(String idCard){
        return (idCard != null) && idCard.equals(this.idCard);
    }
}
