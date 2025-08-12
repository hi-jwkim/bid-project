package dexcore.common.store;

public class StorageException extends RuntimeException {

	private static final long serialVersionUID = 1544769387442247754L;

	public StorageException(String message) {
        super(message);
    }

    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
