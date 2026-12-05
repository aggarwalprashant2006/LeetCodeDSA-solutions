class Solution {
    public String resultingString(String s) {
        Stack<Character> str = new Stack<>();
        for(int i =0;i<s.length();i++){
            if(str.isEmpty()){
                str.push(s.charAt(i));
            }else{
                int a = s.charAt(i)-'a'+1;
                int b = str.peek()-'a'+1;
                if(Math.abs(a-b) == 1 || Math.abs(a-b) == 25){
                    str.pop();
                }else{
                    str.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!str.isEmpty()){
            sb.append(str.pop());
        }
        return sb.reverse().toString();
    }
}