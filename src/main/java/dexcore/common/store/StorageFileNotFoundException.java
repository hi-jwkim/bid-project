package dexcore.common.store;


public class StorageFileNotFoundException extends StorageException {

	private static final long serialVersionUID = 8269147340609224279L;

	public StorageFileNotFoundException(String message) {
        super(message);
    }

    public StorageFileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}