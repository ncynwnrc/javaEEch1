package AspectJ.xml;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

public class MyAspect {
    //JoinPoint p:连接点，封装了方法调用的上下文信息，如方法名，参数，返回值，异常等信息
    // 前置通知
    public void before(JoinPoint p)
    {
        System.out.println("模拟前置通知");
    }
    //返回通知
    public void afterReturning(JoinPoint p){
        System.out.println("返回通知:模拟删除临时文件");
    }
    //异常通知
    public void except(Throwable e)throws Throwable
    {
        System.out.println("模拟异常处理"+"程序执行异常"+ e.getMessage());
    }

    //环绕通知ProceedingJoinPoint是JoinPoint的子接口
    public Object around(ProceedingJoinPoint pp)throws Throwable
    {
        System.out.println("模拟环绕通知：执行目标方法前模拟开启事务");
        Object obj = pp.proceed();//执行目标方法
        System.out.println("模拟环绕通知：执行目标方法后模拟关闭事务");
        return obj;
    }
    //最终通知
    public void after()
    {
        System.out.println("模拟最终通知");
    }

    public void check()
    {
        System.out.println("模拟权限检查");
    }
    public void monitor()
    {
        System.out.println("模拟性能检测");
    }
    public void log()
    {
        System.out.println("模拟日志记录");
    }
}
