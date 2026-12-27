class Solution {
    public String trafficSignal(int timer) {
        String s="Invalid";
        if(timer==0)
        s="Green";
        if(timer==30)
         s= "Orange";
        if(timer>30&&timer<=90)
         s="Red";
        
    return s; }
}