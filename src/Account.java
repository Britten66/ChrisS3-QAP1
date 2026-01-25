public class Account {
private String id;
private double balance;


// this will start off with a default constructor
    //setting them to empty values
    public Account(){
    this.id = "";
    this.balance = 0.0;
    }

// after that the parameterized constructor will be built here

    public Account(String id, double balance){
        this.id = id;
        this.balance = balance;
    }


// getter below param constructor

    public String getId(){
    return this.id;
    }

    public double getBalance(){
    return this.balance;
    }

// adding credit
    public void credit(double amount){
        this.balance += amount;
    }

    public void debit(double amount){
        this.balance -= amount;
    }

    public  void transferTo(Account another, double amount){
        //will remove money
        this.debit(amount);
        //will add money to "another
        another.credit(amount);
    }


    public String toString() {
        return "Account[id=" + this.id + ", balance=" + this.balance + "]";
    }
}
