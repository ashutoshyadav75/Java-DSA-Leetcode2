import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {

        Arrays.sort(heaters);

        int radius = 0;

        for (int house : houses) {

            int left = 0;
            int right = heaters.length - 1;

            while (left <= right) {

                int mid = left + (right - left) / 2;

                if (heaters[mid] < house) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            int rightDistance = left < heaters.length
                    ? heaters[left] - house
                    : Integer.MAX_VALUE;

            int leftDistance = right >= 0
                    ? house - heaters[right]
                    : Integer.MAX_VALUE;

            int nearest = Math.min(leftDistance, rightDistance);

            radius = Math.max(radius, nearest);
        }

        return radius;
    }
}