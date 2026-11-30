// Демонстраційний адаптер; оригінал у src/listings.
import java.lang.foreign.*;
public class Slide25Demo {

    public static void main(String[] args) throws Throwable {
try (var arena = Arena.ofConfined()) {
    MemorySegment segment = arena.allocate(100);
    long address = segment.address();
System.out.println("size=" + segment.byteSize() + ", address=" + address);
}
    }
}
