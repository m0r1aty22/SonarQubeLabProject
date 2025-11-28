public class MathOperations { 
 
    public int findMax(int[] numbers) { 
        if (numbers.length == 0) { 
            return 0; // Giá trị trả về không hợp lý nếu mảng 
trống 
        } 
        int max = numbers[0]; 
        for (int number : numbers) { 
            if (number > max) { 
                max = number; 
            } 
        } 
        return max; 
    } 
} 