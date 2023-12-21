package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FgVmsBitmap
 * <li> <b>Repository Id</b> IDL:itransport/FgVmsBitmap:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FgVmsBitmap {
  ...
};
 * </pre>
 */
public final class FgVmsBitmap implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipId;
  
  public java.lang.String systemId;
  
  public long dateTime;
  
  public java.lang.String roadName;
  
  public byte[] image;

  public FgVmsBitmap () {
    equipId = "";
    systemId = "";
    roadName = "";
  }

  public FgVmsBitmap (final java.lang.String equipId, 
                      final java.lang.String systemId, 
                      final long dateTime, 
                      final java.lang.String roadName, 
                      final byte[] image) {
    this.equipId = equipId;
    this.systemId = systemId;
    this.dateTime = dateTime;
    this.roadName = roadName;
    this.image = image;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.FgVmsBitmap {");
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
    _ret.append("java.lang.String equipId=");
    _ret.append(equipId != null?'\"' + equipId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String systemId=");
    _ret.append(systemId != null?'\"' + systemId + '\"':null);
    _ret.append(",\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String roadName=");
    _ret.append(roadName != null?'\"' + roadName + '\"':null);
    _ret.append(",\n");
    _ret.append("byte[] image=");
    _ret.append("{");
    if (image == null) {
      _ret.append(image);
    } else {
      for (int $counter9 = 0; $counter9 < image.length; $counter9++) {
        _ret.append(image[$counter9]);
        if ($counter9 < image.length - 1) {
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
    if (o instanceof itransport.FgVmsBitmap) {
      _cmpMap.put(_currentThread, o);
      final itransport.FgVmsBitmap obj = (itransport.FgVmsBitmap)o;
      boolean res = true;
      do {
        res = this.equipId == obj.equipId ||
         (this.equipId != null && obj.equipId != null && this.equipId.equals(obj.equipId));
        if (!res) break;
        res = this.systemId == obj.systemId ||
         (this.systemId != null && obj.systemId != null && this.systemId.equals(obj.systemId));
        if (!res) break;
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.roadName == obj.roadName ||
         (this.roadName != null && obj.roadName != null && this.roadName.equals(obj.roadName));
        if (!res) break;
          if (res = (this.image.length == obj.image.length)) {
            for (int $counter10 = 0; res && $counter10 < this.image.length; $counter10++) {
              res = this.image[$counter10] == obj.image[$counter10];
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
