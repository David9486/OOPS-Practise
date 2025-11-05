public class ClassA implements InterfaceA,InterfaceB{
    @Override
    public void display() {
        //InterfaceB.super.display();
        System.out.println("class");
    }
    public static void main(String[] args){
        ClassA cl=new ClassA();
        cl.display();
    }
}
