package shipping;

public class RegularParcel extends Parcel {

    public RegularParcel(String parcelId, int actualWeight) {
        super(parcelId, actualWeight);
    }

    @Override
    public int loadWeight() {
        return getActualWeight();
    }
}
