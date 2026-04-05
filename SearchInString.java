public class SearchInString {
    public static void main(String[] args) {
       String name="kunal";
       char target='u';
       stringSearch(name,target);
    }
    static boolean stringSearch(String str,char target){
        if(str.length()==0){
            return false;
        }
        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }

        }
        return false;
    }
}
