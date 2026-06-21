package org.example;

import java.util.Objects;

public class CD extends LibraryItem {
    Integer trackCount;
    public CD(Integer itemId, String itemName, String itemCreatorName, Integer trackCount){
        super(itemId, itemName, itemCreatorName);
        this.trackCount = trackCount;
    }
    @Override
    public String toString() {
        return "CD{" +
                "trackCount=" + trackCount +
                ", itemCreatorName='" + itemCreatorName + '\'' +
                ", itemName='" + itemName + '\'' +
                ", itemId=" + itemId +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CD cd = (CD) o;
        return Objects.equals(trackCount, cd.trackCount);
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), trackCount);
    }
}
