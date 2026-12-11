
import java.util.Arrays;

class Solution {

    public void reverse(int[] arr) {
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
    }

    public long minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {

        long cost = 0;

        Arrays.sort(horizontalCut);
        Arrays.sort(verticalCut);

        reverse(horizontalCut);
        reverse(verticalCut);

        int h = 0, v = 0;

        int hp = 1, vp = 1;

        while (h < horizontalCut.length && v < verticalCut.length) {

            if (horizontalCut[h] >= verticalCut[v]) {

                cost += (long) horizontalCut[h] * vp;
                hp++;
                h++;

            } else {

                cost += (long) verticalCut[v] * hp;
                vp++;
                v++;
            }
        }

        while (h < horizontalCut.length) {
            cost += (long) horizontalCut[h] * vp;
            hp++;
            h++;
        }

        while (v < verticalCut.length) {
            cost += (long) verticalCut[v] * hp;
            vp++;
            v++;
        }

        return cost;
    }
}
