package dexcore.common.store;

public class StorageProperties {

    /**
     * Folder location for storing files
     */
    private String location = "upload-dir";

    public String agetLocation() {
        return location;
    }

    public void asetLocation(String location) {
        this.location = location;
    }

}
