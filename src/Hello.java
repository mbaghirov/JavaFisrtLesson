import java.util.Scanner;

public class Hello {
    public  static void hello(){
        System.out.println("Hello world");


        char  ch ='A';
        char ch2 = (char) (ch+1);
        int ch3 = ch+1;

        int a = 70;
        char ch4 = (char) a;

        System.out.println(ch2);
        System.out.println(ch3);
        System.out.println(ch4);


        Scanner sc = new Scanner(System.in);
        System.out.println("Ilk reqemi daxil edin");
        int x = sc.nextInt();

        System.out.println("Ikinci ededin");
        int y = sc.nextInt();

        int z= x+y;

        System.out.println("Netice"+z);
        System.out.println(z+"netice");
        System.out.println(2+ "salam");
        System.out.println("salam"+2);

        int c =1;
        c +=2;
        c=c+2;
        System.out.println(a);

        int b = 1;
        String test = b > 1 ? "boyukdur" : "kicikdir";
        System.out.println(test);

        if (a > 1)
            test = "boyukdur";
        System.out.println(test);

        int num1 =  15;
        int num2 = 20;

        System.out.println("1"+ (num1>num2));
        System.out.println("2" + (num1<num2));
        System.out.println("3" + (num2<= num1));
        System.out.println("4" + (num1==num2));
        System.out.println("5" + (num1==12));
        System.out.println("6" + (num1==15));
        System.out.println("7" + (num1=5));
        System.out.println("8" + (num1==15 || num2>=20));
        System.out.println("9" + (!(num1==15)));


        int d= 5;

        int f = d++;
        int f2= ++d;
        System.out.println(f);
        System.out.println(f2);

        boolean isFlag = a++>= 7 || --a<=6;
        boolean isFlag2 = a++>=7 && --a<=6;

        System.out.println(d);
        System.out.println(isFlag);
        System.out.println(isFlag2);
    }
}
