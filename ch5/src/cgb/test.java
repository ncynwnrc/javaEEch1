package cgb;

public class test {
    public static void main(String[] args) {
        MyAspect myAspect = new MyAspect();
        TestDao testDao = new TestDao();
        CglibProxy cglibProxy = new CglibProxy();
        TestDao proxy = (TestDao) cglibProxy.createProxy(testDao);
        proxy.save();
    }
}
