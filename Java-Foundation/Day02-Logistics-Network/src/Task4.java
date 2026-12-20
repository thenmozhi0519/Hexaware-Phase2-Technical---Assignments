public class Task4 {
    public static void main(String[] args) {

        int[] parcels = {120, 95, 80, 60, 55, 70, 150, 300, 420, 380, 310, 280,
                         260, 290, 330, 400, 520, 610, 580, 450, 320, 240, 180, 140};
        int windowSize = 4;

        int sum = 0;
        for (int i = 0; i < windowSize; i++) {
            sum = sum + parcels[i];
        }
        int bestSum = sum;
        int bestStart = 0;

        for (int i = windowSize; i < parcels.length; i++) {
            sum = sum + parcels[i] - parcels[i - windowSize];
            if (sum > bestSum) {
                bestSum = sum;
                bestStart = i - windowSize + 1;
            }
        }

        double average = bestSum / (double) windowSize;
        int bestEnd = bestStart + windowSize - 1;

        System.out.println("Hourly parcel counts : 24 hours");
        System.out.println("Busiest 4-hour window: hour " + bestStart + " to hour " + bestEnd);
        System.out.println("Total parcels        : " + bestSum);
        System.out.println("Average per hour     : " + average);
    }
}
