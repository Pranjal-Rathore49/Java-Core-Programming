import java.util.*;
import java.util.stream.*;

public class LambdaStreams {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "CSharp", "Python", "React");
        List<String> filtered = names.stream()
                                     .filter(s -> s.startsWith("J"))
                                     .collect(Collectors.toList());
        System.out.println(filtered);
    }
}