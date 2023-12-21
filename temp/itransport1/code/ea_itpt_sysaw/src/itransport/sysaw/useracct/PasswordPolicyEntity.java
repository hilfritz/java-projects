package itransport.sysaw.useracct;

/**
 * <p>Title: SYSAW - PasswordPolicyEntity</p>
 * <p>Description: This class stores passowrd policy information.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100901  HG     Initial creation
 */
public class PasswordPolicyEntity {
    private int gracePeriod;
    private int maxRetryAllowed;
    private int pwdExpiryPeriod;

    public int getGracePeriod() {
        return gracePeriod;
    }

    public void setGracePeriod(int gracePeriod) {
        this.gracePeriod = gracePeriod;
    }

    public int getMaxRetryAllowed() {
        return maxRetryAllowed;
    }

    public void setMaxRetryAllowed(int maxRetryAllowed) {
        this.maxRetryAllowed = maxRetryAllowed;
    }

    public int getPwdExpiryPeriod() {
        return pwdExpiryPeriod;
    }

    public void setPwdExpiryPeriod(int pwdExpiryPeriod) {
        this.pwdExpiryPeriod = pwdExpiryPeriod;
    }
}
