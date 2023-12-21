package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMStruct {
  ...
};
 * </pre>
 */
public final class SMStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String regionName;
  
  public itransport.SMHeaderStruct header;
  
  public itransport.SMSALKDataStruct[] salkData;
  
  public itransport.SMPlan0DataStruct plan0;

  public SMStruct () {
    regionName = "";
  }

  public SMStruct (final java.lang.String regionName, 
                   final itransport.SMHeaderStruct header, 
                   final itransport.SMSALKDataStruct[] salkData, 
                   final itransport.SMPlan0DataStruct plan0) {
    this.regionName = regionName;
    this.header = header;
    this.salkData = salkData;
    this.plan0 = plan0;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SMStruct {");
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
    _ret.append("java.lang.String regionName=");
    _ret.append(regionName != null?'\"' + regionName + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.SMHeaderStruct header=");
    _ret.append(header);
    _ret.append(",\n");
    _ret.append("itransport.SMSALKDataStruct[] salkData=");
    _ret.append("{");
    if (salkData == null) {
      _ret.append(salkData);
    } else {
      for (int $counter128 = 0; $counter128 < salkData.length; $counter128++) {
        _ret.append(salkData[$counter128]);
        if ($counter128 < salkData.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("itransport.SMPlan0DataStruct plan0=");
    _ret.append(plan0);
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
    if (o instanceof itransport.SMStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SMStruct obj = (itransport.SMStruct)o;
      boolean res = true;
      do {
        res = this.regionName == obj.regionName ||
         (this.regionName != null && obj.regionName != null && this.regionName.equals(obj.regionName));
        if (!res) break;
        res = this.header == obj.header ||
         (this.header != null && obj.header != null && this.header.equals(obj.header));
        if (!res) break;
        if (res = (this.salkData.length == obj.salkData.length)) {
          for (int $counter129 = 0; res && $counter129 < this.salkData.length; $counter129++) {
            res = this.salkData[$counter129] == obj.salkData[$counter129] ||
             (this.salkData[$counter129] != null && obj.salkData[$counter129] != null && this.salkData[$counter129].equals(obj.salkData[$counter129]));
          }
        }
        if (!res) break;
        res = this.plan0 == obj.plan0 ||
         (this.plan0 != null && obj.plan0 != null && this.plan0.equals(obj.plan0));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
