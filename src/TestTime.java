public class TestTime {


    public static void main(String[] args) {

        //creating objects here

        Time t1 = new Time();
        Time t2 = new Time();


//calling the setters I made earlier here

    t1.setHour(21);
    t1.setMin(10);
    t1.setSec(15);


        t2.setHour(10);
        t2.setMin(20);
        t2.setSec(25);




        //output here


        System.out.println("Before:");
        System.out.println("t1:" + t1);
        System.out.println("t2:" + t2);

        t1.nextSecond();
        t2.prevSecond();


        System.out.println("After:");
        System.out.println("t1:" + t1);
        System.out.println("t2:" + t2);
    }







}
