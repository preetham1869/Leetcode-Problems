class Solution {
    public boolean canAliceWin(int n) {
        int st = 10;
        boolean aT = true;
        while (n >= st) {
            n -= st;
            st--;
            if (aT)aT = false; 
            else aT = true;
        }
        return !aT;
    }
}