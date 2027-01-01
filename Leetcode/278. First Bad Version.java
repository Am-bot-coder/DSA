/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long left = 1;
        long right = n;
        long mid = 1;
        while(left<=right){
            mid=(left+right)/2;
            if(isBadVersion((int)mid)){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        if(isBadVersion((int)mid)){
            return (int)mid;
        }
        else{
            return (int)mid+1;
        }
    }
}


public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       int left = 1, right = n;
       
       while(left<right){
           int mid = left + (right-left)/2;
           if(isBadVersion(mid)){
            right = mid;
           }else{
            left = mid+1;
           }
       }
       return left;
    }
}