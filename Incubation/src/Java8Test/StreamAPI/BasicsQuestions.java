package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BasicsQuestions {
    public static void main(String args[]) {
        Stream<String> stream = Stream.of("HELLO", "HOW", "NAME", "ARE", "YOU");
        //Find the length of string which is less then or equals to three
//       List<String> listLength =  stream
//                                  .filter(str -> str.length()<=3)
//                                   .collect(Collectors.toList());
//       System.out.println(listLength);
       // convert all string into lowercase
        List<String> listLowerCase = stream.map(str -> str.toLowerCase())
                .collect(Collectors.toList());
      //  System.out.println(listLowerCase);

        // flatting the list of list
List<List<String>> inputList = Arrays.asList(Arrays.asList("My","Name","Is","Rahul"),
        Arrays.asList("My","Name","is","Ashish"));
List<String> result = inputList.stream()
        .flatMap(str -> str.stream().map(s->s)).distinct()
        .collect(Collectors.toList());
//System.out.println(result);

// using primtive type value
        String[] string = {"1","3","6","8"};
        Arrays.stream(string)
                .mapToInt(s->Integer.parseInt(s))
                .filter(num -> num%3 ==0);
              //  .forEach(x-> System.out.println(x));

        // Given a string and find the frequency of these string
        String string1 = "MynameIsRahulSingh";
       Map<String,Long> map =  Arrays.stream(string1.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
       //System.out.println(map);

       // test peek data
        List<Integer> inputInt = Arrays.asList(4,6,7,12,9,8);
       Long res =  inputInt.stream().filter(val -> val > 5).peek(val -> System.out.println(val)).count();
       System.out.println(res);
    }
}
