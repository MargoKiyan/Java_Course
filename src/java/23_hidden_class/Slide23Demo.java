// Демонстраційний адаптер; оригінал у src/listings.
import java.nio.file.*;
import java.lang.invoke.*;
public class Slide23Demo {

    public static void main(String[] args) throws Throwable {
var classData = Files.readAllBytes(Path.of("StudentClass.class"));
var lookup = MethodHandles.lookup();
var hiddenLookup = lookup.defineHiddenClass(classData, true);
System.out.println(hiddenLookup.lookupClass().isHidden());

    }
}
