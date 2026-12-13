class Solution {
    public List<String> restoreIpAddresses(String s) {
        if (s.length() < 4 || s.length() > 12) {
            return new ArrayList<>();
        }

        List<String> res = new ArrayList<>();
        solve(0,0,new StringBuilder(),s,res);
        return res;
    }

    private void solve(int pos,int octetCnt,StringBuilder currIP,String s,List<String> res) {
        if (currIP.length() - 4 == s.length()) {
            String validIP = new String(currIP);
            validIP = validIP.substring(0,validIP.length()-1);
            res.add(validIP);
            return;
        }

        if (octetCnt >= 4) {
            return;
        }

        for (int i=pos;i<s.length();i++) {
            String currOctet = s.substring(pos,i+1);
            if (isValid(currOctet)) {
                currIP.append(currOctet).append(".");
                solve(i+1,octetCnt+1,currIP,s,res);
                currIP.delete(currIP.length() - currOctet.length()-1, currIP.length());
            }
        }
    }
    

    private boolean isValid(String octet) {
        if (octet.length() > 3 || (octet.length() > 1 && octet.charAt(0) == '0')) {
            return false;
        }

        int num = Integer.parseInt(octet);
        return (num <= 255);
    }
}


/*
pos to i


String s = "2 5 5 2 5 5 1 1 1 3 5";

[]

"2.5.5.2."


isValid() {} {

}


0 to 255

single digit - 0 to 9
double digit - 10 to 99
three digit 
0 - don't take
1 - take all
2 - 
20x
21x
22x
23x
24x
250 to 255
2(6 or higher) - don't take

more than 3 - don't take
*/