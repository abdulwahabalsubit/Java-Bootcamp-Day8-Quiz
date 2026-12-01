void main(){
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
    System.out.println(shortWord);

}
