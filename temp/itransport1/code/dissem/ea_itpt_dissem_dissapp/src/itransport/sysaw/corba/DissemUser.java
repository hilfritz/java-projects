package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemUser
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemUser:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DissemUser {
  ...
};
 * </pre>
 */
public final class DissemUser implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String name;
  
  public java.lang.String password;
  
  public java.lang.String ipAddress;
  
  public int portNumber;
  
  public boolean isActive;
  
  public java.lang.String[] dataTypes;
  
  public java.lang.String[] staticFiles;
  
  public java.lang.String[] cameraIDs;

  public DissemUser () {
    name = "";
    password = "";
    ipAddress = "";
  }

  public DissemUser (final java.lang.String name, 
                     final java.lang.String password, 
                     final java.lang.String ipAddress, 
                     final int portNumber, 
                     final boolean isActive, 
                     final java.lang.String[] dataTypes, 
                     final java.lang.String[] staticFiles, 
                     final java.lang.String[] cameraIDs) {
    this.name = name;
    this.password = password;
    this.ipAddress = ipAddress;
    this.portNumber = portNumber;
    this.isActive = isActive;
    this.dataTypes = dataTypes;
    this.staticFiles = staticFiles;
    this.cameraIDs = cameraIDs;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.sysaw.corba.DissemUser {");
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
    _ret.append("java.lang.String name=");
    _ret.append(name != null?'\"' + name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String password=");
    _ret.append(password != null?'\"' + password + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ipAddress=");
    _ret.append(ipAddress != null?'\"' + ipAddress + '\"':null);
    _ret.append(",\n");
    _ret.append("int portNumber=");
    _ret.append(portNumber);
    _ret.append(",\n");
    _ret.append("boolean isActive=");
    _ret.append(isActive);
    _ret.append(",\n");
    _ret.append("java.lang.String[] dataTypes=");
    _ret.append("{");
    if (dataTypes == null) {
      _ret.append(dataTypes);
    } else {
      for (int $counter6 = 0; $counter6 < dataTypes.length; $counter6++) {
        _ret.append(dataTypes[$counter6] != null?'\"' + dataTypes[$counter6] + '\"':null);
        if ($counter6 < dataTypes.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("java.lang.String[] staticFiles=");
    _ret.append("{");
    if (staticFiles == null) {
      _ret.append(staticFiles);
    } else {
      for (int $counter7 = 0; $counter7 < staticFiles.length; $counter7++) {
        _ret.append(staticFiles[$counter7] != null?'\"' + staticFiles[$counter7] + '\"':null);
        if ($counter7 < staticFiles.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("java.lang.String[] cameraIDs=");
    _ret.append("{");
    if (cameraIDs == null) {
      _ret.append(cameraIDs);
    } else {
      for (int $counter8 = 0; $counter8 < cameraIDs.length; $counter8++) {
        _ret.append(cameraIDs[$counter8] != null?'\"' + cameraIDs[$counter8] + '\"':null);
        if ($counter8 < cameraIDs.length - 1) {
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
    if (o instanceof itransport.sysaw.corba.DissemUser) {
      _cmpMap.put(_currentThread, o);
      final itransport.sysaw.corba.DissemUser obj = (itransport.sysaw.corba.DissemUser)o;
      boolean res = true;
      do {
        res = this.name == obj.name ||
         (this.name != null && obj.name != null && this.name.equals(obj.name));
        if (!res) break;
        res = this.password == obj.password ||
         (this.password != null && obj.password != null && this.password.equals(obj.password));
        if (!res) break;
        res = this.ipAddress == obj.ipAddress ||
         (this.ipAddress != null && obj.ipAddress != null && this.ipAddress.equals(obj.ipAddress));
        if (!res) break;
        res = this.portNumber == obj.portNumber;
        if (!res) break;
        res = this.isActive == obj.isActive;
        if (!res) break;
          if (res = (this.dataTypes.length == obj.dataTypes.length)) {
            for (int $counter9 = 0; res && $counter9 < this.dataTypes.length; $counter9++) {
              res = this.dataTypes[$counter9] == obj.dataTypes[$counter9] ||
               (this.dataTypes[$counter9] != null && obj.dataTypes[$counter9] != null && this.dataTypes[$counter9].equals(obj.dataTypes[$counter9]));
            }
          }
        if (!res) break;
          if (res = (this.staticFiles.length == obj.staticFiles.length)) {
            for (int $counter10 = 0; res && $counter10 < this.staticFiles.length; $counter10++) {
              res = this.staticFiles[$counter10] == obj.staticFiles[$counter10] ||
               (this.staticFiles[$counter10] != null && obj.staticFiles[$counter10] != null && this.staticFiles[$counter10].equals(obj.staticFiles[$counter10]));
            }
          }
        if (!res) break;
          if (res = (this.cameraIDs.length == obj.cameraIDs.length)) {
            for (int $counter11 = 0; res && $counter11 < this.cameraIDs.length; $counter11++) {
              res = this.cameraIDs[$counter11] == obj.cameraIDs[$counter11] ||
               (this.cameraIDs[$counter11] != null && obj.cameraIDs[$counter11] != null && this.cameraIDs[$counter11].equals(obj.cameraIDs[$counter11]));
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
