
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class CodeChallenges{

        public static void main(String[] args) {

            codeImplementation code = new codeImplementation();

       //1. Write a method to remove a given value from an array list having string values.
            List<String> strList = Arrays.asList("Mumbai","Delhi","Bangalore","Melbourne");
            System.out.println("Before removing values from the list: "+strList);
            strList = code.removeGivenValue(strList, "Melbourne");
             System.out.println("After removing values from the list: "+strList);

        //2. Write a method to return the maximum value from an integer array passed as an input parameter.
            List<Integer> numList = Arrays.asList(2,5,12,12,5,6);
            Integer maxValue = code.findHighestValue(numList);
            System.out.println("The maximum value from the list: "+maxValue);

       //3. Write a method to update the city attribute of Student object array list passed as an input parameter. If the city is "Mumbai" then change it to "Delhi".
            //  The method should return how many student records were updated.
            Student st1 =  new Student();
            st1.setId(1);
            st1.setName("Chetana");
            st1.setCity("Mumbai");
            Student st2 =  new Student();
            st2.setId(2);
            st2.setName("PradeepM");
            st2.setCity("Delhi");
            Student st3 =  new Student();
            st3.setId(3);
            st3.setName("Leigh");
            st3.setCity("Delhi");
            List<Student> students = Arrays.asList(st1,st2,st3);
            int updatedStuCount = code.replaceCity(students);
            System.out.println("Number of student records updated: "+updatedStuCount);

        //4. Write a method to check whether the strings passed as input parameters are made up of the same set of characters.
            boolean sameSetOfChar = code.isSameSetOfChar("runway","wayrun");
            System.out.println("String are made up of same set of char: "+sameSetOfChar);

       //5. Write a method to remove duplicate values from an array list passed as an input parameter.
            List<Integer> numRepList = Arrays.asList(2,2,3,4,5,6,99);
            numRepList = code.removeDuplicateValueFromList(numRepList);
            System.out.println("Unique values from the list: "+numRepList);
            
       //6. Write a method to return the second largest element in an integer array passed as an input parameter.
            List<Integer> intList =  Arrays.asList(22,55,66,101,188);
            Integer secLargNum = code.secondLargestNumber(intList);
            System.out.println("Second largest element from the list: "+secLargNum);
            
      //7. Write a method to reverse an integer array passed as an input parameter.
            List<Integer> nums =  Arrays.asList(1,2,3,4,5);
            List<Integer> revNums = code.reverseList(nums);
            System.out.println("Reverse an integer array : "+revNums);

    //8. A table has two columns id and name. write a sql to select id(s) that are having duplicate names.
         String sqlQuery = " SELECT id FROM table_name GROUPBY name HAVING COUNT(name) > 1";
         System.out.println(sqlQuery);
    }
}
class codeImplementation{
   
    public List<String> removeGivenValue(List<String> strList, String valueToRemove){
       return strList.stream().filter(i -> !i.equals(valueToRemove)).collect(Collectors.toList());
    }

    public Integer findHighestValue(List<Integer> numList){
        numList.sort(Comparator.reverseOrder());
        return numList.get(0);
    }

    public Integer replaceCity(List<Student> students){
        int updatedStuCount = 0;
        for(Student stu: students){
            if(stu.getCity().equals("Mumbai")){
                stu.setCity("Delhi");
                updatedStuCount++;
            }
        }
       return updatedStuCount;
    }
    public boolean isSameSetOfChar(String firstStr,String secondStr){
        char[] fChar = firstStr.toCharArray();
        char[] sChar = secondStr.toCharArray();
        Arrays.sort(fChar);
        Arrays.sort(sChar);
        return Arrays.equals(fChar, sChar);
    }

    public List<Integer> removeDuplicateValueFromList(List<Integer> numList){
       return numList.stream().distinct().collect(Collectors.toList());
    }
    
    public Integer secondLargestNumber(List<Integer> intList) {
    	intList.sort(Comparator.reverseOrder());
    	return intList.get(1);
    }
    
    public List<Integer> reverseList(List<Integer> nums){
    	return nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }
}

public class Student {

    private Integer id;
    private String name;
    private String city;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

}