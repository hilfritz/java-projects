package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMSALKDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMSALKDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSALKDataStruct {
  ...
};
 * </pre>
 */
public final class SMSALKDataStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteID;
  
  public short salkNo;
  
  public byte phaseTime;
  
  public byte voteValue;
  
  public byte byte1;
  
  public byte byte6;
  
  public byte byte7;
  
  public itransport.SMLaneDataStruct[] laneData;

  public SMSALKDataStruct () {
  }

  public SMSALKDataStruct (final short siteID, 
                           final short salkNo, 
                           final byte phaseTime, 
                           final byte voteValue, 
                           final byte byte1, 
                           final byte byte6, 
                           final byte byte7, 
                           final itransport.SMLaneDataStruct[] laneData) {
    this.siteID = siteID;
    this.salkNo = salkNo;
    this.phaseTime = phaseTime;
    this.voteValue = voteValue;
    this.byte1 = byte1;
    this.byte6 = byte6;
    this.byte7 = byte7;
    this.laneData = laneData;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SMSALKDataStruct {");
    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_printMap == null) {
      synchronized (this) {
        if (_printMap == null) {
          justCreated = true;
          _printMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      if (_printMap.get(_currentThread) != null) {
        _ret.append("...}");
        return _ret.toString();
      }
    }
    _printMap.put(_currentThread, this);
    _ret.append("\n");
    _ret.append("short siteID=");
    _ret.append(siteID);
    _ret.append(",\n");
    _ret.append("short salkNo=");
    _ret.append(salkNo);
    _ret.append(",\n");
    _ret.append("byte phaseTime=");
    _ret.append(phaseTime);
    _ret.append(",\n");
    _ret.append("byte voteValue=");
    _ret.append(voteValue);
    _ret.append(",\n");
    _ret.append("byte byte1=");
    _ret.append(byte1);
    _ret.append(",\n");
    _ret.append("byte byte6=");
    _ret.append(byte6);
    _ret.append(",\n");
    _ret.append("byte byte7=");
    _ret.append(byte7);
    _ret.append(",\n");
    _ret.append("itransport.SMLaneDataStruct[] laneData=");
    _ret.append("{");
    if (laneData == null) {
      _ret.append(laneData);
    } else {
      for (int $counter120 = 0; $counter120 < laneData.length; $counter120++) {
        _ret.append(laneData[$counter120]);
        if ($counter120 < laneData.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append("\n");
    _printMap.remove(_currentThread);
    _ret.append("}");
    return _ret.toString();
  }

  private transient java.util.Hashtable _cmpMap = null;
  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_cmpMap == null) {
      synchronized (this) {
        if (_cmpMap == null) {
          justCreated = true;
          _cmpMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      final java.lang.Object _cmpObj;
      _cmpObj= _cmpMap.get(_currentThread);
      if (_cmpObj != null) return o == _cmpObj;
    }
    if (o instanceof itransport.SMSALKDataStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SMSALKDataStruct obj = (itransport.SMSALKDataStruct)o;
      boolean res = true;
      do {
          res = this.siteID == obj.siteID;
        if (!res) break;
          res = this.salkNo == obj.salkNo;
        if (!res) break;
        res = this.phaseTime == obj.phaseTime;
        if (!res) break;
        res = this.voteValue == obj.voteValue;
        if (!res) break;
        res = this.byte1 == obj.byte1;
        if (!res) break;
        res = this.byte6 == obj.byte6;
        if (!res) break;
        res = this.byte7 == obj.byte7;
        if (!res) break;
        if (res = (this.laneData.length == obj.laneData.length)) {
          for (int $counter121 = 0; res && $counter121 < this.laneData.length; $counter121++) {
            res = this.laneData[$counter121] == obj.laneData[$counter121] ||
             (this.laneData[$counter121] != null && obj.laneData[$counter121] != null && this.laneData[$counter121].equals(obj.laneData[$counter121]));
          }
        }
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
