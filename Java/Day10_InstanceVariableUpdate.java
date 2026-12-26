// OOP practice: updating an instance variable through an object.
class A {
    int b = 2;
}

class Main {
    public static void main(String[] args) {
        A c = new A();

        // Change the object's b value from 2 to 5.
        c.b = 5;

        System.out.println(c.b);
    }
}

/*
Output:
5
*/
