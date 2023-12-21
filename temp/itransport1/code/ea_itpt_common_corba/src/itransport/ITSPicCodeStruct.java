package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITSPicCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/ITSPicCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITSPicCodeStruct {
  ...
};
 * </pre>
 */
public final class ITSPicCodeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short CODE_ID;
  
  public java.lang.String DESCRIPTION;
  
  public java.lang.String PIC_FILE_NAME;
  
  public java.lang.String ITS_ID;
  
  public java.lang.String PIC_TYPE;
  
  public short SLOT_STATUS;
  
  public byte[] BITMAP;

  public ITSPicCodeStruct () {
    DESCRIPTION = "";
    PIC_FILE_NAME = "";
    ITS_ID = "";
    PIC_TYPE = "";
  }

  public ITSPicCodeStruct (final short CODE_ID, 
                           final java.lang.String DESCRIPTION, 
                           final java.lang.String PIC_FILE_NAME, 
                           final java.lang.String ITS_ID, 
                           final java.lang.String PIC_TYPE, 
                           final short SLOT_STATUS, 
                           final byte[] BITMAP) {
    this.CODE_ID = CODE_ID;
    this.DESCRIPTION = DESCRIPTION;
    this.PIC_FILE_NAME = PIC_FILE_NAME;
    this.ITS_ID = ITS_ID;
    this.PIC_TYPE = PIC_TYPE;
    this.SLOT_STATUS = SLOT_STATUS;
    this.BITMAP = BITMAP;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ITSPicCodeStruct {");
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
    _ret.append("short CODE_ID=");
    _ret.append(CODE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String DESCRIPTION=");
    _ret.append(DESCRIPTION != null?'\"' + DESCRIPTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PIC_FILE_NAME=");
    _ret.append(PIC_FILE_NAME != null?'\"' + PIC_FILE_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ITS_ID=");
    _ret.append(ITS_ID != null?'\"' + ITS_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PIC_TYPE=");
    _ret.append(PIC_TYPE != null?'\"' + PIC_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("short SLOT_STATUS=");
    _ret.append(SLOT_STATUS);
    _ret.append(",\n");
    _ret.append("byte[] BITMAP=");
    _ret.append("{");
    if (BITMAP == null) {
      _ret.append(BITMAP);
    } else {
      for (int $counter286 = 0; $counter286 < BITMAP.length; $counter286++) {
        _ret.append(BITMAP[$counter286]);
        if ($counter286 < BITMAP.length - 1) {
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
    if (o instanceof itransport.ITSPicCodeStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.ITSPicCodeStruct obj = (itransport.ITSPicCodeStruct)o;
      boolean res = true;
      do {
        res = this.CODE_ID == obj.CODE_ID;
        if (!res) break;
        res = this.DESCRIPTION == obj.DESCRIPTION ||
         (this.DESCRIPTION != null && obj.DESCRIPTION != null && this.DESCRIPTION.equals(obj.DESCRIPTION));
        if (!res) break;
        res = this.PIC_FILE_NAME == obj.PIC_FILE_NAME ||
         (this.PIC_FILE_NAME != null && obj.PIC_FILE_NAME != null && this.PIC_FILE_NAME.equals(obj.PIC_FILE_NAME));
        if (!res) break;
        res = this.ITS_ID == obj.ITS_ID ||
         (this.ITS_ID != null && obj.ITS_ID != null && this.ITS_ID.equals(obj.ITS_ID));
        if (!res) break;
        res = this.PIC_TYPE == obj.PIC_TYPE ||
         (this.PIC_TYPE != null && obj.PIC_TYPE != null && this.PIC_TYPE.equals(obj.PIC_TYPE));
        if (!res) break;
        res = this.SLOT_STATUS == obj.SLOT_STATUS;
        if (!res) break;
        if (res = (this.BITMAP.length == obj.BITMAP.length)) {
          for (int $counter287 = 0; res && $counter287 < this.BITMAP.length; $counter287++) {
            res = this.BITMAP[$counter287] == obj.BITMAP[$counter287];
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
