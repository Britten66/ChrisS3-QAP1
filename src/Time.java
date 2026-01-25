public class Time {

    private int sec;
    private int min;
    private int hour;


    //default constructor here

    public Time(){
        this.sec = 0;
        this.min = 0;
        this.hour = 0;
    }

    //parameterized constructor

    public Time(int sec, int min, int hour){
        this.sec = sec;
        this.min = min;
        this.hour = hour;
    }

    // getters and setters here

    public int getSec(){
        return this.sec;
    }
    public int getMin(){
        return this.min;
    }
    public int getHour(){
        return this.hour;
    }


    //setters here, again void as they will not have any return

    public void setSec(int sec){
        this.sec = sec;
    }


    public void setMin(int min){
        this.min = min;


    }


    public void setHour(int hour){
        this.hour = hour;


    }

    // adding the next second method that will add time

    public Time nextSecond() {

        this.sec++;
        return this;
    }

    public Time prevSecond() {
        this.sec--;
        return this;

    }



public String toString(){
        return this.hour + ":" + this.min + ":" + this.sec;
}
    }

