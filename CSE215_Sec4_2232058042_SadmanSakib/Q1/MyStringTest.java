package Q1;

public class MyStringTest {
    public static void main(String[] args) {
        MyString s1 = new MyString("Hello".toCharArray());
        MyString s2 = new MyString(" means Ni Hao".toCharArray());

        System.out.print("s1: ");
        s1.print();

        System.out.println("length of s1: " + s1.length());
        System.out.println("charAt(1): " + s1.charAt(1));

        MyString sub = s1.substring(1, 4);
        System.out.print("substring(1,4): ");
        sub.print();

        MyString lower = s1.toLowerCase();
        System.out.print("toLowerCase: ");
        lower.print();

        MyString s3 = new MyString("Hello".toCharArray());
        System.out.println("s1.equals(s3): " + s1.equals(s3));
        System.out.println("s1.equals(s2): " + s1.equals(s2));

        MyString numStr = MyString.valueOf(2026);
        System.out.print("valueOf(2026): ");
        numStr.print();

        MyString combined = MyString.concat(s1, s2);
        System.out.print("concat(s1, s2): ");
        combined.print();
    }
}
