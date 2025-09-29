package jdk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class JDKProxy implements InvocationHandler {
    // 声明目标类接口对象（真实对象）
    private TestDao testDao ;
    public Object createproxy(TestDao testDao) {
        this.testDao = testDao;
        ClassLoader loader = JDKProxy.class.getClassLoader();
        Class[] clazz = testDao.getClass().getInterfaces();
        return Proxy.newProxyInstance(loader, clazz, this);
    }
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        MyAspect myAspect = new MyAspect();
        myAspect.check();
        myAspect.except();
        Object obj = method.invoke(testDao, args);
        myAspect.log();
        myAspect.monitor();
        return obj;
    }
}
