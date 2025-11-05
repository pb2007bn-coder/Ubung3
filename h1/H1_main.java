package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben = -100.00;
        double monEingang = 200.00;
        int rating = -2;
        boolean warnhinweise = true;
        boolean negativ = false;
        

        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }

        if (guthaben > 0 ) {
            rating = rating +3;
        }

        if (guthaben == 0) {
            rating = rating +2;
        }

        if (guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben) && rating < 0) {
          rating++;  
        }


        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
          rating--;  
        }

        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
          warnhinweise = true;  
        } else {
          warnhinweise = false;  
        }
        
        System.out.println("Negativ: " + negativ);
        System.out.println("Rating: " + rating);
        System.out.println("Warnhinweis: " + warnhinweise);


    }
}
