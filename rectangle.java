import java.util.Scanner;
class rectanglee{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length : ");
        double length=sc.nextDouble();
        System.out.println("Enter the width");
        double width=sc.nextDouble();
        double area=length*width;
        double perimeter=2*(length+width);
        System.out.println("Area is : " + area);
        System.out.println("Perimeter is : "+ perimeter);
    }
}