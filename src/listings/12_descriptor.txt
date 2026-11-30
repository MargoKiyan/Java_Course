import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class DescriptorDemo {
    public String getInfo() {
        return "University Information";
    }

    public static void main(String[] args) {
        try {
            MethodType methodType = MethodType.methodType(String.class);
            MethodHandle methodHandle = MethodHandles.lookup().findVirtual(DescriptorDemo.class, "getInfo", methodType);

            DescriptorDemo demo = new DescriptorDemo();
            String info = (String) methodHandle.invokeExact(demo);
            System.out.println(info);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
