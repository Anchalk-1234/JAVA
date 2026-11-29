class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();//sare valid expression solve
        solve(num, target, 0, 0, 0, "", result);//index;value=abhi zero h totl;prev=0
        return result;
    }

    public void solve(String num, int target, int index,long value, long prev,String path, List<String> result) {

        if (index == num.length()) {//sare digit use hoge
            if (value == target) {//vakid h to result m add
                result.add(path);
            }
            return;
        }
        // Generate all possible numbers
        for (int i = index; i < num.length(); i++) {//loop decide curr position seh kitne digit ko ek num banega

            // Avoid leading zeros
            if (i > index && num.charAt(index) == '0') {
                break;
            }
            String str = num.substring(index, i + 1);//curr no bnata h
            long curr = Long.parseLong(str);//string ko num men covert
            // First number: no operator
            if (index == 0) {
                solve(num, target, i + 1,curr, curr, str, result);
            } else {
                // Addition
                solve(num, target, i + 1,value + curr, curr,path + "+" + curr, result);
                // Subtraction
                solve(num, target, i + 1,value - curr, -curr, path + "-" + curr, result);
                // Multiplication
                solve(num, target, i + 1,value - prev + prev * curr,prev * curr,path + "*" + curr, result);
            }
        }
    }
}
