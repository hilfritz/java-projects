package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLabelGeneralStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLabelGeneralStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLabelGeneralStruct {
  ...
};
 * </pre>
 */
public final class IrLabelGeneralStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.IR_Label LABEL_TYPE;
  
  public org.omg.CORBA.Any LABELS;

  public IrLabelGeneralStruct () {
  }

  public IrLabelGeneralStruct (final itransport.IR_Label LABEL_TYPE, 
                               final org.omg.CORBA.Any LABELS) {
    this.LABEL_TYPE = LABEL_TYPE;
    this.LABELS = LABELS;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrLabelGeneralStruct {");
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
    _ret.append("itransport.IR_Label LABEL_TYPE=");
    _ret.append(LABEL_TYPE);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any LABELS=");
    _ret.append(LABELS);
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
    if (o instanceof itransport.IrLabelGeneralStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.IrLabelGeneralStruct obj = (itransport.IrLabelGeneralStruct)o;
      boolean res = true;
      do {
        res = this.LABEL_TYPE == obj.LABEL_TYPE ||
         (this.LABEL_TYPE != null && obj.LABEL_TYPE != null && this.LABEL_TYPE.equals(obj.LABEL_TYPE));
        if (!res) break;
        res = this.LABELS == obj.LABELS ||
         (this.LABELS != null && obj.LABELS != null && this.LABELS.equals(obj.LABELS));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
