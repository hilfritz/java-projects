package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS {
  ...
};
 * </pre>
 */
public final class T_ELS implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int Detector;
  
  public java.lang.String OtherDetector;
  
  public int Direction;
  
  public long StartDT;
  
  public long EndDT;
  
  public float UpstreamRP;
  
  public float DownstreamRP;
  
  public float KBUpstreamRP;
  
  public float KBDownstreamRP;
  
  public java.lang.String Comment;
  
  public int SHDir1;
  
  public int Lane1Dir1;
  
  public int Lane2Dir1;
  
  public int Lane3Dir1;
  
  public int Lane4Dir1;
  
  public int Lane5Dir1;
  
  public int SHDir2;
  
  public int Lane1Dir2;
  
  public int Lane2Dir2;
  
  public int Lane3Dir2;
  
  public int Lane4Dir2;
  
  public int Lane5Dir2;
  
  public int EventType;
  
  public int EventQualif;
  
  public long ExCode;
  
  public long CauseELS;
  
  public int LocType;
  
  public java.lang.String LocEquip;
  
  public java.lang.String LocCode;
  
  public int Simulated;
  
  public java.lang.String CaptureImage;
  
  public java.lang.String PTZ;
  
  public int Zone_ID;
  
  public int IR_ID;
  
  public float St_Pt_X;
  
  public float St_Pt_Y;
  
  public float End_Pt_X;
  
  public float End_Pt_Y;
  
  public itransport.T_ELS_Partner[] Partners;
  
  public itransport.T_ELS_VehInfo[] Vehicles;
  
  public org.omg.CORBA.Any els_type;

  public T_ELS () {
    OtherDetector = "";
    Comment = "";
    LocEquip = "";
    LocCode = "";
    CaptureImage = "";
    PTZ = "";
  }

  public T_ELS (final int ELSID, 
                final int Detector, 
                final java.lang.String OtherDetector, 
                final int Direction, 
                final long StartDT, 
                final long EndDT, 
                final float UpstreamRP, 
                final float DownstreamRP, 
                final float KBUpstreamRP, 
                final float KBDownstreamRP, 
                final java.lang.String Comment, 
                final int SHDir1, 
                final int Lane1Dir1, 
                final int Lane2Dir1, 
                final int Lane3Dir1, 
                final int Lane4Dir1, 
                final int Lane5Dir1, 
                final int SHDir2, 
                final int Lane1Dir2, 
                final int Lane2Dir2, 
                final int Lane3Dir2, 
                final int Lane4Dir2, 
                final int Lane5Dir2, 
                final int EventType, 
                final int EventQualif, 
                final long ExCode, 
                final long CauseELS, 
                final int LocType, 
                final java.lang.String LocEquip, 
                final java.lang.String LocCode, 
                final int Simulated, 
                final java.lang.String CaptureImage, 
                final java.lang.String PTZ, 
                final int Zone_ID, 
                final int IR_ID, 
                final float St_Pt_X, 
                final float St_Pt_Y, 
                final float End_Pt_X, 
                final float End_Pt_Y, 
                final itransport.T_ELS_Partner[] Partners, 
                final itransport.T_ELS_VehInfo[] Vehicles, 
                final org.omg.CORBA.Any els_type) {
    this.ELSID = ELSID;
    this.Detector = Detector;
    this.OtherDetector = OtherDetector;
    this.Direction = Direction;
    this.StartDT = StartDT;
    this.EndDT = EndDT;
    this.UpstreamRP = UpstreamRP;
    this.DownstreamRP = DownstreamRP;
    this.KBUpstreamRP = KBUpstreamRP;
    this.KBDownstreamRP = KBDownstreamRP;
    this.Comment = Comment;
    this.SHDir1 = SHDir1;
    this.Lane1Dir1 = Lane1Dir1;
    this.Lane2Dir1 = Lane2Dir1;
    this.Lane3Dir1 = Lane3Dir1;
    this.Lane4Dir1 = Lane4Dir1;
    this.Lane5Dir1 = Lane5Dir1;
    this.SHDir2 = SHDir2;
    this.Lane1Dir2 = Lane1Dir2;
    this.Lane2Dir2 = Lane2Dir2;
    this.Lane3Dir2 = Lane3Dir2;
    this.Lane4Dir2 = Lane4Dir2;
    this.Lane5Dir2 = Lane5Dir2;
    this.EventType = EventType;
    this.EventQualif = EventQualif;
    this.ExCode = ExCode;
    this.CauseELS = CauseELS;
    this.LocType = LocType;
    this.LocEquip = LocEquip;
    this.LocCode = LocCode;
    this.Simulated = Simulated;
    this.CaptureImage = CaptureImage;
    this.PTZ = PTZ;
    this.Zone_ID = Zone_ID;
    this.IR_ID = IR_ID;
    this.St_Pt_X = St_Pt_X;
    this.St_Pt_Y = St_Pt_Y;
    this.End_Pt_X = End_Pt_X;
    this.End_Pt_Y = End_Pt_Y;
    this.Partners = Partners;
    this.Vehicles = Vehicles;
    this.els_type = els_type;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS {");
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
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int Detector=");
    _ret.append(Detector);
    _ret.append(",\n");
    _ret.append("java.lang.String OtherDetector=");
    _ret.append(OtherDetector != null?'\"' + OtherDetector + '\"':null);
    _ret.append(",\n");
    _ret.append("int Direction=");
    _ret.append(Direction);
    _ret.append(",\n");
    _ret.append("long StartDT=");
    _ret.append(StartDT);
    _ret.append(",\n");
    _ret.append("long EndDT=");
    _ret.append(EndDT);
    _ret.append(",\n");
    _ret.append("float UpstreamRP=");
    _ret.append(UpstreamRP);
    _ret.append(",\n");
    _ret.append("float DownstreamRP=");
    _ret.append(DownstreamRP);
    _ret.append(",\n");
    _ret.append("float KBUpstreamRP=");
    _ret.append(KBUpstreamRP);
    _ret.append(",\n");
    _ret.append("float KBDownstreamRP=");
    _ret.append(KBDownstreamRP);
    _ret.append(",\n");
    _ret.append("java.lang.String Comment=");
    _ret.append(Comment != null?'\"' + Comment + '\"':null);
    _ret.append(",\n");
    _ret.append("int SHDir1=");
    _ret.append(SHDir1);
    _ret.append(",\n");
    _ret.append("int Lane1Dir1=");
    _ret.append(Lane1Dir1);
    _ret.append(",\n");
    _ret.append("int Lane2Dir1=");
    _ret.append(Lane2Dir1);
    _ret.append(",\n");
    _ret.append("int Lane3Dir1=");
    _ret.append(Lane3Dir1);
    _ret.append(",\n");
    _ret.append("int Lane4Dir1=");
    _ret.append(Lane4Dir1);
    _ret.append(",\n");
    _ret.append("int Lane5Dir1=");
    _ret.append(Lane5Dir1);
    _ret.append(",\n");
    _ret.append("int SHDir2=");
    _ret.append(SHDir2);
    _ret.append(",\n");
    _ret.append("int Lane1Dir2=");
    _ret.append(Lane1Dir2);
    _ret.append(",\n");
    _ret.append("int Lane2Dir2=");
    _ret.append(Lane2Dir2);
    _ret.append(",\n");
    _ret.append("int Lane3Dir2=");
    _ret.append(Lane3Dir2);
    _ret.append(",\n");
    _ret.append("int Lane4Dir2=");
    _ret.append(Lane4Dir2);
    _ret.append(",\n");
    _ret.append("int Lane5Dir2=");
    _ret.append(Lane5Dir2);
    _ret.append(",\n");
    _ret.append("int EventType=");
    _ret.append(EventType);
    _ret.append(",\n");
    _ret.append("int EventQualif=");
    _ret.append(EventQualif);
    _ret.append(",\n");
    _ret.append("long ExCode=");
    _ret.append(ExCode);
    _ret.append(",\n");
    _ret.append("long CauseELS=");
    _ret.append(CauseELS);
    _ret.append(",\n");
    _ret.append("int LocType=");
    _ret.append(LocType);
    _ret.append(",\n");
    _ret.append("java.lang.String LocEquip=");
    _ret.append(LocEquip != null?'\"' + LocEquip + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LocCode=");
    _ret.append(LocCode != null?'\"' + LocCode + '\"':null);
    _ret.append(",\n");
    _ret.append("int Simulated=");
    _ret.append(Simulated);
    _ret.append(",\n");
    _ret.append("java.lang.String CaptureImage=");
    _ret.append(CaptureImage != null?'\"' + CaptureImage + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PTZ=");
    _ret.append(PTZ != null?'\"' + PTZ + '\"':null);
    _ret.append(",\n");
    _ret.append("int Zone_ID=");
    _ret.append(Zone_ID);
    _ret.append(",\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("float St_Pt_X=");
    _ret.append(St_Pt_X);
    _ret.append(",\n");
    _ret.append("float St_Pt_Y=");
    _ret.append(St_Pt_Y);
    _ret.append(",\n");
    _ret.append("float End_Pt_X=");
    _ret.append(End_Pt_X);
    _ret.append(",\n");
    _ret.append("float End_Pt_Y=");
    _ret.append(End_Pt_Y);
    _ret.append(",\n");
    _ret.append("itransport.T_ELS_Partner[] Partners=");
    _ret.append("{");
    if (Partners == null) {
      _ret.append(Partners);
    } else {
      for (int $counter23 = 0; $counter23 < Partners.length; $counter23++) {
        _ret.append(Partners[$counter23]);
        if ($counter23 < Partners.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("itransport.T_ELS_VehInfo[] Vehicles=");
    _ret.append("{");
    if (Vehicles == null) {
      _ret.append(Vehicles);
    } else {
      for (int $counter24 = 0; $counter24 < Vehicles.length; $counter24++) {
        _ret.append(Vehicles[$counter24]);
        if ($counter24 < Vehicles.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any els_type=");
    _ret.append(els_type);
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
    if (o instanceof itransport.T_ELS) {
      _cmpMap.put(_currentThread, o);
      final itransport.T_ELS obj = (itransport.T_ELS)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.Detector == obj.Detector;
        if (!res) break;
        res = this.OtherDetector == obj.OtherDetector ||
         (this.OtherDetector != null && obj.OtherDetector != null && this.OtherDetector.equals(obj.OtherDetector));
        if (!res) break;
        res = this.Direction == obj.Direction;
        if (!res) break;
        res = this.StartDT == obj.StartDT;
        if (!res) break;
        res = this.EndDT == obj.EndDT;
        if (!res) break;
        res = this.UpstreamRP == obj.UpstreamRP;
        if (!res) break;
        res = this.DownstreamRP == obj.DownstreamRP;
        if (!res) break;
        res = this.KBUpstreamRP == obj.KBUpstreamRP;
        if (!res) break;
        res = this.KBDownstreamRP == obj.KBDownstreamRP;
        if (!res) break;
        res = this.Comment == obj.Comment ||
         (this.Comment != null && obj.Comment != null && this.Comment.equals(obj.Comment));
        if (!res) break;
        res = this.SHDir1 == obj.SHDir1;
        if (!res) break;
        res = this.Lane1Dir1 == obj.Lane1Dir1;
        if (!res) break;
        res = this.Lane2Dir1 == obj.Lane2Dir1;
        if (!res) break;
        res = this.Lane3Dir1 == obj.Lane3Dir1;
        if (!res) break;
        res = this.Lane4Dir1 == obj.Lane4Dir1;
        if (!res) break;
        res = this.Lane5Dir1 == obj.Lane5Dir1;
        if (!res) break;
        res = this.SHDir2 == obj.SHDir2;
        if (!res) break;
        res = this.Lane1Dir2 == obj.Lane1Dir2;
        if (!res) break;
        res = this.Lane2Dir2 == obj.Lane2Dir2;
        if (!res) break;
        res = this.Lane3Dir2 == obj.Lane3Dir2;
        if (!res) break;
        res = this.Lane4Dir2 == obj.Lane4Dir2;
        if (!res) break;
        res = this.Lane5Dir2 == obj.Lane5Dir2;
        if (!res) break;
        res = this.EventType == obj.EventType;
        if (!res) break;
        res = this.EventQualif == obj.EventQualif;
        if (!res) break;
        res = this.ExCode == obj.ExCode;
        if (!res) break;
        res = this.CauseELS == obj.CauseELS;
        if (!res) break;
        res = this.LocType == obj.LocType;
        if (!res) break;
        res = this.LocEquip == obj.LocEquip ||
         (this.LocEquip != null && obj.LocEquip != null && this.LocEquip.equals(obj.LocEquip));
        if (!res) break;
        res = this.LocCode == obj.LocCode ||
         (this.LocCode != null && obj.LocCode != null && this.LocCode.equals(obj.LocCode));
        if (!res) break;
        res = this.Simulated == obj.Simulated;
        if (!res) break;
        res = this.CaptureImage == obj.CaptureImage ||
         (this.CaptureImage != null && obj.CaptureImage != null && this.CaptureImage.equals(obj.CaptureImage));
        if (!res) break;
        res = this.PTZ == obj.PTZ ||
         (this.PTZ != null && obj.PTZ != null && this.PTZ.equals(obj.PTZ));
        if (!res) break;
        res = this.Zone_ID == obj.Zone_ID;
        if (!res) break;
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.St_Pt_X == obj.St_Pt_X;
        if (!res) break;
        res = this.St_Pt_Y == obj.St_Pt_Y;
        if (!res) break;
        res = this.End_Pt_X == obj.End_Pt_X;
        if (!res) break;
        res = this.End_Pt_Y == obj.End_Pt_Y;
        if (!res) break;
          if (res = (this.Partners.length == obj.Partners.length)) {
            for (int $counter25 = 0; res && $counter25 < this.Partners.length; $counter25++) {
              res = this.Partners[$counter25] == obj.Partners[$counter25] ||
               (this.Partners[$counter25] != null && obj.Partners[$counter25] != null && this.Partners[$counter25].equals(obj.Partners[$counter25]));
            }
          }
        if (!res) break;
          if (res = (this.Vehicles.length == obj.Vehicles.length)) {
            for (int $counter26 = 0; res && $counter26 < this.Vehicles.length; $counter26++) {
              res = this.Vehicles[$counter26] == obj.Vehicles[$counter26] ||
               (this.Vehicles[$counter26] != null && obj.Vehicles[$counter26] != null && this.Vehicles[$counter26].equals(obj.Vehicles[$counter26]));
            }
          }
        if (!res) break;
        res = this.els_type == obj.els_type ||
         (this.els_type != null && obj.els_type != null && this.els_type.equals(obj.els_type));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
