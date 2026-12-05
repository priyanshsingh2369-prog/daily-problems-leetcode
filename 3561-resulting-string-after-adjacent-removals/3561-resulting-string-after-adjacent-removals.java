class Solution {
    public String resultingString(String s) {
        Stack<Character> sq = new Stack<>();

        for (char ch : s.toCharArray()){
            if(!sq.isEmpty()){
                char top  = sq.peek();
                if(Math.abs(ch - top)==1|| Math.abs(ch - top)==25){
                    sq.pop();
                    continue;
                }
            }
            sq.push(ch);
        }

        StringBuilder name = new StringBuilder();

        while(!sq.isEmpty()){
            name.append(sq.pop());
        }
        return name.reverse().toString();
    }
}