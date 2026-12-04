import java.util.ArrayList;
public class RestaurantMenuTester {
   public static void main(String[] args) {
      RestaurantMenu sandwichShop = new RestaurantMenu("sandwich", "cheap sandwiches");
      
      //adds an item and prints out all attributes of burgerRestaurant
      ArrayList<String> ingredients = new ArrayList();
      ingredients.add("bacon"); ingredients.add("lettuce"); ingredients.add("tomato");
      sandwichShop.addItem("blt", "entree", ingredients, 12);
      System.out.println(sandwichShop.toString());
      
      RestaurantMenu myRestaurant = new RestaurantMenu();
      ArrayList<String> myIngredients = new ArrayList();
      myIngredients.add("patty"); myIngredients.add("cheese"); myIngredients.add("bun");
      
      myRestaurant.addItem("burger", "entree", myIngredients, 5);
      System.out.println(myRestaurant.toString());
   }

}