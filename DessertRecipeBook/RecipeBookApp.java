import java.util.Scanner;
/**
 * Write a description of class RecipeBookApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class RecipeBookApp
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        User user = new User("Adam");
        RecipeBook book = new RecipeBook("Dessert Recipe Book");

        //--------------------------------
        // Chocolate Cake
        //--------------------------------
        Recipe cake = new Recipe(
            "Chocolate Cake",
            45,
            8,
            RecipeType.DESSERT,
            Tag.SWEET
        );

        cake.addIngredient(new Ingredient("2 cups flour"));
        cake.addIngredient(new Ingredient("2 cups sugar"));
        cake.addIngredient(new Ingredient("3/4 cup cocoa powder"));
        cake.addIngredient(new Ingredient("2 eggs"));
        cake.addIngredient(new Ingredient("1 cup milk"));
        cake.addIngredient(new Ingredient("1/2 cup vegetable oil"));
        cake.addIngredient(new Ingredient("2 tsp vanilla extract"));
        cake.addIngredient(new Ingredient("1 tsp baking powder"));

        cake.addStep(new Step("Preheat oven to 350F"));
        cake.addStep(new Step("Mix dry ingredients"));
        cake.addStep(new Step("Add wet ingredients"));
        cake.addStep(new Step("Pour batter into pan"));
        cake.addStep(new Step("Bake for 45 minutes"));

        book.addRecipe(cake);

        //--------------------------------
        // Apple Pie
        //--------------------------------
        Recipe pie = new Recipe(
            "Apple Pie",
            60,
            6,
            RecipeType.DESSERT,
            Tag.SWEET
        );

        pie.addIngredient(new Ingredient("6 apples"));
        pie.addIngredient(new Ingredient("1 cup sugar"));
        pie.addIngredient(new Ingredient("2 pie crusts"));
        pie.addIngredient(new Ingredient("2 tbsp cinnamon"));
        pie.addIngredient(new Ingredient("1/4 cup butter"));
        pie.addIngredient(new Ingredient("2 tbsp flour"));
        pie.addIngredient(new Ingredient("1 tbsp lemon juice"));

        pie.addStep(new Step("Preheat oven to 375F"));
        pie.addStep(new Step("Peel apples"));
        pie.addStep(new Step("Slice apples"));
        pie.addStep(new Step("Mix apples with sugar and cinnamon"));
        pie.addStep(new Step("Bake for 60 minutes"));

        book.addRecipe(pie);

        //--------------------------------
        // Cheesecake
        //--------------------------------
        Recipe cheesecake = new Recipe(
            "Cheesecake",
            90,
            10,
            RecipeType.DESSERT,
            Tag.SWEET
        );

        cheesecake.addIngredient(new Ingredient("2 blocks cream cheese"));
        cheesecake.addIngredient(new Ingredient("1 cup sugar"));
        cheesecake.addIngredient(new Ingredient("3 eggs"));
        cheesecake.addIngredient(new Ingredient("1 tsp vanilla extract"));
        cheesecake.addIngredient(new Ingredient("2 cups graham cracker crumbs"));
        cheesecake.addIngredient(new Ingredient("1/2 cup melted butter"));
        cheesecake.addIngredient(new Ingredient("1 cup sour cream"));

        cheesecake.addStep(new Step("Preheat oven to 325F"));
        cheesecake.addStep(new Step("Prepare crust"));
        cheesecake.addStep(new Step("Mix filling"));
        cheesecake.addStep(new Step("Pour filling into pan"));
        cheesecake.addStep(new Step("Bake for 90 minutes"));

        book.addRecipe(cheesecake);

        int choice = -1;

        while(choice != 0)
        {
            System.out.println("\n===== DESSERT RECIPE BOOK =====");
            System.out.println("1. Print book details");
            System.out.println("2. List all recipes");
            System.out.println("3. Print recipe details");
            System.out.println("4. Rate recipe");
            System.out.println("5. Add your own recipe");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            if(choice == 1)
            {
                System.out.println("Book Name: " + book.getName());
                System.out.println("Total Recipes: " + book.getTotalRecipes());
            }
            else if(choice == 2)
            {
                book.listRecipes();
            }
            else if(choice == 3)
            {
                book.listRecipes();

                System.out.print("Choose recipe number: ");
                int number = input.nextInt();
                input.nextLine();

                book.showRecipeDetails(number - 1);
            }
            else if(choice == 4)
            {
                book.listRecipes();

                System.out.print("Choose recipe number: ");
                int number = input.nextInt();

                System.out.print("Enter rating out of 5: ");
                double rating = input.nextDouble();
                input.nextLine();

                System.out.println("Recipe rated successfully!");
            }
            else if(choice == 5)
            {
                System.out.print("Enter recipe name: ");
                String name = input.nextLine();

                System.out.print("Enter cooking time: ");
                int time = input.nextInt();

                System.out.print("Enter servings: ");
                int servings = input.nextInt();
                input.nextLine();

                Recipe newRecipe = new Recipe(
                    name,
                    time,
                    servings,
                    RecipeType.DESSERT,
                    Tag.SWEET
                );

                book.addRecipe(newRecipe);

                System.out.println("Recipe added successfully!");
            }
            else if(choice == 0)
            {
                System.out.println("Goodbye!");
            }
            else
            {
                System.out.println("Invalid choice.");
            }
        }
    }
}