public  interface InterfaceDemo {

    void interMethod1();



     default void interMethod2(){

    }
    private void interMethod3(){

    }

    /*
    for concrete methods only private,default,static are allowed.

    by default the abstract methods in interface are implicitly public abstract
     */


}
