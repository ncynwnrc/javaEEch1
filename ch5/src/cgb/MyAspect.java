package cgb;

public class MyAspect  {
    public void except()
    {
        System.out.println("模拟异常处理");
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
