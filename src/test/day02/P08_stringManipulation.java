package test.day02;

public class P08_stringManipulation {
    public static void main(String[] args) {

        //indexOf
        String isim="babayigit";
        System.out.println(isim.indexOf('i')); // 5
        //lastIndexOf
        System.out.println(isim.lastIndexOf('i')); // 7

        //substring
        System.out.println(isim.substring(4)); //yigit
        System.out.println(isim.substring(4,8)); // yigi

        //replaceAll
        System.out.println(isim.substring(0,1)+isim.replaceAll("\\w","*"));
        System.out.println(isim.replace("a","e"));

        //contains,equals,equalsIgnoreCase
        System.out.println(isim.contains("e")); // false
        String isim2="BABAYİGİT";
        System.out.println(isim.equals(isim2)); //false
        System.out.println(isim.equalsIgnoreCase(isim2)); //true
        System.out.println(isim.equals(isim2.toLowerCase())); // true











    }
}
