import java.util.Random;

public class RandomNumber {
    public static void main(String[] args) {

        Random random = new Random();

        int number1 = random.nextInt(100) + 1;
        int number2 = 0;

        System.out.println("Your first number is...: " + number1);
        if (number1 <= 30 && number1 <= 100){
            number2 = random.nextInt(50) + 1;
            System.out.println("Your Second number is...:" + number2);     
        }
        int total = number1 + number2;
        System.out.println("Total.." + total);
        
        if (total >= 100 && total <= 150);{
        System.out.println("Skibidi rizzler");
        }
    }
}