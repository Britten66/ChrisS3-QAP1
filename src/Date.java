
public class Date {
// first step is to declare the instance variables

    private int day;
    private int month;
    private int year;

    //default consttructor is here

    public Date(){
        this.day = 1;
        this.month = 1;
        this.year = 1900;

    }

    //parameterized contructor here
    public Date(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;

    }
//getters
    public int getDay(){
        return this.day;
    }

    public int getMonth(){
        return this.month;
    }

    public int getYear(){
        return this.year;
    }
//setters

    // setters dont need a return so we set them to void

    public void setDay(int day){
        this.day = day;
    }

    public void setMonth(int month){
        this.month = month;
    }

    public void setYear(int year){
        this.year = year;
    }


    //displaying


    @Override
    public String toString() {
        return this.day + "/" + this.month + "/" + this.year;
    }
}
