
// Copyright (c) 2001, 2005, Oracle. All rights reserved.  
package oracle.dmt.op.re.reapidemo.version;
import oracle.dmt.op.util.version.VersionBase;
/**
 * A Class class.
 * <P>
 * @author Sunil Venkayala
 */
public class Version extends VersionBase {

    /**
     * Constructor
     */
    public Version() {
        super(
            PRODUCT_NAME,
            COMPONENT_NAME,
            VERSION,
            RELEASE_STATUS
        );
    }

    //--------------------------------------------------------------------------
    //CONSTANT VARIABLES
    //--------------------------------------------------------------------------
    public static final String PRODUCT_NAME = "Oracle Personalization";
    public static final String COMPONENT_NAME = "(REAPIDemo)";
    public static final String VERSION = "10.1.2.0.2";
    public static final String RELEASE_STATUS = "PRODUCTION";

}

