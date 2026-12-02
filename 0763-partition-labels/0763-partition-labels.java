class Solution {
    public List<Integer> partitionLabels(String s) {
            HashMap<Character , Integer> lstoccur = new HashMap<>();

            int startPartition = 0 ;
            int endPartition = 0 ;
            List <Integer> ans = new ArrayList<>(); 

            for(int i = 0 ; i < s.length() ; i++){          
                    lstoccur.put(s.charAt(i) , i);

            }

            for(int i = 0 ; i < s.length(); i++){
                char curr = s.charAt(i);
                int lastidx = lstoccur.get(curr);
                endPartition = Math.max(endPartition , lastidx);
                if(endPartition == i){
                    ans.add(endPartition - startPartition + 1);
                    startPartition = i + 1;
                }
            }
                return ans;
        }
    }
