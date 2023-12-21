package itransport.oim.intf.ts.common.exception;

import itransport.library.common.exception.ApplicationCheckedException;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * user define checked Exception <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class LinkManagerException
    extends ApplicationCheckedException {
    private final static String DEFAULT_EXCEPTION_MESSAGE = "General Link Manager Exception";

    /**
     * Construct a <code>LinkManagerException</code> without any parameter passed in <p>
     * Using default message : DEFAULT_EXCEPTION_MESSAGE
     * */
    public LinkManagerException() {
        super(DEFAULT_EXCEPTION_MESSAGE);
    }

    /**
     * Construct a <code>LinkManagerException</code> with the specified <p>
     * detail message
     *
     * @param message String
     * */
    public LinkManagerException(String message) {
        super(message);
    }

    /**
     * Construct a <code>LinkManagerException</code> with the specified <p>
     * root cause
     *
     * @param cause Throwable
     * */
    public LinkManagerException(Throwable cause) {
        super(DEFAULT_EXCEPTION_MESSAGE, cause);
    }

    /**
     * Construct a <code>LinkManagerException</code> with the specified <p>
     * message detail and root cause
     *
     * @param message String
     * @param cause Throwable
     * */
    public LinkManagerException(String message, Throwable cause) {
        super(message, cause);
    }
}
