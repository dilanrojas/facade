public class RestaurantFacade {
  private TableService tableService;
  private KitchenService kitchenService;
  private BillService billService;
  private NotificationService notificationService;

  public RestaurantFacade(
      TableService tableService,
      KitchenService kitchenService,
      BillService billService,
      NotificationService notificationService) {
    this.tableService = tableService;
    this.kitchenService = kitchenService;
    this.billService = billService;
    this.notificationService = notificationService;
  }

  public void order(String client, String dish) {
    tableService.checkAvilableTables();
    kitchenService.registerOrder(dish);
    billService.generateBill(client, dish);
    notificationService.sendNotification(client);
  }
}
