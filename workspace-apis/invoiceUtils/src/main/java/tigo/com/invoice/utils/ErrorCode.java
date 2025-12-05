/**
 * 
 */
package tigo.com.invoice.utils;



public enum ErrorCode {

	/** Constant that defines the code PARAMETERS_ERROR. */
	PARAMETERS_ERROR(ErrorCode.CONSTANT_ERROR_2, "Invalid parameters");

	/** Constant that defines the code CONSTANT_ERROR_2. */
	private static final int CONSTANT_ERROR_2 = 202;
        

	/** Attribute that stores _error. */
	private int _error;

	/** Attribute that stores _message. */
	private String _message;

	/**
	 * Instantiates a new code exception.
	 * 
	 * @param error
	 *            the error
	 * @param message
	 *            the message
	 */
	private ErrorCode(final int error, final String message) {
		this._error = error;
		this._message = message;
	}

	/**
	 * Gets the error.
	 * 
	 * @return the _error
	 */
	public int getError() {
		return _error;
	}

	/**
	 * Sets the error.
	 *
	 * @param error
	 *            the new error
	 */
	public void setError(final int error) {
		this._error = error;
	}

	/**
	 * Gets the message.
	 * 
	 * @return the _message
	 */
	public String getMessage() {
		return _message;
	}

	/**
	 * Sets the message.
	 *
	 * @param message
	 *            the new message
	 */
	public void setMessage(final String message) {
		this._message = message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Enum#toString()
	 */
	@Override
	public String toString() {
		return "Failed: Code " + _error + " Message " + _message;

	}
}
