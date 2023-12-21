package itransport.tem.temintf.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/sim_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::temintf::corba::SIM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/temintf/corba/SIM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface SIM_TEM {
  ...
};
 * </pre>
 */
public final class SIM_TEMHelper {
  public static itransport.tem.temintf.corba.SIM_TEM narrow (final org.omg.CORBA.Object obj) {
    return narrow(obj, false);
  }

  public static itransport.tem.temintf.corba.SIM_TEM unchecked_narrow (org.omg.CORBA.Object obj) {
    return narrow(obj, true);
  }

  private static itransport.tem.temintf.corba.SIM_TEM narrow (final org.omg.CORBA.Object obj, final boolean is_a) {
    if (obj == null) {
      return null;
    }
    if (obj instanceof itransport.tem.temintf.corba.SIM_TEM) {
      return (itransport.tem.temintf.corba.SIM_TEM)obj;
    }
    if (is_a || obj._is_a(id())) {
      final org.omg.CORBA.portable.ObjectImpl _obj = (org.omg.CORBA.portable.ObjectImpl)obj;
      itransport.tem.temintf.corba._SIM_TEMStub result = new itransport.tem.temintf.corba._SIM_TEMStub();
      final org.omg.CORBA.portable.Delegate _delegate = _obj._get_delegate();
      result._set_delegate(_delegate);
      return result;
    }
    throw new org.omg.CORBA.BAD_PARAM();
  }

  public static itransport.tem.temintf.corba.SIM_TEM bind (org.omg.CORBA.ORB orb) {
    return bind(orb, null, null, null);
  }

  public static itransport.tem.temintf.corba.SIM_TEM bind (org.omg.CORBA.ORB orb, java.lang.String name) {
    return bind(orb, name, null, null);
  }

  public static itransport.tem.temintf.corba.SIM_TEM bind (org.omg.CORBA.ORB orb,
                                                           java.lang.String name,
                                                           java.lang.String host,
                                                           com.inprise.vbroker.CORBA.BindOptions _options) {
    if (!(orb instanceof com.inprise.vbroker.CORBA.ORB)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    return narrow(((com.inprise.vbroker.CORBA.ORB)orb).bind(id(), name, host, _options), true);
  }

  public static itransport.tem.temintf.corba.SIM_TEM bind (org.omg.CORBA.ORB orb, java.lang.String fullPoaName, byte[] oid) {
    return bind(orb, fullPoaName, oid, null, null);
  }

  public static itransport.tem.temintf.corba.SIM_TEM bind (org.omg.CORBA.ORB orb,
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
    if (!(obj instanceof itransport.tem.temintf.corba.SIM_TEM)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    write(ostream, (itransport.tem.temintf.corba.SIM_TEM)obj);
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

  public static itransport.tem.temintf.corba.SIM_TEM read (final org.omg.CORBA.portable.InputStream _input) {
    return narrow(_input.read_Object(itransport.tem.temintf.corba._SIM_TEMStub.class), true);
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.tem.temintf.corba.SIM_TEM _vis_value) {
    if (_vis_value != null && !(_vis_value instanceof org.omg.CORBA.portable.ObjectImpl)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    _output.write_Object((org.omg.CORBA.Object)_vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.tem.temintf.corba.SIM_TEM _vis_value) {
    any.insert_Object((org.omg.CORBA.Object)_vis_value, itransport.tem.temintf.corba.SIM_TEMHelper.type());
  }

  public static itransport.tem.temintf.corba.SIM_TEM extract (final org.omg.CORBA.Any any) {
    itransport.tem.temintf.corba.SIM_TEM _vis_value;
    final org.omg.CORBA.Object _obj = any.extract_Object();
    _vis_value = itransport.tem.temintf.corba.SIM_TEMHelper.narrow(_obj);
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          _type = _orb().create_interface_tc(id(), "SIM_TEM");
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/tem/temintf/corba/SIM_TEM:1.0";
  }
}
