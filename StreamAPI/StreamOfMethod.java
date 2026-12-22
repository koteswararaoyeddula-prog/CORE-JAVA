package StreamAPI;

import java.util.stream.Stream;
public class StreamOfMethod {
    public static void main(String[] args) {
    	Stream<String> s=Stream.of("java","react","fluter");
    	s.forEach(System.out::println);
    }
}
