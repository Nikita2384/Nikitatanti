class Solution {
    public int numRescueBoats(int[] people, int limit) {
        
        Arrays.sort(people);
        int LiteWeightPeople =0;
        int HeavyWeightPeople = people.length-1;
        int NumberOfBoats = 0;
        while(LiteWeightPeople <= HeavyWeightPeople){
            if(people[LiteWeightPeople] + people[HeavyWeightPeople] <= limit){
                ++LiteWeightPeople;
            }
            --HeavyWeightPeople;
            ++NumberOfBoats;

        }
        return NumberOfBoats;    
    }
}