package recursionBacktracking;

public class SubsetsProblems {

    static void main(){

    }

    static void findSubsets(int i, String str, String curr){
        
        if(i==str.length()) return ;  // print curr

        findSubsets(i+1, str, curr);

        findSubsets(i+1, str, curr + str.charAt(i));

    }

    
}
