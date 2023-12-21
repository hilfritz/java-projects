package itransport.oim.intf.umh;

import java.util.Hashtable;
import java.util.Map;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2
 */

abstract class UStatusContainer {

	protected String _clName = this.getClass().getName();
    protected ULogger _log = ULogger.getLogger(this.getClass());
    protected final Hashtable _hashtable = new Hashtable();

    public UStatusContainer() {
    }

    protected synchronized Object setValue(String key, Object value) {
        return _hashtable.put(key, value);
    }

    protected synchronized Object[] setValue(String[] keys, Object[] values) {
        Object[] oldValues = new Object[keys.length];
        for (int i=0; i<keys.length; i++)
            oldValues[i] = _hashtable.put(keys[i], values[i]);
        return oldValues;
    }

    protected synchronized void setValue(Map map) {
        _hashtable.putAll(map);
    }

    protected synchronized Object removeValue(String key) {
        return _hashtable.remove(key);
    }

    protected synchronized Object[] removeValue(String[] keys) {
        Object[] values = new Object[keys.length];
        for (int i=0; i<keys.length; i++)
            values[i] = _hashtable.remove(keys[i]);
        return values;
    }

    @Override
	public synchronized String toString() {
        return _hashtable.toString();
    }


/////////////////////////////////////////////////////
    /**
     * Clear all entries in the underlying hashtable
     */
    protected synchronized void clear() {
        _hashtable.clear();
    }

    /**
     * Get the value(status) corresponding to a key defining an equipment
     * @param key name of the monitored equipment
     * @return the status of the monitored equipment
     * @throws Exception
     */
    protected Object getValue(String key) throws Exception {
        Object value = _hashtable.get(key);
        if (value == null)
            throw new KeyNotFoundException();
        return value;
    }

    /**
     * Check whether an equipment status is received for the first time
     * @param key name of the monitored equipment
     * @return true if the status for the monitored equipment is received for the first time
     */
    protected boolean isInitStatus(String key) {
        boolean res = true;
        try {
            res = (getValue(key) != null) ? false : true;
        }
        catch (KeyNotFoundException ex) {
            // expected exception when key is not found in hashtable, i.e. when the status has not been updated prior to this
        }
        catch (Exception ex) {
            _log.exception(ex);
        }
        return res;
    }

    /**
     * Get the combined status of the list of equipment specified in keys
     * @param keys list of equipment names
     * @return true if the combined status of the list of related equipment is true, false otherwise
     */
    protected boolean getCombinedStatus(String[] keys) {
        int keyCount = keys.length;
        boolean[] values = new boolean[keyCount];
        boolean combinedStatus = true;

        for (int i=0; i<keyCount; i++) {
            boolean res = false;
            try {
                Object obj = getValue(keys[i]);
                res = ((obj != null) ? ((Boolean) obj).booleanValue() : false);
            }
            catch (KeyNotFoundException ex) {
                // expected exception when key is not found in hashtable, i.e. when the status has not been updated prior to this
            }
            catch (Exception ex) {
                _log.exception(ex);
            }
            values[i] = res;
        }

        // combine status
        for (int i=0; i<keyCount; i++) {
            combinedStatus &= values[i];
        }
        return combinedStatus;
    }

    /**
     * Get the combined tri-state status of the list of equipment specified in keys
     * @param keys list of equipment names
     * @return combined tri-state status of the list of equipment (true if all are true, undefined if all are undefined, false if at least one is false)
     */
    protected TriState getCombinedTriStateStatus(String[] keys) {
        int keyCount = keys.length;
        Object[] values = new Object[keyCount];
        TriState combinedStatus = TriState.UNDEFINED;

        for (int i=0; i<keyCount; i++) {
            Object res = null;
            try {
                Object obj = getValue(keys[i]);
                res = obj;
            }
            catch (KeyNotFoundException ex) {
                // expected exception when key is not found in hashtable, i.e. when the status has not been updated prior to this
            }
            catch (Exception ex) {
                _log.exception(ex);
            }
            values[i] = res;
        }

        // combine status
        // condition for combined status isUndefined: ALL contributing status are undefined
        // condition for combined status isTrue: ALL contributing status are true
        // condition for combined status isFalse: At least 1 contributing status is false, the others may be true or undefined
        boolean isTrue = true;
        boolean isUndefined = true;
        for (int i=0; i<keyCount; i++) {
            isTrue &= (values[i] != null) ? ((Boolean) values[i]).booleanValue() : false;
            //isFalse &= (values[i] != null) ? !((Boolean) values[i]).booleanValue() : true;
            isUndefined &= (values[i] == null) ? true : false;
        }

       combinedStatus = isUndefined ? TriState.UNDEFINED : (isTrue ? TriState.TRUE : TriState.FALSE);

        String statusList = keys[0];
        for (int i=1; i<keys.length; i++)
            statusList += ", " + keys[i];
        _log.debug("",statusList + " CombinedStatus: " + combinedStatus.toString(),0);

        return combinedStatus;
    }

