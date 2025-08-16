import java.util.Arrays;

public class Recipe implements IRecipe {
    protected String proteinType;
    private String name;
    private String description;
    private String[] ingredienta;
    private String[] instruction;


    public Recipe(String name, String description, String[] ingredienta, String[] instruction) {
        this.name = name;
        this.description = description;
        this.ingredienta = ingredienta;
        this.instruction = instruction;
    }

    public Recipe(String yemeyinAdi, String yemeyinDescription, String yemeyinIngredienta, String yemeyinInstruction) {
    }


    @Override
    public String toString() {
        return "Recipe{" +
                "proteinType='" + proteinType + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", ingredienta=" + Arrays.toString(ingredienta) +
                ", instruction=" + Arrays.toString(instruction) +
                '}';
    }

    @Override
    public void showInfo() {
        System.out.println("Resept adi:" + name);
        System.out.print("Tesvir:" + description);
        System.out.print("inqrediyentler:");
        for (String ingredient : ingredienta) {
            System.out.print("-" + ingredient);
        }

        System.out.print("Telimatlar:");
        for (int i = 0; i < instruction.length; i++) {
            System.out.println((i + 1) + "." + instruction[i]);
        }

    }

        @Override
        public String getName () {
            return name;
        }

        @Override
        public String[] getIngredienta () {
            return ingredienta;
        }

}







