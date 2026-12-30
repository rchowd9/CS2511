public class Main {
    public static void main(String[] args) {
        double price1 = 0.95;
        double price2 = 1.25;
        double price3 = 1.75;
        double price4 = 2.05;
        double price5 = 2.50;
        double price6 = 3.10;
        double price7 = 3.75;
        double price8 = 4.20;

        int underOneDollar = 0;
        int betweenOneAndTwoDollars = 0;
        int betweenTwoAndThreeDollars = 0;
        int betweenThreeAndFourDollars = 0;

        if (price1 < 1.0) {
            underOneDollar++;
        }
        if (price2 < 1.0) {
            underOneDollar++;
        }
        if (price3 < 1.0) {
            underOneDollar++;
        }
        if (price4 < 1.0) {
            underOneDollar++;
        }
        if (price5 < 1.0) {
            underOneDollar++;
        }
        if (price6 < 1.0) {
            underOneDollar++;
        }
        if (price7 < 1.0) {
            underOneDollar++;
        }
        if (price8 < 1.0) {
            underOneDollar++;
        }

        if (price2 >= 1.0 && price2 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price3 >= 1.0 && price3 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price4 >= 1.0 && price4 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price5 >= 1.0 && price5 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price6 >= 1.0 && price6 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price7 >= 1.0 && price7 < 2.0) {
            betweenOneAndTwoDollars++;
        }
        if (price8 >= 1.0 && price8 < 2.0) {
            betweenOneAndTwoDollars++;
        }

        if (price3 >= 2.0 && price3 < 3.0) {
            betweenTwoAndThreeDollars++;
        }
        if (price4 >= 2.0 && price4 < 3.0) {
            betweenTwoAndThreeDollars++;
        }
        if (price5 >= 2.0 && price5 < 3.0) {
            betweenTwoAndThreeDollars++;
        }
        if (price6 >= 2.0 && price6 < 3.0) {
            betweenTwoAndThreeDollars++;
        }
        if (price7 >= 2.0 && price7 < 3.0) {
            betweenTwoAndThreeDollars++;
        }
        if (price8 >= 2.0 && price8 < 3.0) {
            betweenTwoAndThreeDollars++;
        }

        if (price4 >= 3.0 && price4 < 4.0) {
            betweenThreeAndFourDollars++;
        }
        if (price5 >= 3.0 && price5 < 4.0) {
            betweenThreeAndFourDollars++;
        }
        if (price6 >= 3.0 && price6 < 4.0) {
            betweenThreeAndFourDollars++;
        }
        if (price7 >= 3.0 && price7 < 4.0) {
            betweenThreeAndFourDollars++;
        }
        if (price8 >= 3.0 && price8 < 4.0) {
            betweenThreeAndFourDollars++;
        }

        System.out.println("Number of years the gas price was under a dollar: " + underOneDollar);
        System.out.println("Number of years the gas prices were between 1 dollar and 2 dollars: " + betweenOneAndTwoDollars);
        System.out.println("Number of years the gas prices were between 2 dollars and 3 dollars: " + betweenTwoAndThreeDollars);
        System.out.println("Number of years the gas prices were between 3 dollars and 4 dollars: " + betweenThreeAndFourDollars);
    }
}

