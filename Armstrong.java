public class Armstrong {

    public static boolean isArmstrong(int number) {

        int originalNumber = number;
        int remainder;
        int result = 0;

        while (originalNumber != 0) {

            remainder = originalNumber % 10;
            result += remainder * remainder * remainder;
            originalNumber /= 10;
        }

        return result == number;
    }

    public static void main(String[] args) {

        System.out.println("Armstrong numbers between 1 and 1000 are:");

        for(int i = 1; i <= 1000; i++) {

            if(isArmstrong(i)) {

                System.out.println(i);
            }
        }
    }
}