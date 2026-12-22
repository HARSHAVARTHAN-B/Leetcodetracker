// Last updated: 12/22/2026, 2:23:05 PM
class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> uniqueNums = new HashSet<>();

        for (int num : arr) {
            boolean isDoubleNumContains = uniqueNums.contains(num * 2);
            boolean isDivideNumContains = uniqueNums.contains(num / 2);

            if (isDoubleNumContains
                    || num % 2 == 0 && isDivideNumContains) {
                return true;
            }

            uniqueNums.add(num);
        }

        return false;
    }
}