public class HappyNumber {
        public static boolean isHappy(int n) {
            int slow = n;
            int fast = n;

            do {
                slow = findSquares(slow);                // move 1 step
                fast = findSquares(findSquares(fast));  // move 2 steps

                if (fast == 1) return true; // found happy number
            } while (slow != fast);

            return slow == 1; // cycle ends at 1 → happy
        }

        // Helper: sum of squares of digits
        private static int findSquares(int num) {
            int ans = 0;
            while (num > 0) {
                int rem = num % 10;
                ans += rem * rem;
                num /= 10;
            }
            return ans;
        }

        public static void main(String[] args) {
            int n1 = 19;
            int n2 = 2;

            System.out.println(n1 + " → Happy? " + isHappy(n1)); // true
            System.out.println(n2 + " → Happy? " + isHappy(n2)); // false
        }
    }

