public class ShoppingCart { 
 
    private List<String> items = new ArrayList<>(); 
    private double totalAmount; 
 
    public void checkout() { 
        System.out.println("Starting checkout..."); 
         
        for (String item : items) { 
            System.out.println("Processing item: " + item); 
            if (item.equals("Discount")) { 
                totalAmount -= 5; 
            } else { 
                totalAmount += 10; 
            } 
        } 
 
        if (totalAmount < 0) { 
            totalAmount = 0; 
        } 
         
        System.out.println("Applying taxes..."); 
        totalAmount *= 1.08; 
        System.out.println("Final amount: " + totalAmount); 
        System.out.println("Checkout complete."); 
    } 
} 