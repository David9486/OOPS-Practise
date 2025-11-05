public class Main {
    //overloaded methods
    public int overLoadMethod(int a,int b){
        return a+b;
    }
    public double overLoadMethod(double a,double b){
        return a+b;
    }
    public static void main(String[] args) {
        classA a=new classB();
        try {
            a.method1();//overriding method call
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        Main main=new Main();
        System.out.println(main.overLoadMethod(1.0,2.0));//overloaded method call
    }
}
