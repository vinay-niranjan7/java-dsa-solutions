class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int bulb : bulbs) {
            if (list.contains(bulb)) {
                list.remove(Integer.valueOf(bulb));
            } else {
                list.add(bulb);
            }
        }

        Collections.sort(list);
        return list;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna