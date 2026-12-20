class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums)-sumMin(nums);
    }
        public long sumMax(int[] nums){
            int n=nums.length;
            long sum=0;
            Stack<Integer> st=new Stack<>();
            int[] left=new int[n];
            int[] right=new int[n];

            for(int i=0;i<n;i++){
                while(!st.isEmpty() && nums[st.peek()]<=nums[i]){
                    st.pop();
                }
                left[i]=st.isEmpty() ? -1:st.peek();
                st.push(i);
            }
            st.clear();
            for(int i=n-1;i>=0;i--){
                while(!st.isEmpty() && nums[st.peek()]<nums[i]){
                    st.pop();
                }
                right[i]=st.isEmpty() ? n : st.peek();
                st.push(i);
            }
            for(int i=0;i<n;i++){
                long count =(long)(i-left[i])*(right[i]-i);
                sum+=count * nums[i];
            }
            return sum;
        }
        public long sumMin(int[] nums){
            int n=nums.length;
            long sum=0;

            Stack<Integer> st=new Stack<>();
            int[] left=new int[n];
            int[] right=new int[n];
            for(int i=0;i<n;i++){
                while(!st.isEmpty() && nums[st.peek()]>=nums[i]){
                    st.pop();
                }
                left[i]=st.isEmpty() ? -1 : st.peek();
                st.push(i);
            }
            st.clear();
            for(int i=n-1;i>=0;i--){
                while(!st.isEmpty() && nums[st.peek()]>nums[i]){
                    st.pop();
                }
                right[i]=st.isEmpty() ? n : st.peek();
                st.push(i);
            }
            for(int i=0;i<n;i++){
                long count=(long)(i-left[i]) * (right[i]-i);
                sum+=count*nums[i];
            }
            return sum;
        
        }
    
       
    }
