public class Main{
    public static void main(String[] args){
        String [] home = {"Bathroom","Kitchen","Garden"};
        String [] month = {"JAN","FEB","MAR","APR","MAY","JUN"};
        int [][] report = {{8,2,5},{7,4,5},{5,5,2},{2,2,3},{7,7,9},{7,0,5}};

        System.out.println("---------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("---------------------------------------------");


        System.out.printf("%-12s","");

        for (int homes = 0;homes<home.length;homes++){
            System.out.printf("%-12s",home[homes]);
        }
        System.out.println();

        for (int months = 0;months<month.length;months++){
            System.out.printf("%-12s",month[months]);
            for (int repo = 0;repo<report[months].length;repo++){
                System.out.printf("%-12d",report[months][repo]);
            }
            System.out.println();
        }

        System.out.println("---------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("---------------------------------------------");

        for (int months = 0; months < month.length; months++) {
            int monthlyTotal = 0;
            for (int repo = 0; repo < report[months].length; repo++) {
                monthlyTotal += report[months][repo];
            }

            String starRating = (monthlyTotal >= 15) ? "***" : "";
            System.out.printf("%-12s%-12d%-12s%n", month[months], monthlyTotal, starRating);
        }
        System.out.println("---------------------------------------------");
    }
}