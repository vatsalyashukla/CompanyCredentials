
    void main() {


    Map<Integer, Map<String, Map<Integer, Map<String, String>>>> map = new HashMap<>();

    Map<String, String> innerMost = new HashMap<>();
    innerMost.put("hello", "ghjjj");

    Map<Integer, Map<String, String>> third = new HashMap<>();
    third.put(24, innerMost);

    Map<String, Map<Integer, Map<String, String>>> second = new HashMap<>();
    second.put("Vats", third);

    map.put(1, second);

    IO.println(map.toString());

Map map1=new HashMap<>();
map1.put(1, map1);
    System.out.println(map1.get(1));
    System.out.println(map1);
    Hello hello =new Hello();

        String s = "Java";
        s.concat("Automation");
        System.out.println(s);
        m1();
        try
        {
            System.out.println(1/0);
        }
        catch (Exception e)
        {
            System.out.println("Exception has been Handled");
        }
        try
        {
            System.out.println(1/0);
        }
        catch (Exception e)
        {
            System.out.println("Exception has been Handled");
        }
        catch (ArithmeticException e2)
        {
            System.out.println("Arithmetic Exception has been Handled");
        }
    }
    public void m1() {
        System.out.println("I am java Code");
    }

//public class Main {
//
//    public void m1(Object obj) {
//        System.out.println("Object Version");
//    }
//
//    public void m1(String str) {
//        System.out.println("String Version");
//    }
//
//
//    public static void main(String[] args) {
//        Main t = new Main();
//        t.m1(null);
//    }
//}