class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];
        
        // Flip the switch for every bulb in the list
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        // Collect all bulbs that are true (ON) in ascending order
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}
