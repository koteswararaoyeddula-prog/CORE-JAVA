package Inheritance;

//inheritanceexample 


class A5 {
void run() {
   System.out.println("running");
}
}
class B5 extends A5 {
void stop() {
   System.out.println("stopped");
}
}
public class inheritanceexample {
public static void main(String[] args) {
   B5 b = new B5();
   b.run();
   b.stop();
}
}

