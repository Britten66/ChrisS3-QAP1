public class TestAccount {

    public static void main(String[] args) {

        // making some account the other program will move values iot

        Account acc1 = new Account("ACC001", 5000.00);
        Account acc2 = new Account("ACC002", 4000.00);

        System.out.println("Acc 1 Balance " + acc1.getBalance());
        System.out.println("Acc 2 Balance " + acc2.getBalance());


            acc1.transferTo(acc2, 1000);

        System.out.println("Acct 1 Balance " + acc1.getBalance());
        System.out.println("Acct 2 Balance " + acc2.getBalance());
    }

}
