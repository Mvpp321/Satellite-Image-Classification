//inheritance
// ----------------
// inheritance will be happens in level by level
// b extends a
// c extends b
// d extends c
// heirachical
//--------------
// same parent inherited by more than one child
// a - parent
// b extends a
// c extends a
// hybrid:1
// multiple inheritance is not supported in java
// this keyword is used to refer current class instance variable
// java will give priority to local variable 
// when local variable and instance variable are same 
// this method -> constructor chaining
// constructor chaining is the process of calling one constructor from another constructor with in the same class 
class Test {
    int a;
    int b;

    // Default constructor
    Test() {
        this.a = 0;
        this.b = 0;
        System.out.println("first");
    }

    // One parameter constructor
    Test(int a) {
        this.a = 10;
        this.b = 20;
        System.out.println("second");
    }

    // Two parameter constructor
    Test(int a, int b) {
        this.a = a;
        this.b = b;
        System.out.println("third");
    }
}

public class Main {
    public static void main(String[] args) {

        Test t1 = new Test();       // calls default constructor
        Test t2 = new Test(5);      // calls one parameter constructor
        Test t3 = new Test(5, 10);  // calls two parameter constructor
    }
}
