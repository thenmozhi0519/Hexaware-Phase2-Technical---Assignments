public class Task5 {

    static boolean isRoutePalindrome(String route) {
        String cleaned = route.toLowerCase().replaceAll("[^a-z0-9]+", " ").trim();
        String[] codes = cleaned.split(" ");

        int left = 0;
        int right = codes.length - 1;

        while (left < right) {
            if (!codes[left].equals(codes[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] routes = {
            "DEL-MUM-BLR-MUM-DEL",
            "del > mum > blr > mum > DEL",
            "DEL, MUM, CHE, HYD, CHE, MUM, DEL",
            "DEL-MUM-BLR-CHE",
            "DEL-MUM-BLR-DEL",
            "KOL"
        };

        for (int i = 0; i < routes.length; i++) {
            System.out.println(routes[i] + "  ->  palindrome? " + isRoutePalindrome(routes[i]));
        }
    }
}
