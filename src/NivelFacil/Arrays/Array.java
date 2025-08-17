package NivelFacil.Arrays;

public class Array {
    public static void main(String[] args) {

        String[] ninja = new String[4];
        /*ninja[0] = "Naruto Uzumaki";
        ninja[1] = "Sasuke Uchiha";
        ninja[2] = "Sakura Haruno";
        ninja[2] = "SHinata Hyuga";

        System.out.println(ninja[1]);*/

        //REDECLARAR ARRAY
        ninja = new String[7];
        ninja[0] ="Hashirama Senju";
        ninja[1] ="Tobirama Senju";
        ninja[2] ="Hiruzen Sarutobi";
        ninja[3] ="Minato Namikaze";
        ninja[4] ="Tsunade";
        ninja[5] ="Kakashi Hatake";
        ninja[6] ="Naruto Uzumaki";

        for (int i = 0; i < ninja.length; i++) {
            System.out.println(ninja[i]);
        }





    }
}
