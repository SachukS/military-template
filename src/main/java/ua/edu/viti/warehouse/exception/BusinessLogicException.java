package ua.edu.viti.warehouse.exception;

public class BusinessLogicException extends BaseException {

    public BusinessLogicException(String message) {
        super(message);
    }

    public BusinessLogicException(String message, Throwable cause) {
        super(message, cause);
    }
}
