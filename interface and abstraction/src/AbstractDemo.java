 public abstract class  AbstractDemo {
     public int a;
     private int b;
     protected int c;

        public AbstractDemo(){

        }

    /*public  static  void  main(String[] args){
        System.out.println("a");
        //AbstractDemo ab=new AbstractDemo();

    }*/        //all concrete methods are allowed.even main method.

     protected void method1() {

     }

     private  void method2() {
         System.out.println("im private");
     }
     //default void method3(){

    //}

     public void getMethod2(){

         method2();
     }
     public abstract void abstractMethod();


/*
    yes, class can be marked as abstract even if it contains only concrete members.
 */


}

