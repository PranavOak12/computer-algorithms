public class ass1p5 {
    public int sparsesearch(String[] words, String s) {
        int ans = -1;
        int st = 0;
        int end = words.length-1;
        int mid = (st+end)/2;
        while(st <= end)
        {
            mid = (st+end)/2;
            if(words[mid] == "")
            {
                int right = mid - 1;
                int left = mid + 1;
                while (true) {
                    if (left < st && right > end) 
                    {
                        return -1;
                    }
                    else if (right <= end && !words[right].isEmpty()) 
                    {
                        mid = right;
                        break;
                    } 
                    else if (left >= st && !words[left].isEmpty()) {
                        mid = left;
                        break;
                    }
                    right++;
                    left--;
                }
            }
            else
            {
                if(words[mid] == s)
                {
                    ans = mid;
                    break;
                }
                else if(s.compareTo(words[mid]) < 0)
                {
                    end = mid - 1;
                }
                else if(s.compareTo(words[mid]) > 0)
                {
                    st = mid + 1;
                }
            }
        }
        return ans;
    }    
}
