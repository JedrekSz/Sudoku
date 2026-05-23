public class BaseClass {
    public static void main(String[] args) {
        SubClass obj = new SubClass();
        System.out.println(obj.area);
        System.out.println(obj.areaAsString());
    }

    Double area = 3.1415d;

    String areaAsString() {
        return area.toString();
    }
}