    class StatusHolder {
        public String eqpStatusCode = ""; // code for identifying the eqpt
        public TriState currentStatus = TriState.UNDEFINED; // current tri-state status for the eqpt
        public boolean initStatus = false; // whether this is the initial status for the eqpt
        public boolean statusChanged = false; // whether the eqpt status has changed since last update
        public StatusHolder(String eqpStatusCode, TriState currentStatus, boolean initStatus, boolean statusChanged) {
            this.eqpStatusCode = eqpStatusCode;
            this.currentStatus = currentStatus;
            this.initStatus = initStatus;
            this.statusChanged = statusChanged;
        }
        @Override
		public String toString() {
            StringBuffer strBuf = new StringBuffer();
            strBuf.append("{ eqpStatusCode=" + eqpStatusCode);
            strBuf.append(", currentStatus=" + currentStatus.toString());
            strBuf.append(", is_initStatus=" + initStatus);
            strBuf.append(", statusChanged=" + statusChanged);
            strBuf.append(" }");
            return strBuf.toString();
        }
    }


}

/**
 * Exception class for failure to find key in hashtable
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2
 */
class KeyNotFoundException extends Exception {
    public KeyNotFoundException() {
        super("Key not found");
    }
}

/**
 * <p>Title: UMH Interface - TriState</p>
 * <p>Description: Class for supporting a tri-state system (true, false, undefined)</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2
 */
final class TriState {
    private static final int _int_TRUE = 1;
    private static final int _int_FALSE = 0;
    private static final int _int_UNDEFINED = -1;
    public static final TriState TRUE = new TriState(_int_TRUE);
    public static final TriState FALSE = new TriState(_int_FALSE);
    public static final TriState UNDEFINED = new TriState(_int_UNDEFINED);
    private int value;

    private TriState(int value) {
        this.value = value;
    }

    /**
     * Return the integer representation of the TriState object
     * @return integer representation of the TriState object
     */
    public int intValue() {
        return value;
    }

    /**
     * Compare the TriState object against the specified object
     * @param obj object for comparison
     * @return true if the TriState object is equal to the specified object, false otherwise
     */
    @Override
	public boolean equals(Object obj) {
        if (obj instanceof TriState) {
            return value == ((TriState) obj).intValue();
        }
        return false;
    }

    /**
     * Return a TriState object based on the specified state value
     * @param state value of the TriState object
     * @return TriState object based on the specified state value
     */
    public static TriState valueOf(int state) {
        switch(state) {
            case _int_TRUE: return TRUE;
            case _int_FALSE: return FALSE;
            case _int_UNDEFINED: return UNDEFINED;
            default: return null;
        }
    }

    /**
     * Return the value of the TriState Object as a Boolean object
     * @param state value of the TriState object
     * @return boolean value of the TriState value, null if it is undefined
     */
    public static Boolean valueOf(TriState state) {
        return (isUndefined(state) ? null : Boolean.valueOf(isTrue(state)));
    }

    /**
     * Check whether the TriState value is true
     * @param state value of the TriState object
     * @return true if the TriState value is true, false otherwise
     */
    public static boolean isTrue(TriState state) {
        return (state.intValue() == _int_TRUE) ? true : false;
    }

    /**
     * Check whether the TriState value is false
     * @param state value of the TriState object
     * @return true if the TriState value is false, false otherwise
     */
    public static boolean isFalse(TriState state) {
        return (state.intValue() == _int_FALSE) ? true : false;
    }

    /**
     * Check whether the TriState value is undefined
     * @param state value of the TriState object
     * @return true if the TriState value is undefined, false otherwise
     */
    public static boolean isUndefined(TriState state) {
        return (state.intValue() == _int_UNDEFINED) ? true : false;
    }

    /**
     * Return the string representation of the TriState object
     * @return string representation of the TriState value
     */
    @Override
	public String toString() {
        switch(value) {
            case _int_TRUE: return "true";
            case _int_FALSE: return "false";
            case _int_UNDEFINED: return "undefined";
            default: return "???";
        }
    }
}