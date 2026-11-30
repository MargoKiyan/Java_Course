import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class PrivateAccessDemo {
    private void privateMethod() {
        System.out.println("Accessed private method!");
    }

    public static void main(String[] args) {
        try {
            PrivateAccessDemo demo = new PrivateAccessDemo();

            // Використання MethodHandle для доступу до приватного методу
            MethodType methodType = MethodType.methodType(void.class);
            MethodHandle methodHandle = MethodHandles.lookup()
                    .findSpecial(PrivateAccessDemo.class, "privateMethod", methodType, PrivateAccessDemo.class);

            methodHandle.invokeExact(demo);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
