package itransport.oim.intf.kpe.exception;

import itransport.utils.exception.ApplicationException;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

@SuppressWarnings("serial")
public class IRHelperException extends ApplicationException {
    private final static String DEFAULT_EXCEPTION_MESSAGE = "General IRHelper Exception";
    
    /**
     * Construct a <code>IRHelperException</code> without any parameter passed in
     * <p>
     * Using default message : DEFAULT_EXCEPTION_MESSAGE
     * */
    public IRHelperException() {
        super(DEFAULT_EXCEPTION_MESSAGE);
    }
    
    /**
     * Construct a <code>IRHelperException</code> with the specified
     * <p>
     * detail message
     * 
     * @param message
     *            String
     * */
    public IRHelperException(String message) {
        super(message);
    }
    
    /**
     * Construct a <code>IRHelperException</code> with the specified
     * <p>
     * root cause
     * 
     * @param cause
     *            Throwable
     * */
    public IRHelperException(Throwable cause) {
        super(DEFAULT_EXCEPTION_MESSAGE, cause);
    }
    
    /**
     * Construct a <code>IRHelperException</code> with the specified
     * <p>
     * message detail and root cause
     * 
     * @param message
     *            String
     * @param cause
     *            Throwable
     * */
    public IRHelperException(String message, Throwable cause) {
        super(message, cause);
    }
}