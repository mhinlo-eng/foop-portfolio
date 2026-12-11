public class Hinlo{
    private String name;
    private double price;
    
    public Hinlo(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    public String getName(){
        return name;
        
    }
    
    public double getPrice(){
        return price;
    }
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }
    
    public void showInfo(){
        System.out.print("Item: " + name);
        System.out.printf("Price: P%.2f%n", price);
    }
}