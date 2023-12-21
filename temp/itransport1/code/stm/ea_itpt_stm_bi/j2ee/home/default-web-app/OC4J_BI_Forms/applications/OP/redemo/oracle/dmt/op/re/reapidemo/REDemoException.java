// Copyright (c) 2001 Oracle
package oracle.dmt.op.re.reapidemo;

/**
 * Provides a commen platform for a HttpServlet implementing REAPI.
 */
public class REDemoException extends Exception {

    public REDemoException() {
        super();
    }

    public REDemoException(String str) {
        super(str);
    }

    public REDemoException(Throwable exp) {
        super(exp.getMessage());
    }
}
