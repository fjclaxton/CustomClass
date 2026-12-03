import java.util.ArrayList;
public class RestaurantMenu {

   //instance variables
   private String name;
   private String description;
   
   private ArrayList<RestaurantMenuItem> starters;
   private ArrayList<RestaurantMenuItem> entrees;
   private ArrayList<RestaurantMenuItem> desserts;
   
   //constructors
   
   public RestaurantMenu(String name, String description) {
      this.name = name;
      this.description = description;
      
      this.starters = new ArrayList<RestaurantMenuItem>();
      this.entrees = new ArrayList<RestaurantMenuItem>();
      this.desserts = new ArrayList<RestaurantMenuItem>();
   }

   public void addItem(String name, String type, ArrayList<String> ingredients, int price) {
      RestaurantMenuItem newItem = new RestaurantMenuItem(name, ingredients, price);
      if (type == "starter"){
         starters.add(newItem);
      } else if (type == "entree"){
         entrees.add(newItem);
      } else if (type == "dessert"){
         desserts.add(newItem);
      } else {
         entrees.add(newItem);
      }
   }
}