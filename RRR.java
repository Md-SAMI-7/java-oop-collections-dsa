// Interface definition
interface MyInterface {
  void method1();
  void method2();
}

// Interface 1 implementation
class InterfaceImpl1 implements MyInterface {
  @Override
  public void method1() {
    System.out.println("InterfaceImpl1: method1 implementation");
  }

  @Override
  public void method2() {
    System.out.println("InterfaceImpl1: method2 implementation");
  }
}

// Interface 2 implementation
class InterfaceImpl2 implements MyInterface {
  @Override
  public void method1() {
    System.out.println("InterfaceImpl2: method1 implementation");
  }

  @Override
  public void method2() {
    System.out.println("InterfaceImpl2: method2 implementation");
  }
}

// Class implementing multiple inheritance
class MyClass extends InterfaceImpl2; InterfaceImpl1 {
  // Override method1 to demonstrate overriding
  @Override
  public void method1() {
    System.out.println("MyClass: method1 implementation (overrides InterfaceImpl2)");
  }
}

public class Main {
  public static void main(String[] args) {
    // Create an object of the class implementing multiple inheritance
    MyClass obj = new MyClass();

    // Call methods of Interface using the object
    obj.method1();  // Output: MyClass: method1 implementation (overrides InterfaceImpl2)
    obj.method2();  // Output: InterfaceImpl2: method2 implementation (MRO)

  }
}

