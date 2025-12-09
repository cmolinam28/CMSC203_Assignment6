import java.util.InputMismatchException;

//Custom exception class for input mismatches

public class CustomInputMismatchException extends InputMismatchException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CustomInputMismatchException() {
        super("Invalid input type.");
    }

    public CustomInputMismatchException(String message) {
        super(message);
    }
}