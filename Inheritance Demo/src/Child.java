public class Child extends Parent{
    @Override
    protected void whoAmI(){
        super.whoAmI();
        System.out.println("im a child");
    }
}
