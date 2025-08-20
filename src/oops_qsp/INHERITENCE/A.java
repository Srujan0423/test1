package oops_qsp.INHERITENCE;

public class A {

    int i =10;
    static int j=20;

    public void run(){
        System.out.println("run raja run");
    }
}

class B extends A{

    public static void main(String[] args) {
        System.out.println(j);
        B b=new B();
        b.run();
        System.out.println(b.i + " "+ j);//inthis step we can use j or b.j both works same as we are callinf staic variable

    }
}