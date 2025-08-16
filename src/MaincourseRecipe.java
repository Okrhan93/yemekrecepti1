public class MaincourseRecipe extends Recipe {

    int calories;


    public MaincourseRecipe(String name, String description, String[] ingredienta, String[] instruction,String proteinType) {
        super(name, description, ingredienta, instruction);
        this.proteinType = proteinType;
    }
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("zulal novu: " + proteinType);
    }
}
