// // class Solution {
// //     public boolean validPalindrome(String s) {
// //         int start = 0 ;
// //         int end = s.length() - 1;
// //         int count = 0;
// //         // List<Character> remove = new ArrayList<>();
// //         while(start <= end){
// //             if(s.charAt(start) == s.charAt(end)){
// //                 start++;
// //                 end--;
// //             }
// //            else{
// //              if(s.charAt(start) == s.charAt(end-1)){
// //                 count ++;
// //                 end--;
// //              }
// //              else{
// //                 if(s.charAt(start + 1) == s.charAt(end)){
// //                     count ++;
// //                     start++;
// //                 }
// //              }
// //         }
// //         if(end == start + 1 && s.charAt(start) != s.charAt(end)){
// //             count++;
// //         }
        
// //            }
// //            if(count <= 1){
// //             return true;
// //            }
// //            else{
// //             return false;
// //            }
// //     }
// // }
// class Solution {
// public boolean validPalindrome(String s) {
//     int start = 0 ;
//     int end = s.length() - 1;
//     int count = 0;

//     while(start <= end){
//         if(s.charAt(start) != s.charAt(end)){
//             count++;
//         }
//         start++;
//         end --;
//         if(count >1 ){
//             return false;
//         }
//     }
//     if(count <= 1){
//         return true;
//     }
//     else{
//         return false;
//     }
// }
// }

class Solution {
    public boolean validPalindrome(String s) {

        int start = 0 ;
        int end = s.length() - 1;

        while(start <= end){
            if(s.charAt(start) == s.charAt(end)){
                start++;
                end--;
            }
           else{
            return solve(start+1 , end , s) || solve(start , end - 1 , s);
           }
        }
        return true;
    }

    public boolean solve(int start , int end , String s){
        while(start <= end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
        }
        start++ ;
        end--;
        }
        return true;
    }
}