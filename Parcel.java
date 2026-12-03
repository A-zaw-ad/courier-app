package shipping;

public abstract class Parcel implements Loadable {
    private final String parcelId;
    private final int actualWeight;

    public Parcel(String parcelId, int actualWeight) {
        this.parcelId = parcelId;
        this.actualWeight = actualWeight;
    }

    public String getParcelId() {
        return parcelId;
    }

    public int getActualWeight() {
        return actualWeight;
    }

    public abstract int loadWeight();

    @Override
    public boolean canFit(int remaining) {
        return loadWeight() <= remaining;
    }

    public boolean canFit(int remaining, int reserved) {
        int availableCapacity = remaining - reserved;
        if (availableCapacity < 0) {
            return false;
        }
        return canFit(availableCapacity);
    }
}
