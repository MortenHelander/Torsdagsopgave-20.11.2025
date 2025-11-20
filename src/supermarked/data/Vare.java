package supermarked.data;

public class Vare {

    private int id;
    private String name;
    private String priceDate;
    private int price;
    private boolean isBudgetBrand;
    private int quantity;
    private String unit;
    private boolean isBio;
    private boolean isAvailable;

    public Vare(int id, String name, String priceDate, int price, boolean isBudgetBrand, int quantity, String unit, boolean isBio, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.priceDate = priceDate;
        this.price = price;
        this.isBudgetBrand = isBudgetBrand;
        this.quantity = quantity;
        this.unit = unit;
        this.isBio = isBio;
        this.isAvailable = isAvailable;
    }


}
