public class arm {
    public static void main(String[] args) {

        int num = 183;
        int temp = num;
        int aNum = 0;

        while(num > 0) {
            int digit = num % 10;
            aNum += digit * digit * digit;
            num /= 10;
        }

        if(aNum == temp)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}