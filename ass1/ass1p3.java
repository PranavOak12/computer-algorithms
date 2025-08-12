class ass1p3 {
    public boolean search(int[] nums, int target) {
        int st = 0;
        int end = nums.length-1;
        int mid = (st+end)/2;
        int ans = -1;
        while(nums[st] == nums[end] && st < end)
        {
            if(nums[st] == target)
            {
                return true;
            }
            st++;
            end--;
        }
        int num0 = nums[st];
        int numend = nums[end];
        while(st <= end)
        {
            mid = (st+end)/2;
            if(nums[mid] == target)
            {
                ans = mid;
                break;
            }
            else if(nums[mid] >= num0)
            {
                if(nums[mid] > target)
                {
                    if(target >= num0)
                    {
                        end = mid - 1;
                    }
                    else
                    {
                        st = mid + 1;
                    }
                }
                else if(nums[mid] < target)
                {
                    st = mid + 1;
                }
            }
            else if(nums[mid] <= numend)
            {
                if(nums[mid] > target)
                {
                    end = mid - 1;
                }
                else if(nums[mid] < target)
                {
                    if(target >= num0)
                    {
                        end = mid - 1;
                    }
                    else
                    {
                        st = mid + 1;
                    }
                }
            }
        }
        if(ans == -1)
        {
            return false;
        }
        else
        {
            return true;
        }
    }
}