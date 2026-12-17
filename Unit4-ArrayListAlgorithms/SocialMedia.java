import java.util.*;
import java.io.*;
import java.io.File;
import java.io.FileNotFoundException;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength) {
        int count = 0;

        for(String post : posts) {
            if(post.length() >= minLength) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> postsWithHastag(String hashtag) {
        ArrayList<String> result = new ArrayList<>();

        for (String post : posts) {
            if (post.toLowerCase().indexOf(hashtag) >= 0) {
                result.add(post);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        SocialMedia s1 = new SocialMedia("sample1.txt");
        SocialMedia s2 = new SocialMedia("sample2.txt");
        System.out.println(s1.postsWithLength(50));
        System.out.println(s1.postsWithLength(70));
        System.out.println(s1.postsWithHastag("Java"));
        System.out.println(s2.postsWithLength(80));
        System.out.println(s2.postsWithHastag("Marvel"));
        System.out.println(s2.postsWithHastag("EndGame"));
    }
}
