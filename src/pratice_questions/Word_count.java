package pratice_questions;

public class Word_count 
{

	public static void main(String[] args)
	{
		String sentence = "Java is simple and easy to learn";

        String[] words = sentence.split(" ");

        // Count the words
        int wordCount = words.length;

        System.out.println("Number of words: " + wordCount);
    }

}


