class Solution {
    public int secondHighest(String s) {
        ArrayList<Character> list = new ArrayList<>();

        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                list.add(ch);
            }
        }

        Collections.sort(list);

        int max = -1;
        int smax = -1;

        for(int i = list.size()-1; i >= 0; i--) {

            int num = list.get(i) - '0';

            if(num > max) {
                smax = max;
                max = num;
            }
            else if(num < max && num > smax) {
                smax = num;
            }
        }

        return smax;
    }
}