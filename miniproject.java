import java.util.Scanner;

public class miniproject{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int MyNumb = (int)(Math.random()*100);


    int userNumb = 0;

    do { 
        System.out.println("guess my number (1-100):");
        userNumb = sc.nextInt();

        if(MyNumb == userNumb){
            System.out.println("correct number !!");
            break;
        }
        else if(MyNumb > userNumb){
            System.out.println("your number is too small ");
        }
        else{
            System.out.println("your number is too large");
        }
    } while (userNumb >= 0);

    System.out.print("my number was:");
    System.out.println(MyNumb);
    } 

}
