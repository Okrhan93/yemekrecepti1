import java.util.Arrays;
import java.util.Scanner;
import java.util.SortedMap;

public class DigitalCookbook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Recipe[] recipes = new Recipe[3];

        recipes[0] = new Recipe("Gurcu xengeli", "dairevi", new String[]{"un", "duz", "et"}, new String[]{"yoqurmaq", "suda qaynatmaq"});
        recipes[1] = new Recipe("plov", "milli", new String[]{"duyu", "su", "kismis"}, new String[]{"suda qaynatmaq"});
        recipes[2] = new Recipe("pure", "yumsaq", new String[]{"kartoska", "duz"}, new String[]{"qaynatmaq"});



        int recipeCount = 0;
        System.out.println("----Reqemsal kulinariya Kitabina xos gelmisiniz!");
        int choice = 0;

            System.out.println("Menyu");
            System.out.println("1.Yeni recipe elave et");
            System.out.println("2.Butun recipe-leri goster");
            System.out.println("3.Recipe axtar");
            System.out.println("0.cixis");
            System.out.println("Seciminizi daxil edin  ");


        boolean continueToAsk = true;
        while (continueToAsk){
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Yanlış daxiletmə! Zəhmət olmasa rəqəm daxil edin.");
                scanner.nextLine();
                choice = -1;
            }



            if (choice == 0){
                continueToAsk = false;
            }
            switch (choice) {
                case 1:
                    System.out.println("Yemeyin adi: ");
                    String yemeyin_adi = scanner.next();

                    System.out.println("Yemeyin description: ");
                    String yemeyin_description = scanner.next();

                    System.out.println("Yemeyin ingredients: ");
                    String yemeyin_ingredienta = scanner.next();
                    String[] newIngridients = new String[5];

                    newIngridients[0] = yemeyin_ingredienta;

                    System.out.println("Yemeyin instruction: ");
                    String yemeyin_instruction = scanner.next();

                    String[] newInstructions = new String[5];
                    newInstructions[0] = yemeyin_instruction;


                    for (int i = 0; i < recipes.length ; i++) {
                        if (recipes[i] == null){
                            recipes[i] = new Recipe(yemeyin_adi,yemeyin_description,newIngridients, newInstructions);

                            System.out.println("Mehsul elave olsundu : " + recipes[i]);

                            break;
                        }
                    }
                case 2:
                    for (int c = 0; c < recipes.length; c++){
                        System.out.println(recipes[c]);
                    }
            }
        }


    }
}