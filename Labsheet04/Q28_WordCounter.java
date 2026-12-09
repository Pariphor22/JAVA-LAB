class WordCounter {
 static String language="English";
 int countWords(String sentence){String cleaned=sentence.trim();if(cleaned.isEmpty())return 0;String[] words=cleaned.split("\\s+");int count=words.length;return count;}
 public static void main(String[] args){String sentence="Java is an object oriented language";WordCounter w=new WordCounter();int count=w.countWords(sentence);System.out.println("Language: "+language+" Word count: "+count);}
}
