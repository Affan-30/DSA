class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                sb.append(ch);
            }else{
                int num = s.charAt(i-1) - '0';
                char newch = ch;
                newch += num;
                sb.append(newch);
            }
        }

        return sb.toString();
    }
}
