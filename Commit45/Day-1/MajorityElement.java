import java.util.*;
public class MajorityElement{
    //brute force iterate using outer and inner loop 
    // and find count of each element 
    //tc: O(n^2) sc: O(1)
    public static int majorityEleBrut(int[] nums){
        int threshold = nums.length/2;
        for(int i=0;i<nums.length;i++){ 
            int count=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>threshold){
                return nums[i];
            }
        }
        return -1;

    }
    //better solution for this problem is using hashmap to store the 
    //count of each element and then check if any element has count>threshhold
    //tc:O(n) sc:O(n)
    public static int majorityHashmap(int[] nums){
        HashMap<Integer,Integer> mp = new HashMap<>();
        int threshold=nums.length/2;
        for (int num : nums) {
            int count = mp.getOrDefault(num, 0) + 1;
            mp.put(num, count);
            if (count > threshold) return num;
        }
        return -1;
    }

    //optimal solution using boyer moore algorithm to find the majority element
    //boyer moore algorithm works on the principle of 
    //cancelling out the elements which are not majority element
    //atlastwe will be left with the majority element if it exists other wise 
    //there is no majority element which satisfies the condition
    //  of appearing more than n/2 times
    //tc: O(n) sc: O(1)
    public static int boyerMoore(int[] nums){
        int threshold=nums.length/2;
        int count=0;
        int majorityElement=0;
        for(int num:nums){
            if(count==0){
                majorityElement=num;
            }
            if(num==majorityElement){
                count++;
            }
            else{
                count--;
            }
        }
        int count1=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==majorityElement){
                count1++;
            }
        }
        if(count1>threshold){
            return majorityElement;
        }
        return -1;
    }

// Why does Boyer-Moore work?
// Because a majority element appears more than \(n/2\) times, 
// its frequency is greater than the combined frequency of all other
// elements.
// When we cancel one occurrence of a majority element against 
// one occurrence of a non-majority element, the majority element 
// still has at least one occurrence left over.
// Therefore, after cancelling pairs of different elements, the 
// majority element cannot be completely eliminated.
// It will remain as the final candidate.
// Remember this line:
// The majority element has enough occurrences to survive the 
// cancellation of all non-majority elements.


    public static void main(String args[]){
        int[] nums = {2, 1, 1};
        int resbrut=majorityEleBrut(nums);
        int reshmap=majorityHashmap(nums);
        int resmoore=boyerMoore(nums);
        System.out.println(resbrut);
        System.out.println(reshmap);
        System.out.println(resmoore);



    }
}