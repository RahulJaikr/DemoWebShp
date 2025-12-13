package shop.test;

public class FrameWorkException extends RuntimeException {

    public FrameWorkException(String message) {
        super(message);
    }

    // you can also add error code or other info
    public FrameWorkException(String message, Throwable cause) {
        super(message, cause);
    }
}


