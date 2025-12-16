package ToCharArray;

public class StringPermutations {

static void permute(char[] ch,int left,int right){
    if (left==right) {
        System.out.println(new String(ch));
        
    }else{
        for(int i=left;i<=right;i++){
            char temp = ch[left];
            ch[left]=ch[i];



        }
    }

}



    public static void main(String[] args) {
        String str = "ABC";
        char[] ch = str.toCharArray();
        
        permute(ch,0,ch.length-1);

    }
}
