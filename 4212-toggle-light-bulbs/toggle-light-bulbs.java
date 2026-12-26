class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     ArrayList<Integer> on=new ArrayList<>();
     for(int bul:bulbs)
     {
        if(on.contains(bul))
        {
            on.remove(Integer.valueOf(bul));
        }
        else{
        on. add(bul);
     }
     }
     Collections.sort(on);
     return on;
    

    }
}