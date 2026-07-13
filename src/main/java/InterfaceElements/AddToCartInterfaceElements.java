package InterfaceElements;

public interface AddToCartInterfaceElements {

    String add_to_cart = "//a[text()='Add to cart']";
    String cart_xpath = "//a[text()='Cart']";
    String placeorder_xpath = "(//button[@type='button'])[30])";
    String country_input = "//input[@id='country']";
    String city = "//input[@id='city']";
    String month = "//input[@id='month']";
    String year = "//input[@id='year']";
    String purchase_button = "//button[text()='Purchase']";
    String purchase_order_button = "//button[@onclick='purchaseOrder()']";
    String close_button = "//button[text()='Close']";
    String name = "//input[@id='name']";
    String credit_card = "//label[contains(text(), 'Credit card')]";



}
