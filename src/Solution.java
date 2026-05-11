public class Solution {
    public static void task01(){
        int [] intArray = {35,22,17,85,36};
        int max = intArray[0];
        int n = intArray.length;

        for(int i = 0; i < n; i++){
            if(intArray[i]>max){
                max = intArray[i];
            }
        }
        System.out.println("Maximum kiválasztás: "+max);
    }
}
