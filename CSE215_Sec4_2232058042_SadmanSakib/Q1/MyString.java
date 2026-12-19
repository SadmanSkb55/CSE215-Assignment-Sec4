package Q1;

public class MyString {
    private char[] chars;

    public MyString(char[] chars) {
        this.chars = chars;
    }

    public char charAt(int index) {
        return chars[index];
    }

    public int length() {
        return chars.length;
    }

    public MyString substring(int beginIndex, int endIndex) {
        char[] sub = new char[endIndex - beginIndex];
        for (int i = beginIndex; i < endIndex; i++) {
            sub[i - beginIndex] = chars[i];
        }
        return new MyString(sub);
    }

    public MyString toLowerCase() {
        char[] lower = new char[chars.length];
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32);
            }
            lower[i] = c;
        }
        return new MyString(lower);
    }

    public boolean equals(MyString other) {
        if (chars.length != other.chars.length) {
            return false;
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != other.chars[i]) {
                return false;
            }
        }
        return true;
    }

    public static MyString valueOf(int num) {
        String s = Integer.toString(num);
        return new MyString(s.toCharArray());
    }

    public static MyString concat(MyString a, MyString b) {
        char[] combined = new char[a.length() + b.length()];
        for (int i = 0; i < a.length(); i++) {
            combined[i] = a.chars[i];
        }
        for (int i = 0; i < b.length(); i++) {
            combined[a.length() + i] = b.chars[i];
        }
        return new MyString(combined);
    }

    public void print() {
        System.out.println(new String(chars));
    }
}