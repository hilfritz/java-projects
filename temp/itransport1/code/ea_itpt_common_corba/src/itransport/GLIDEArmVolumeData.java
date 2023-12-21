package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDEArmVolumeData
 * <li> <b>Repository Id</b> IDL:itransport/GLIDEArmVolumeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDEArmVolumeData {
  ...
};
 * </pre>
 */
public final class GLIDEArmVolumeData implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.GLIDESiteArmData siteArm;
  
  public int volume;
  
  public long timeStamp;

  public GLIDEArmVolumeData () {
  }

  public GLIDEArmVolumeData (final itransport.GLIDESiteArmData siteArm, 
                             final int volume, 
                             final long timeStamp) {
    this.siteArm = siteArm;
    this.volume = volume;
    this.timeStamp = timeStamp;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GLIDEArmVolumeData {");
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
    _ret.append("itransport.GLIDESiteArmData siteArm=");
    _ret.append(siteArm);
    _ret.append(",\n");
    _ret.append("int volume=");
    _ret.append(volume);
    _ret.append(",\n");
    _ret.append("long timeStamp=");
    _ret.append(timeStamp);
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
    if (o instanceof itransport.GLIDEArmVolumeData) {
      _cmpMap.put(_currentThread, o);
      final itransport.GLIDEArmVolumeData obj = (itransport.GLIDEArmVolumeData)o;
      boolean res = true;
      do {
        res = this.siteArm == obj.siteArm ||
         (this.siteArm != null && obj.siteArm != null && this.siteArm.equals(obj.siteArm));
        if (!res) break;
        res = this.volume == obj.volume;
        if (!res) break;
        res = this.timeStamp == obj.timeStamp;
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
