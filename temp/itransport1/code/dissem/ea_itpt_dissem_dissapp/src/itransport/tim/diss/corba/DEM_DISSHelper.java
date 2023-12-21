package itransport.tim.diss.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/hzlim/Desktop/Project_Code/itransport1_code/ea_itpt_main/itpt_common_corba/idl/dem_dissIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::diss::corba::DEM_DISS
 * <li> <b>Repository Id</b> IDL:itransport/tim/diss/corba/DEM_DISS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_DISS {
  ...
};
 * </pre>
 */
public final class DEM_DISSHelper {
  public static itransport.tim.diss.corba.DEM_DISS narrow (final org.omg.CORBA.Object obj) {
    return narrow(obj, false);
  }

  public static itransport.tim.diss.corba.DEM_DISS unchecked_narrow (org.omg.CORBA.Object obj) {
    return narrow(obj, true);
  }

  private static itransport.tim.diss.corba.DEM_DISS narrow (final org.omg.CORBA.Object obj, final boolean is_a) {
    if (obj == null) {
      return null;
    }
    if (obj instanceof itransport.tim.diss.corba.DEM_DISS) {
      return (itransport.tim.diss.corba.DEM_DISS)obj;
    }
    if (is_a || obj._is_a(id())) {
      final org.omg.CORBA.portable.ObjectImpl _obj = (org.omg.CORBA.portable.ObjectImpl)obj;
      itransport.tim.diss.corba._DEM_DISSStub result = new itransport.tim.diss.corba._DEM_DISSStub();
      final org.omg.CORBA.portable.Delegate _delegate = _obj._get_delegate();
      result._set_delegate(_delegate);
      return result;
    }
    throw new org.omg.CORBA.BAD_PARAM();
  }

  public static itransport.tim.diss.corba.DEM_DISS bind (org.omg.CORBA.ORB orb) {
    return bind(orb, null, null, null);
  }

  public static itransport.tim.diss.corba.DEM_DISS bind (org.omg.CORBA.ORB orb, java.lang.String name) {
    return bind(orb, name, null, null);
  }

  public static itransport.tim.diss.corba.DEM_DISS bind (org.omg.CORBA.ORB orb,
                                                         java.lang.String name,
                                                         java.lang.String host,
                                                         com.inprise.vbroker.CORBA.BindOptions _options) {
    if (!(orb instanceof com.inprise.vbroker.CORBA.ORB)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    return narrow(((com.inprise.vbroker.CORBA.ORB)orb).bind(id(), name, host, _options), true);
  }

  public static itransport.tim.diss.corba.DEM_DISS bind (org.omg.CORBA.ORB orb, java.lang.String fullPoaName, byte[] oid) {
    return bind(orb, fullPoaName, oid, null, null);
  }

  public static itransport.tim.diss.corba.DEM_DISS bind (org.omg.CORBA.ORB orb,
                                                         java.lang.String fullPoaName,
                                                         byte[] oid,
                                                         java.lang.String host,
                                                         com.inprise.vbroker.CORBA.BindOptions _options) {
    if (!(orb instanceof com.inprise.vbroker.CORBA.ORB)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    return narrow(((com.inprise.vbroker.CORBA.ORB)orb).bind(fullPoaName, oid, host, _options), true);
  }

  public java.lang.Object read_Object (final org.omg.CORBA.portable.InputStream istream) {
    return read(istream);
  }

  public void write_Object (final org.omg.CORBA.portable.OutputStream ostream, final java.lang.Object obj) {
    if (!(obj instanceof itransport.tim.diss.corba.DEM_DISS)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    write(ostream, (itransport.tim.diss.corba.DEM_DISS)obj);
  }

  public java.lang.String get_id () {
    return id();
  }

  public org.omg.CORBA.TypeCode get_type () {
    return type();
  }

  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.tim.diss.corba.DEM_DISS read (final org.omg.CORBA.portable.InputStream _input) {
    return narrow(_input.read_Object(itransport.tim.diss.corba._DEM_DISSStub.class), true);
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.tim.diss.corba.DEM_DISS _vis_value) {
    if (_vis_value != null && !(_vis_value instanceof org.omg.CORBA.portable.ObjectImpl)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    _output.write_Object((org.omg.CORBA.Object)_vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.tim.diss.corba.DEM_DISS _vis_value) {
    any.insert_Object((org.omg.CORBA.Object)_vis_value, itransport.tim.diss.corba.DEM_DISSHelper.type());
  }

  public static itransport.tim.diss.corba.DEM_DISS extract (final org.omg.CORBA.Any any) {
    itransport.tim.diss.corba.DEM_DISS _vis_value;
    final org.omg.CORBA.Object _obj = any.extract_Object();
    _vis_value = itransport.tim.diss.corba.DEM_DISSHelper.narrow(_obj);
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          _type = _orb().create_interface_tc(id(), "DEM_DISS");
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/tim/diss/corba/DEM_DISS:1.0";
  }
}
