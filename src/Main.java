public class Main {
  public static void main(String[] args) {
    RestaurantFacade restaurant = openRestaurant();

    restaurant.order("Dilan Rojas", "Pasta");
  }

  private static RestaurantFacade openRestaurant() {
    return new RestaurantFacade(
        new TableService(),
        new KitchenService(),
        new BillService(),
        new NotificationService());
  }
}
