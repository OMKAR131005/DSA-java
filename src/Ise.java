//class Parent {
//    static {
//        System.out.println("parent static");
//    }
////    Parent(){
////        System.out.println("in pareent 123");
////    }
//    Parent(int n){
//        System.out.println("in pareent 123"+n);
//    }
//    void display() {
//        System.out.println("Parent's display method");
//    }
//}
//
//class Child {
//  static final   int num;
//
//    Child (){
////        super(12);
//        this(19);
//        System.out.println("in child");
//
//    }
//    Child(int n){
//        System.out.println("mu");
//    }
//    static {
//    num=0;
//    }
//    static {
//        System.out.println("child sttatic");
//    }
//    void display() {
//        super.display(); // Calls the parent class method
//        System.out.println("Child's display method");
//    }
//}
//
// class Main {
//    public static void main(String[] args) {
//        Child c = new Child();
//        Parent p=new Parent(10);
//        c.display();
//    }
//}
