class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String s:strs)
        {
            String f=freq(s);
            if(map.containsKey(f))
            {
                List<String> list=map.get(f);
                list.add(s);
            }
            else
            {
                List<String> list=new ArrayList<>();
                list.add(s);
                map.put(f,list);
            }
        }
        return new ArrayList<>(map.values());
    }
    public String freq(String s)
    {
        int[] arr=new int[26];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)-'a']++;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<26;i++)
        {
            sb.append("#").append(arr[i]);
        }
        return sb.toString();
    }
}
