class sufii{
    public static void main(String[] args){
        class Outer {
            private int x = 10;

            // Non-static nested class
            class Inner {
                public void display() {
                    System.out.println("Value of x: " + x);
                }
            }
        }

// Define a nested class (static)
        class OuterStatic {
            private static int y = 20;

            // Static nested class
            static class InnerStatic {
                public void display() {
                    System.out.println("Value of y: " + y);
                }
            }
        }
    }
}
