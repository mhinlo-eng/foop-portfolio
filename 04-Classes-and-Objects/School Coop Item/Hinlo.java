public class Hinlo{
    private String name;
    private double price;
    private int stock;
    
    public Hinlo(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    
    }
    
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return name;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }
    
    public void showInfo() {
        System.out.println("Item: " + name);
        System.out.println("Price: P%.2f%n" , price);
        System.out.println("Stock: " + stock);
        
    }
}