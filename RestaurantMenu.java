import java.util.ArrayList;
public class RestaurantMenu {

   //instance variables
   private String name;
   private String description;
   
   private ArrayList<RestaurantMenuItem> starters;
   private ArrayList<RestaurantMenuItem> entrees;
   private ArrayList<RestaurantMenuItem> desserts;
   
   //constructors
   public RestaurantMenu() {
      name = "burger restaurant";
      description = "sells cheap burgers";
      
      starters = new ArrayList<RestaurantMenuItem>();
      entrees = new ArrayList<RestaurantMenuItem>();
      desserts = new ArrayList<RestaurantMenuItem>();

   }
   
   public RestaurantMenu(String name, String description) {
      this.name = name;
      this.description = description;
      
      this.starters = new ArrayList<RestaurantMenuItem>();
      this.entrees = new ArrayList<RestaurantMenuItem>();
      this.desserts = new ArrayList<RestaurantMenuItem>();
   }
   
   public RestaurantMenu(String name, String description, ArrayList<RestaurantMenuItem> starters, ArrayList<RestaurantMenuItem> entrees, ArrayList<RestaurantMenuItem> desserts){
      this.name = name;
      this.description = description;
      
      this.starters = starters;
      this.entrees = entrees;
      this.desserts = desserts;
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
   
   @Override
   public String toString(){
      return "Restaurant name: " + name + "\nRestaurant description: " + description + "\nitems: " + starters + " "+entrees+" "+desserts+".";
   }
}