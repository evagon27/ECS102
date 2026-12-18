import java.util.*;

public class SocialMedia {
    private static ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength) {
        int count = 0;

        for (String post : posts) {
            if (post.length() >= minLength) {
                count++;
            }
        }

        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        String tag = "#" + hashtag;
        ArrayList<String> matches = new ArrayList<String>();

        for (String post : posts) {
            if (post.toLowerCase().indexOf(hashtag.toLowerCase()) >= 0) {
                matches.add(post);
            }
        }

        return matches;
    }

    public static void main(String[] args) {
        SocialMedia s1 = new SocialMedia("sample1.txt");
        SocialMedia s2 = new SocialMedia("sample2.txt");
        System.out.println(s1.postsWithLength(50));
        System.out.println(s1.postsWithLength(70));
        System.out.println(s1.postsWithHashtag("Java"));
        System.out.println(s2.postsWithLength(80));
        System.out.println(s2.postsWithHashtag("Marvel"));
        System.out.println(s2.postsWithHashtag("EndgameHype"));
    }
}
