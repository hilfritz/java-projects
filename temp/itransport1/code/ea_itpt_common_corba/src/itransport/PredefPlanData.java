package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PredefPlanData
 * <li> <b>Repository Id</b> IDL:itransport/PredefPlanData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PredefPlanData {
  ...
};
 * </pre>
 */
public final class PredefPlanData implements org.omg.CORBA.portable.IDLEntity {
  
  public int ppID;
  
  public java.lang.String ppDesc;
  
  public short ppType;
  
  public int externalID;
  
  public short inhibition;
  
  public short fireMode;
  
  public short deactivation;
  
  public itransport.PPCmdData[] cmdList;

  public PredefPlanData () {
    ppDesc = "";
  }

  public PredefPlanData (final int ppID, 
                         final java.lang.String ppDesc, 
                         final short ppType, 
                         final int externalID, 
                         final short inhibition, 
                         final short fireMode, 
                         final short deactivation, 
                         final itransport.PPCmdData[] cmdList) {
    this.ppID = ppID;
    this.ppDesc = ppDesc;
    this.ppType = ppType;
    this.externalID = externalID;
    this.inhibition = inhibition;
    this.fireMode = fireMode;
    this.deactivation = deactivation;
    this.cmdList = cmdList;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PredefPlanData {");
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
    _ret.append("int ppID=");
    _ret.append(ppID);
    _ret.append(",\n");
    _ret.append("java.lang.String ppDesc=");
    _ret.append(ppDesc != null?'\"' + ppDesc + '\"':null);
    _ret.append(",\n");
    _ret.append("short ppType=");
    _ret.append(ppType);
    _ret.append(",\n");
    _ret.append("int externalID=");
    _ret.append(externalID);
    _ret.append(",\n");
    _ret.append("short inhibition=");
    _ret.append(inhibition);
    _ret.append(",\n");
    _ret.append("short fireMode=");
    _ret.append(fireMode);
    _ret.append(",\n");
    _ret.append("short deactivation=");
    _ret.append(deactivation);
    _ret.append(",\n");
    _ret.append("itransport.PPCmdData[] cmdList=");
    _ret.append("{");
    if (cmdList == null) {
      _ret.append(cmdList);
    } else {
      for (int $counter29 = 0; $counter29 < cmdList.length; $counter29++) {
        _ret.append(cmdList[$counter29]);
        if ($counter29 < cmdList.length - 1) {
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
    if (o instanceof itransport.PredefPlanData) {
      _cmpMap.put(_currentThread, o);
      final itransport.PredefPlanData obj = (itransport.PredefPlanData)o;
      boolean res = true;
      do {
        res = this.ppID == obj.ppID;
        if (!res) break;
        res = this.ppDesc == obj.ppDesc ||
         (this.ppDesc != null && obj.ppDesc != null && this.ppDesc.equals(obj.ppDesc));
        if (!res) break;
        res = this.ppType == obj.ppType;
        if (!res) break;
        res = this.externalID == obj.externalID;
        if (!res) break;
        res = this.inhibition == obj.inhibition;
        if (!res) break;
        res = this.fireMode == obj.fireMode;
        if (!res) break;
        res = this.deactivation == obj.deactivation;
        if (!res) break;
          if (res = (this.cmdList.length == obj.cmdList.length)) {
            for (int $counter30 = 0; res && $counter30 < this.cmdList.length; $counter30++) {
              res = this.cmdList[$counter30] == obj.cmdList[$counter30] ||
               (this.cmdList[$counter30] != null && obj.cmdList[$counter30] != null && this.cmdList[$counter30].equals(obj.cmdList[$counter30]));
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
