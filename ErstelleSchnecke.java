public class ErstelleSchnecke{

    public static void main(String[] args) {
        
        int LaengeArray1 = (int)((Math.random()*7)+3);
        int LaengeArray2 = (int)((Math.random()*7)+3);

        System.out.println("Daten für Schnecke - Arraygröße: [" + LaengeArray1 + "][" + LaengeArray2 +"]");
        System.out.print("int[][] input = { { ");

        for(int i = 0; i < LaengeArray1 -1; i++){
            for (int j = 0; j < LaengeArray2 - 1; j++){
                System.out.print( (int)((Math.random()*19)+1) + ", ");
            }
            System.out.print((int)((Math.random()*19)+1) + " } { ");
        }

        for (int j = 0; j < LaengeArray2 - 1; j++){
                System.out.print( (int)((Math.random()*19)+1) + ", ");
            }
        
        System.out.print((int)((Math.random()*19)+1) + " } };");


    }

}