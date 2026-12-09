import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class G_26_Word_Ladder_1
{
    static class Pair
    {
        String first;
        int second;

        Pair(String first, int second)
        {
            this.first = first;
            this.second = second;
        }
    }

    public static int ladderLength(String beginWord, String endWord, List<String> wordList) // LC 127
    {
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(beginWord, 1));

        // HashSet<String> st = new HashSet<String>();
        HashSet<String> st = new HashSet<>();

        int len = wordList.size();

        for (int i = 0; i < len; i++)
        {
            st.add(wordList.get(i));
        }

        st.remove(beginWord);

        while (!q.isEmpty())
        {
            String word = q.peek().first;
            int steps = q.peek().second;
            q.poll();

            if (word.equals(endWord) == true)
                return steps;

            for (int i = 0; i < word.length(); i++)
            {
                for (char ch = 'a'; ch <= 'z'; ch++)
                {
                    char replacedCharArray[] = word.toCharArray();

                    replacedCharArray[i] = ch;

                    String replacedWord = new String(replacedCharArray);

                    if (st.contains(replacedWord) == true)
                    {
                        st.remove(replacedWord);
                        q.add(new Pair(replacedWord, steps + 1));
                    }
                }
            }
        }
        return 0;
    }

    public static void main(String[] args)
    {
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new java.util.ArrayList<>(
                java.util.Arrays.asList("hot", "dot", "dog", "lot", "log", "cog"));

        System.out.println(ladderLength(beginWord, endWord, wordList));
    }
}
