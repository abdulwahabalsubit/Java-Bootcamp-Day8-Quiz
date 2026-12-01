//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
/*
1- Write a Java program that accept three numbers from the user and print the largest number .
 */
    System.out.println("Enter three numbers to find lagest number");
    System.out.print("enter your 1 number: ");
    int num1 = input.nextInt();
    System.out.print("enter your 2 number: ");
    int num2 = input.nextInt();
    System.out.print("enter your 3 number: ");
    int num3 = input.nextInt();

    int largeNum = 0;
    if (num1 > num2 && num1 > num3)
        largeNum = num1;
    else if (num2 > num1 && num2 > num3)
        largeNum = num2;
    else if (num3 > num1 && num3 > num2) {
        largeNum = num3;
    }
    System.out.println("The lagest number between [ " + num1 + ", " + num2 + ", " + num3 + " ] is: " + largeNum);

    System.out.println();
    System.out.println("==================================================");
    System.out.println();

    /*
2- Write a Java program that accept a String and a number from the user,
then print the character at the given index( the number) .
     */
    System.out.println("Enter text to find character in spesfid index");
    input.nextLine();
    String charText = input.nextLine();
    System.out.print("enter the index of char to want print: ");
    int charIndex = input.nextInt();
    System.out.println("the character in index " + charIndex + " is: " + charText.charAt(charIndex));

    System.out.println();
    System.out.println("==================================================");
    System.out.println();

    /*
    3- Write a Java program that allows the user to enter numbers repeatedly until they choose to stop,
    then displays the total sum of all entered numbers.
     */

    System.out.println("enter number to find sum for all numbers: ");
    int repNUmber = 0;
    int sum = 0;
    while (true) {
        System.out.print("enter  number to find sum and zero(0) for stop: ");
        repNUmber =  input.nextInt();
        if (repNUmber == 0)
            break;
        sum += repNUmber;
    }
    System.out.println("the total of your numbers is: " + sum);

    System.out.println();
    System.out.println("==================================================");
    System.out.println();

    /*
    4-
Write a Java program to determine whether each number in a given array is positive or negative.
     - Original Array:  [10, -21 , 30, 31, -25]
     - Expected Output:
      10  is a positive number
     -21 is a negative number
      30 is a positive number
      31 is a positive number
     -25 is a negative number
     */
    System.out.println("determine whether each number in a given array is positive or negative");
    int[] array ={10, -21 , 30, 31, -25};
    String output = "";
    for (int i  = 0; i< array.length ; i++){
        if(array[i] > 0)
            output += " " + array[i] + " is a positive number\n";
        else
            output += array[i] + " is a negative number\n";
    }
    System.out.println("the result of your array");
    System.out.println(output);

    System.out.println();
    System.out.println("==================================================");
    System.out.println();

    /*
    5- Write a Java program to find the shortest word in a given array of strings
    - Original Array: [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
    - Expected Output: JAVA
     */
    System.out.println("find the shortest word in a given array of strings");
    System.out.println("find the shortest word in a given array of strings");
    ArrayList<String> words = new ArrayList<>();
    words.add("Tuwaiq");
    words.add("Bootcamp");
    words.add("Student");
    words.add("JAVA");
    // I assumtion the first index of array as init value
    String shortWord=words.get(0);
    for(String word: words)
    {
        if(word.length() < shortWord.length())
            shortWord = word;
    }
    System.out.println("the shortest word in the array is: " + shortWord);



}
