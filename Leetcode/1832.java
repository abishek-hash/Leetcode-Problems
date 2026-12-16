class Solution {
    public boolean checkIfPangram(String sentence) {
        char[]c=sentence.toCharArray();
        int n=c.length;
        int index=0;
        boolean[] alpha=new boolean[26];
        for(int i=0;i<n;i++){
            if(c[i]>='a'&& c[i]<='z'){
                index=c[i]-'a';
                alpha[index]=true;
            }
            else if(c[i]>='A'&& c[i]<='Z'){
                index=c[i]-'A';
                alpha[index]=true;

            }
        }
            for(int j=0;j<26;j++){
                if(alpha[j]==false){
                    return false;
                }
            }
            return true;
    }
}