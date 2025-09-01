import java.util.ArrayList;

public class LongestSubstring {
    public static void main(String[] args) {
        System.out.println(LongestSubstring("abcabc"));
    }

    public static int LongestSubstring(String s){

        StringBuilder string = new StringBuilder(s);
        int start = 0;
        int end = 1;
        int greaterLenght = 0;

        while(end < string.length()){
            int currentLenght = end - start;
            if(currentLenght > greaterLenght){
                greaterLenght = currentLenght;
            }
            
            for(int i = start; i < end;i++){
                if(string.charAt(i) == string.charAt(end)){
                    start++;
                }
            }
            
            end++;
        }
        return greaterLenght;
    }

    public static int lengthOfLongestSubstring(String s) {
        System.out.println(s.length() + " a string tem ");
        if(s.length() == 0){
            System.out.println("asjdnasdlkm");
            return 0;
        } 

        
        StringBuilder sequence = new StringBuilder("");
        sequence.append(s.charAt(0));
        ArrayList<String> subsequences = new ArrayList<>();
        
        for(int i = 1; i < s.length(); i++){
            int j = 0;
            System.out.println("Ta sendo essa letra ai : " + s.charAt(i));
            System.out.println("A sequencia ta essa: "+ sequence);
            while( j < sequence.length()){
                System.out.println("entra aq");
                if(s.charAt(i) == sequence.charAt(j)){
                subsequences.add(sequence.toString());
                System.out.println("Essas são as subsequencias: \n" + subsequences);
                sequence = sequence.delete(0,sequence.length() - 1);
                sequence = new StringBuilder("");
                }
                j++;
                
                
            }
            sequence.append(s.charAt(i));

            }
            subsequences.add(sequence.toString());
            int greatSubString = 0;
            for(int i = 0; i < subsequences.size(); i++){
                if(subsequences.get(i).length() > greatSubString){
                    greatSubString = subsequences.get(i).length();
                }
            }
        return greatSubString;
    }

    
}
