import java.util.ArrayList; 
import java.util.List; 
 
public class UserManager { 
 
    private List<String> users = new ArrayList<>(); 
 
    public void addUser(String username) { 
        users.add(username); 
        System.out.println("User added: " + username); 
        logUserAdded(username); 
    } 
 
    public void logUserAdded(String username) { 
        // Ghi log vào file (đơn giản hóa) 
        System.out.println("Log: User added - " + username); 
    } 
 
    public List<String> getAllUsers() { 
        return users; 
    } 
} 