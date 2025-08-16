public class DessertRecipe extends Recipe
{
    private String sugarLevel;

    public DessertRecipe(String name, String description, String[] ingredienta, String[] instruction) {
        super(name, description, ingredienta, instruction);
        this.sugarLevel = sugarLevel ;
    }


    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Sirniyyat seviyyesi: + sugar Level");

    }
}

