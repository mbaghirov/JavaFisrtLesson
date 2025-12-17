import java.util.Scanner;

public class ManySystems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Sisteme xosh geldiz. Hansi app istifade etmek isteyirsiz?");
        boolean davam = true;

        while (davam) {
            System.out.println("Siz yeniden davam etmek isteyirsiniz?");
            System.out.println("1.ATM system\n2.Languages\n3.Calculator");
            int input = sc.nextInt();
            switch (input) {
                case 1:
                    System.out.println("Siz ATM App sechdiz");
                    atmSystem();
                    break;
                case 2:
                    System.out.println("Siz Laguages App sechdiz");
                    languages();
                    break;
                case 3:
                    System.out.println("Siz Calculator App sechdiz");
                    calculator();
                    break;
                default: {
                    System.out.println("Siz sechim etmemisniz!");
                }


            }
        }

    }

    public static void atmSystem() {
        Scanner sc = new Scanner(System.in);

        String userName = "Mansur";
        String passWord = "12345";

        int amount = 100;
        boolean davam = true;
        boolean activeSession = true;
        int count = 0;


        while (activeSession) {
            System.out.println("Bir Banka xosh gelmisiniz. Emeliyyat etmek uchun login melumatlarin yazin:");

            System.out.println("Adinzi daxil edin:");
            String inputEmail = sc.nextLine();

            System.out.println("Parolu daxil edin:");
            String inputPassword = sc.nextLine();

            if ((inputEmail.equals(userName) && inputPassword.equals(passWord) && inputEmail == null && inputPassword == null)) {

                while (davam) {
                    System.out.println("Sisteme xosh gelmisiniz");
                    System.out.println(
                            "Hansi emeliyyati etmek isteyirsiniz\n1.Balansi gostermek\n2.Pul cixarmaq\n3.Pul elave etmek\n4.Sistemden cixish"
                    );
                    int choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            if (amount >= 100) {
                                System.out.println("Sizin balansiniz " + amount + "azndir.\nBalansiniz 100azn oldugu uchun siz '''VIP''' mushterisiz");
                            } else {
                                System.out.println("Sizin balansiniz" + amount + "azndir\nBalansiniz 100azn az oldugun uchun siz general musteriler kateqoriyasina aidsiz");
                            }
                            break;

                        case 2:
                            System.out.println("Mexaric etmek istediniz meblegi yazin:");
                            int meXaric = sc.nextInt();
                            double pulCixartmaq = amount - meXaric;
                            System.out.println("Sizin balansizdan " + meXaric + "azn mexaric olundu");
                            System.out.println("Balansizda qalan mebleg " + pulCixartmaq);
                            break;

                        case 3:
                            System.out.println("Balansiniz nece azn medaxil etmek istediyinizi yazin:");
                            int meDaxil = sc.nextInt();
                            double pulElaveEtmek = amount + meDaxil;
                            System.out.println("Sizin balansiniza " + meDaxil + "azn daxil oldu");
                            System.out.println("Sizin balansiniza " + pulElaveEtmek + "azn medaxil olundu");
                            break;

                        case 4:
                            System.out.println("Chixish edildi");
                            davam = false;
                            break;

                        default: {
                            System.out.println("Sechim etmemisiniz");
                        }


                    }
                }

            } else {
                System.out.println("Yeniden cehd edin");
                ++count;
                if (count == 3) {
                    System.out.println("Hesab bloklandi");
                    activeSession = false;
                }
            }


        }
    }

    public static void languages() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Istediyin dili sech: ");
        String input = sc.nextLine();

        switch (input) {
            case "az":
                System.out.println("Azerbaycan dili");
                break;
            case "rus":
                System.out.println("Rus dili");
                break;
            case "eng":
                System.out.println("Ingilis dili");
                break;
            default:
                System.out.println("Dil sechin");
        }
    }

    public static void calculator() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Kakulyatora achmaq isteyirsinizse(1:He / 2:Yox)");
        int answer = sc.nextInt();

        if (answer == 1) {
            System.out.println(
                    "\nHansi emeliyyati etmek isteyirsiniz\n1.Toplama\n2.Cixma\n3.Bolme\n4.Bolme"
            );
            System.out.println("\nSeciminizi edin");
            int choice = sc.nextInt();
            System.out.println("1-ci ededi sechin");
            double num1 = sc.nextDouble();

            System.out.println("2-ci ededi sechin");
            double num2 = sc.nextDouble();

            double result;
            switch (choice) {
                case 1:
                    System.out.println("Siz toplama emellin secdiz");
                    result = num1 + num2;
                    System.out.println("Netice" + result);
                    break;
                case 2:
                    System.out.println("Siz cixma emellin secdiz");
                    result = num1 - num2;
                    System.out.println("Netice" + result);
                    break;
                case 3:
                    System.out.println("Siz vurma emellin secdiz");
                    result = num1 * num2;
                    System.out.println("Netice" + result);
                    break;
                case 4:
                    System.out.println("Siz bolme emellin secdiz");
                    result = num1 / num2;
                    System.out.println("Netice" + result);
                    break;
                default: {
                    System.out.println("Siz secim etmemisiniz");
                }

            }
        } else {
            System.out.println("Siz cixis etdiniz");
        }

    }

}
