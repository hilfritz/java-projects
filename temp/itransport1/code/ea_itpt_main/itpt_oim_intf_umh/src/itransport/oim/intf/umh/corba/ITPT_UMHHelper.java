package itransport.oim.intf.umh.corba;


/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::ITPT_UMH
 * <li> <b>Repository Id</b> IDL:UMH/ITPT_UMH:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface ITPT_UMH {
  ...
};
 * </pre>
 */
public final class ITPT_UMHHelper {
  public static itransport.oim.intf.umh.corba.ITPT_UMH narrow (final org.omg.CORBA.Object obj) {
    return narrow(obj, false);
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH unchecked_narrow (org.omg.CORBA.Object obj) {
    return narrow(obj, true);
  }

  private static itransport.oim.intf.umh.corba.ITPT_UMH narrow (final org.omg.CORBA.Object obj, final boolean is_a) {
    if (obj == null) {
      return null;
    }
    if (obj instanceof itransport.oim.intf.umh.corba.ITPT_UMH) {
      return (itransport.oim.intf.umh.corba.ITPT_UMH)obj;
    }
    if (is_a || obj._is_a(id())) {
      final org.omg.CORBA.portable.ObjectImpl _obj = (org.omg.CORBA.portable.ObjectImpl)obj;
      itransport.oim.intf.umh.corba._ITPT_UMHStub result = new itransport.oim.intf.umh.corba._ITPT_UMHStub();
      final org.omg.CORBA.portable.Delegate _delegate = _obj._get_delegate();
      result._set_delegate(_delegate);
      return result;
    }
    throw new org.omg.CORBA.BAD_PARAM();
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH bind (org.omg.CORBA.ORB orb) {
    return bind(orb, null, null, null);
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH bind (org.omg.CORBA.ORB orb, java.lang.String name) {
    return bind(orb, name, null, null);
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH bind (org.omg.CORBA.ORB orb,
                                   java.lang.String name,
                                   java.lang.String host,
                                   com.inprise.vbroker.CORBA.BindOptions _options) {
    if (!(orb instanceof com.inprise.vbroker.CORBA.ORB)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    return narrow(((com.inprise.vbroker.CORBA.ORB)orb).bind(id(), name, host, _options), true);
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH bind (org.omg.CORBA.ORB orb, java.lang.String fullPoaName, byte[] oid) {
    return bind(orb, fullPoaName, oid, null, null);
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH bind (org.omg.CORBA.ORB orb,
                                   java.lang.String fullPoaName, byte[] oid,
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
    if (!(obj instanceof itransport.oim.intf.umh.corba.ITPT_UMH)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    write(ostream, (itransport.oim.intf.umh.corba.ITPT_UMH)obj);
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

  public static itransport.oim.intf.umh.corba.ITPT_UMH read (final org.omg.CORBA.portable.InputStream _input) {
    return narrow(_input.read_Object(itransport.oim.intf.umh.corba._ITPT_UMHStub.class), true);
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.ITPT_UMH _vis_value) {
    if (_vis_value != null && !(_vis_value instanceof org.omg.CORBA.portable.ObjectImpl)) {
      throw new org.omg.CORBA.BAD_PARAM();
    }
    _output.write_Object(_vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.ITPT_UMH _vis_value) {
    any.insert_Object(_vis_value, itransport.oim.intf.umh.corba.ITPT_UMHHelper.type());
  }

  public static itransport.oim.intf.umh.corba.ITPT_UMH extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.ITPT_UMH _vis_value;
    final org.omg.CORBA.Object _obj = any.extract_Object();
    _vis_value = itransport.oim.intf.umh.corba.ITPT_UMHHelper.narrow(_obj);
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          _type = _orb().create_interface_tc(id(), "ITPT_UMH");
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/ITPT_UMH:1.0";
  }
}
