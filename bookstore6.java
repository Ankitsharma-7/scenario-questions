public class bookstore6 {
    public static void main(String[] args) {
    String[] categorie = {"Fiction","Nepali"};
    String[][] titles=new String[2][1];
    double[][]prices=new double[2][1];
    
    titles[0][0]="himal";
    prices[0][0]=750.0;
    
    titles[1][0]="Pahad";
    prices[1][0]=500.0;
    
     for (int i = 0; i < categorie.length; i++) {
            System.out.println("Category: " + categorie[i]);
            for (int j = 0; j < titles[i].length; j++) {
                if (titles[i][j] != null) {
                    System.out.println(" Title: " + titles[i][j] + " | Price: " + prices[i][j]);
                }
            }
            System.out.println();
    }
}
}