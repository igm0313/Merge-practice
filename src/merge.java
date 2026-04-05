import java.util.Scanner;

public class merge {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int kor,eng,math;
        String name;

        kor = s.nextInt();
        eng = s.nextInt();
        math = s.nextInt();
        name = s.nextLine();
        name = s.nextLine();

        System.out.println(kor + " " + eng + " " + math + " " + name);
        if(kor > 100 || eng > 100 || math >100) System.out.println("Cheating!!");
    }
}
