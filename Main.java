package app;

import shipping.BulkyParcel;
import shipping.Loadable;
import shipping.Parcel;
import shipping.RegularParcel;

public class Main {
    public static void main(String[] args) {
        Parcel[] parcels = {
            new RegularParcel("P1", 6),
            new BulkyParcel("P2", 5, 4),
            new BulkyParcel("P3", 7, 2),
            new RegularParcel("P4", 4)
        };

        int remainingCapacity = 20;
        int reservedCapacity = 2;
        int loadedCount = 0;
        int extraCapacityConsumed = 0;

        System.out.println("--- Loading Parcels in Arrival Order ---");
        for (Parcel parcel : parcels) {
            int loadWeight = parcel.loadWeight();
            boolean fits = parcel.canFit(remainingCapacity, reservedCapacity);

            if (fits) {
                remainingCapacity -= loadWeight;
                loadedCount++;
                extraCapacityConsumed += (loadWeight - parcel.getActualWeight());
                System.out.println("ID: " + parcel.getParcelId()
                        + " | Load Weight: " + loadWeight
                        + " | Status: Loaded");
            } else {
                System.out.println("ID: " + parcel.getParcelId()
                        + " | Load Weight: " + loadWeight
                        + " | Status: Skipped");
            }
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Number of parcels loaded: " + loadedCount);
        System.out.println("Final remaining capacity: " + remainingCapacity);
        System.out.println("Total extra capacity consumed by loaded parcels: " + extraCapacityConsumed);

        System.out.println("\n--- Separate Vehicle Check (P3) ---");
        Loadable p3Loadable = parcels[2];
        boolean fitsSeparateVehicle = p3Loadable.canFit(7);
        System.out.println("Can P3 fit in a separate empty vehicle with capacity 7 (no reserve)? "
                + fitsSeparateVehicle);
    }
}
