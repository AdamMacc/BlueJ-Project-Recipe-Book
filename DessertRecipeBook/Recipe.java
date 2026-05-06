import java.util.ArrayList;
/**
 * Write a description of class Recipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{
    private String title;
    private int cookingTime;
    private double rating;
    private int servings;

    private RecipeType type;
    private Tag tag;

    private ArrayList<Ingredient> ingredients;
    private ArrayList<Step> steps;

    public Recipe(String title, int cookingTime, int servings,
    RecipeType type, Tag tag)
    {
        this.title = title;
        this.cookingTime = cookingTime;
        this.servings = servings;
        this.type = type;
        this.tag = tag;

        rating = 0;

        ingredients = new ArrayList<Ingredient>();
        steps = new ArrayList<Step>();
    }

    public void addIngredient(Ingredient ingredient)
    {
        ingredients.add(ingredient);
    }

    public void addStep(Step step)
    {
        steps.add(step);
    }

    public String getTitle()
    {
        return title;
    }

    public double getRating()
    {
        return rating;
    }

    public void setRating(double rating)
    {
        this.rating = rating;
    }

    public void setServings(int servings)
    {
        this.servings = servings;
    }

    public void printRecipe()
    {
        System.out.println("Recipe: " + title);
        System.out.println("Cooking Time: " + cookingTime + " minutes");
        System.out.println("Servings: " + servings);
        System.out.println("Rating: " + rating);

        System.out.println("Ingredients:");
        for(Ingredient i : ingredients)
        {
            System.out.println(i);
        }

        System.out.println("Steps:");
        for(Step s : steps)
        {
            System.out.println(s);
        }
    }

    public String toString()
    {
        return title;
    }
}