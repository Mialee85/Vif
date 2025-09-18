public class ErstelleBergsteiger{

    public static void main(String[] args) {
        
        int LaengeAusgabe = (int)(Math.random()*30)+20;

        System.out.println("Daten für Bergsteiger - Länge: " + LaengeAusgabe);
        System.out.print("int[] input = { ");

        while (LaengeAusgabe > 1){
            System.out.print( (int)((Math.random()*15)+1) + ", ");
            LaengeAusgabe--;
        }

        System.out.print( (int)((Math.random()*15)+1) + " };");

    }

}