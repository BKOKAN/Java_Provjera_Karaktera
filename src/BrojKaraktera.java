import java.util.Scanner;

public class BrojKaraktera {
    public static void main(String... args){
        Scanner unos = new Scanner(System.in);
        System.out.println("Unestire sadrzaj:");
        String tekst = unos.nextLine();
        System.out.printf("Unijeli ste: " + "'%s%n'", tekst);

        int slova = 0;
        int brojevi = 0;
        int znakovi = 0;

        for(int i =0; i< tekst.length(); i++){
            char character = tekst.charAt(i);
            if(Character.isLetter(character)){
                slova++;
            } else if (Character.isDigit(character)){
                brojevi++;
            } else if (!Character.isWhitespace(character)){
                znakovi++;
            }
        }

        System.out.println("Broj slova: " + slova);
        System.out.println("Broj brojeva: " + brojevi);
        System.out.println("Broj znakova: " + znakovi);

    }
}
