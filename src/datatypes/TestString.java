package datatypes;

public class TestString {
    public static void main(String[] args) {
        char a = 'z';
        char b = 'a';
        System.out.println('z'+0);
        System.out.println('a'+0);
        boolean c = a<=b;
        System.out.println(c);

        String str1 = "Pool";
        String str2 = "Pool";
        String str3 = new String("Pool");
        System.out.println(str3 == str2);

    }
}
