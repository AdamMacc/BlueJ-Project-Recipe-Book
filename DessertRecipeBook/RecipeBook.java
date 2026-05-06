import java.util.ArrayList;
/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook
{
    private String name;
    private ArrayList<Recipe> recipes;

    public RecipeBook(String name)
    {
        this.name = name;
        recipes = new ArrayList<Recipe>();
    }

    public void addRecipe(Recipe recipe)
    {
        recipes.add(recipe);
    }

    public void listRecipes()
    {
        for(int i = 0; i < recipes.size(); i++)
        {
            System.out.println((i+1) + ". " + recipes.get(i));
        }
    }

    public void showRecipeDetails(int index)
    {
        if(index >= 0 && index < recipes.size())
        {
            recipes.get(index).printRecipe();
        }
    }

    public int getTotalRecipes()
    {
        return recipes.size();
    }

    public String getName()
    {
        return name;
    }
}