public class Main {
    private static IRecipe Browni;

    public static void main(String[] args) {

            String[] dessertIngredients = new String[]{"yumurta", "un", "kakao","Seker"};
            String[] instructions = new String[]{"Unu qarisiqdir","Sekeri elave et","sobada bisir"};
            DessertRecipe dessert = new DessertRecipe("Shokoladli tort","dadli ve sirin tort",dessertIngredients,instructions);
            String[] mainCourseIngredients = {"Toyuq filesi","Duz","Biber"};
            String[] mainCourseInstructions = {"Toyuq dogra","Duz elave et","Qizart"};
            MaincourseRecipe maincourseRecipe = new MaincourseRecipe("Toyuq yemeyi","Proteinli esas yemek",mainCourseIngredients,mainCourseInstructions,"toyuq");
            System.out.println("======= sirniyyat resepti ====");
            maincourseRecipe.showInfo();

            Recipe recipe = new Recipe("Browni","bu dadli shirni", dessertIngredients, instructions);
             recipe.showInfo();
        }
}
