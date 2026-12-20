import java.util.LinkedHashMap;

public class Task2 {
    public static void main(String[] args) {

        String[] scans = {
            "TRK1001,DEL", "TRK1002,MUM", "TRK1001,BLR", "TRK1003,DEL", "TRK1002,MUM",
            "TRK1004,HYD", "TRK1003,CHE", "TRK1005,KOL", "TRK1004,HYD", "TRK1001,DEL"
        };

        LinkedHashMap<String, String> lastHub = new LinkedHashMap<String, String>();

        LinkedHashMap<String, Integer> scanCount = new LinkedHashMap<String, Integer>();

        for (int i = 0; i < scans.length; i++) {
            String[] parts = scans[i].split(",");
            String parcel = parts[0];
            String hub = parts[1];

            lastHub.put(parcel, hub);

            String key = parcel + "@" + hub;
            if (scanCount.containsKey(key)) {
                scanCount.put(key, scanCount.get(key) + 1);
            } else {
                scanCount.put(key, 1);
            }
        }

        System.out.println("=== Lookup: parcel evlo hub la irukku ===");
        String[] toCheck = {"TRK1001", "TRK1004", "TRK9999"};
        for (int i = 0; i < toCheck.length; i++) {
            if (lastHub.containsKey(toCheck[i])) {
                System.out.println(toCheck[i] + " -> last scanned at " + lastHub.get(toCheck[i]));
            } else {
                System.out.println(toCheck[i] + " -> not found");
            }
        }
        System.out.println();

        System.out.println("=== Parcels scanned twice at the same hub ===");
        int duplicateCount = 0;
        for (String key : scanCount.keySet()) {
            if (scanCount.get(key) > 1) {
                String[] parts = key.split("@");
                System.out.println("Parcel " + parts[0] + " scanned " + scanCount.get(key)
                        + " times at hub " + parts[1]);
                duplicateCount++;
            }
        }
        System.out.println("Total duplicate scans found: " + duplicateCount);
    }
}
