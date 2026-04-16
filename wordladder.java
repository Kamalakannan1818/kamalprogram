import java.util.*;
public class wordladder {
    public static void main(String[] args) {
        wordladder w=new wordladder();
        List<String>wordlist=Arrays.asList("hot","hit","dot","dog","lot","log");
        int result =w.word("hit", "log", wordlist);
        System.out.println( "level is:"+result);
    }
    public int word(String begin,String end,List<String>wordlist){
        Set<String>wordset =new HashSet<>(wordlist);
        if(!wordset.contains(end)){
            return 0;
        }
        Queue<String>q=new LinkedList<>();
        q.offer(begin);
        int level=1;
        while ( !q.isEmpty()) {
            int size=q.size();
            for (int i = 0; i <size; i++) {
                String currentword=q.poll();
               if(currentword.equals(end)){
                return level;
               }
                      for(String neighbor:getNeighbors(currentword,wordset)){
                        q.offer( neighbor);
                        wordset.remove(neighbor);
                      }
            }
            level++;
            
        }
        return 0;
    
    }
    private List<String>getNeighbors(String word,Set<String>wordSet){
        List<String>neighbors=new ArrayList<>();
        char[] wordchars=word.toCharArray();
        for (int i = 0; i < wordchars.length; i++) {
            char originalchar=wordchars[i];
for(char ch='a';ch<='z';ch++){
    if(ch==originalchar)continue;
    wordchars[i]=ch;
    String newword=new String(wordchars);
    if(wordSet.contains( newword)){
        neighbors.add( newword);
    }
}
wordchars[i]=originalchar;
        }
        return neighbors;
    }
}
