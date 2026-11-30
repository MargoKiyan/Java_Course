import org.libspng.spng_ihdr;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
public class PngReader {
    public static void main(String[] args) {
        try (var arena = Arena.ofConfined()) {
            MemorySegment header = spng_ihdr.allocate(arena);
            System.out.println(header.byteSize());
        }
    }
}
