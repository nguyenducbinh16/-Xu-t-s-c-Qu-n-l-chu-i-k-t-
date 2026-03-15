import java.util.Scanner;

public class xuatsac1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "";
        int choice;
        do {
            System.out.println("**********menu************");
            System.out.println("1.nhap chuoi");
            System.out.println("2.dem so ky tu thuong, ky tu hoa, so, dac biet");
            System.out.println("3.dao nguoc chuoi");
            System.out.println("4.kiem tra palindrome");
            System.out.println("5.chuan hoa chuoi");
            System.out.println("6.thoat");
            System.out.println("lua chon cua ban:");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("nhap chuoi");
                    str = sc.nextLine();
                    break;
                case 2:
                    demkytu(str);
                    break;
                case 3:
                    daonguoc(str);
                    break;
                case 4:
                    kiemtrapalindrime(str);
                    break;
                case 5:
                    chuanhoa(str);
                    break;
                case 6:
                    System.out.println("thoat chuong chinh");
                default:
                    System.out.println("lua chon khong hop le!");
            }
        } while (choice != 6);
    }

    public static void demkytu(String str){
        int thuong = 0, hoa = 0, so = 0, dacbiet = 0;
        for(char c : str.toCharArray()){
            if (Character.isLowerCase(c))
                thuong++;
            else if (Character.isUpperCase(c))
                hoa++;
            else if (Character.isDigit(c))
                so++;
            else
                dacbiet++;
            System.out.println("chu thuong: " + thuong);
            System.out.println("chu hoa: " + hoa);
            System.out.println("chu so: " + so);
            System.out.println("ky tu dac biet: " + dacbiet);
        }
    }
    public static void daonguoc(String str){
        String reversed = "";
        for(int i = str.length() - 1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        System.out.println("chuoi dao nguoc: " + reversed);
    }
    public static void kiemtrapalindrime(String str){
       String reversed = "";
       for(int i = str.length() - 1; i >= 0; i--){
           reversed += str.charAt(i);
        }
       if(str.equals(reversed))
           System.out.println("chuoi la palindrime");
       else
           System.out.println("chuoi la palindrime");

    }
    public static void chuanhoa(String str) {
        str = str.trim().replaceAll("\\s+", ""); {
            if (str.length() > 0) {
                str = str.substring(0, 1).toUpperCase() + str.substring(1);
            }
            System.out.println("chuoi sau khi chuan hoa:" + str);
        }
    }
}


