public class OrderService { 
 
    private String orderStatus = "Pending"; 
 
    public void createOrder() { 
        System.out.println("Creating order..."); 
        System.out.println("Order created with status: " + 
orderStatus); 
    } 
 
    public void cancelOrder() { 
        String reason = "Customer Request"; // Biến này không 
được sử dụng 
        System.out.println("Cancelling order..."); 
        System.out.println("Order cancelled with status: " + 
orderStatus); 
    } 
 
    public void confirmOrder() { 
        System.out.println("Confirming order..."); 
        System.out.println("Order confirmed with status: " + 
orderStatus); 
    } 
} 