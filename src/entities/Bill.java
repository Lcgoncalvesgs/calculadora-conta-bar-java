package entities;

public class Bill {

    public static final double BEER_PRICE = 5.0;
    public static final double SOFT_DRINK_PRICE = 3.0;
    public static final double BARBECUE_PRICE = 7.0;
    public static final double COUVER_PRICE = 4.0;
    public static final double COUVER_LIMIT = 30.0;
    public static final double TICKET_FEMALE = 8.0;
    public static final double TICKET_MALE = 10.0;

    public char gender;
    public int beer;
    public int barbecue;
    public int softDrink;

    public double feeding(){
        return (beer * BEER_PRICE) + (softDrink * SOFT_DRINK_PRICE) + (barbecue * BARBECUE_PRICE);
    }

    public double ticket(){
        if (gender == 'F'){
          return TICKET_FEMALE;
        }
        else{
            return TICKET_MALE;
        }
    }

    public double couver(){
        if (feeding() < COUVER_LIMIT){
            return COUVER_PRICE;
        }
        else{
            return 0.00;
        }
    }

    public double total(){
        return feeding() + ticket() + couver();
    }
}
