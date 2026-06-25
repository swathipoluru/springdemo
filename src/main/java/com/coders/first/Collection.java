package com.coders.first;

import org.springframework.stereotype.Component;

@Component
public class Collection {

    private int collectionId;
    private String collectionName;
    private String collectionLocation;

    public Collection() {
    }

    public Collection(int collectionId, String collectionName, String collectionLocation) {
        this.collectionId = collectionId;
        this.collectionName = collectionName;
        this.collectionLocation = collectionLocation;
    }

    public int getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(int collectionId) {
        this.collectionId = collectionId;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public String getCollectionLocation() {
        return collectionLocation;
    }

    public void setCollectionLocation(String collectionLocation) {
        this.collectionLocation = collectionLocation;
    }

    @Override
    public String toString() {
        return "Collection [collectionId=" + collectionId +
                ", collectionName=" + collectionName +
                ", collectionLocation=" + collectionLocation + "]";
    }
}