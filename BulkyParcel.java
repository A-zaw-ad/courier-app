package shipping;

public class BulkyParcel extends Parcel {
    private final int size;

    public BulkyParcel(String parcelId, int actualWeight, int size) {
        super(parcelId, actualWeight);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    @Override
    public int loadWeight() {
        int sizeCapacity = 2 * size;
        return Math.max(getActualWeight(), sizeCapacity);
    }
}
