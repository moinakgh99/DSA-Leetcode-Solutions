class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int diff[] = new int[n];
        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int v = lights[i];
                int left = Math.max(0, i-v);
                int right = Math.min(n-1, i+v);

                diff[left]++;

                if(right + 1 < n) diff[right + 1]--;
            }
        }

        int sum = 0, c = 0;
        for(int i = 0; i < n; i++) {
            sum += diff[i];

            if(sum == 0) {
                c++;  // bulb lagana h vh p ..

                sum += 1;

                int right = Math.min(n-1, i+2);
                if(right + 1 < n) diff[right + 1]--;
            }
        }

        return c;
    }
}