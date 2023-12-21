package itransport.oim.intf.umh;

import java.sql.SQLException;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1
 */

abstract class ULinkStatusContainer {
	
	protected ULogger _log = ULogger.getLogger(this.getClass());
	
    protected String eqptCode = ""; // identifier for the type of link
    private boolean curIntStatus = false;
    private boolean curExtStatus = false;
    private boolean prevIntStatus = false;
    private boolean prevExtStatus = false;
    private boolean firstStatusReceived = false;

    /**
     * Reset flag for indicating whether the first link status information has been received
     */
    protected synchronized void resetFirstStatusReceived() {
        firstStatusReceived = false;
    }

    /**
     * Get the current overall link status
     * @return Overall link status AFTER the current link status is received
     */
    protected synchronized boolean getCurrentStatus() {
        return curIntStatus && curExtStatus;
    }

    /**
     * Get the previous overall link status
     * @return Overall link status BEFORE the current link status is received
     */
    protected synchronized boolean getPreviousStatus() {
        return prevIntStatus && prevExtStatus;
    }

    /**
     * Handle status change if a link status change has occurred, or if link status is sent for the first time
     * @return true if no error occur from handling the new link status, false otherwise
     */
    private boolean handleCurrentStatus() {
        boolean curOverallStatus = getCurrentStatus();
        boolean prevOverallStatus = getPreviousStatus();
        if (!firstStatusReceived || (prevOverallStatus ^ curOverallStatus)) {
            return handleStatusChange(curOverallStatus);
        }
        else {
            return true;
        }
    }

    /**
     * Update internal link status
     * @param status New internal link status
     * @return true if no error occur from handling the new link status, false otherwise
     */
    protected synchronized boolean setCurrentIntStatus(boolean status) {
        prevIntStatus = curIntStatus;
        curIntStatus = status;
        return handleCurrentStatus();
    }

    /**
     * Update external link status
     * @param status New external link status
     * @return true if no error occur from handling the new link status, false otherwise
     */
    protected synchronized boolean setCurrentExtStatus(boolean status) {
        prevExtStatus = curExtStatus;
        curExtStatus = status;
        return handleCurrentStatus();
    }

    /**
     * Handling for detected status change
     * @param newStatus New status
     * @return true if no error occur from handling the new link status, false otherwise
     */
    protected boolean handleStatusChange(boolean newStatus) {
        itransport.oim.intf.umh.corba.EqptStatus eqpStatus = new itransport.oim.intf.umh.corba.EqptStatus();
        eqpStatus.DetDateTime = System.currentTimeMillis();
        eqpStatus.EqptCode = this.eqptCode;
        eqpStatus.Status = newStatus;

        try {
            ULocator.getInstance().bufferManager.getDBBufferOutEqpStatus().conditionalPut(eqpStatus);
        }
        catch (SQLException ex) {
            _log.exception(ex);
            return false;
        }
        return true;
    }
}