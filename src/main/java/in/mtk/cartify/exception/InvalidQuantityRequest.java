package in.mtk.cartify.exception;

public class InvalidQuantityRequest extends RuntimeException {
    public InvalidQuantityRequest(String message) {
        super(message);
    }
}
