package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int quantity;
    
    public ShoppingCartItem() {
        itemName = "Nothing";
        itemCost = 0.0;
        quantity = 0;
    }
    
    public ShoppingCartItem(String Name, double Price, int quantity) {
        itemName = Name;
        itemCost = Price;
        this.quantity = quantity;
    }
    
    public void cartToString() {
        System.out.println("You have " + quantity + " of " + itemName + " for $" + itemCost + " each.");
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public double getItemCost() {
        return itemCost;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public double getTotalCost() {
        double TotalCost = quantity * itemCost;
        return TotalCost;
    }
    
    public double getTotalWithTax() {
        double Cost = getTotalCost();
        double Tax = Cost * 0.12;
        double TotalWithTax = Cost + Tax;
        return TotalWithTax;
    }
    
    public double quantityToCostCalculator(int ammount) {
        double Cost = ammount * itemCost;
        return Cost;
        
    }
    
    public boolean compareItemCost(ShoppingCartItem item) {
        if (itemCost < item.getItemCost()) {
            return true;
        }
        else {
            return false;
        }
    }
    
    public ShoppingCartItem copyCart() {
        return new ShoppingCartItem(itemName, itemCost, quantity);
    }
}
