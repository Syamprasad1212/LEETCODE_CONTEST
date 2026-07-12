class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int shour=Integer.parseInt(startTime.substring(0,2));
        int smin=Integer.parseInt(startTime.substring(3,5));
        int ssec=Integer.parseInt(startTime.substring(6,8));

        int st_total=shour*3600+smin*60+ssec;
        
        int ehour=Integer.parseInt(endTime.substring(0,2));
        int emin=Integer.parseInt(endTime.substring(3,5));
        int esec=Integer.parseInt(endTime.substring(6,8));

        int end_total=ehour*3600+emin*60+esec;

        return end_total-st_total;
        
    }
}
