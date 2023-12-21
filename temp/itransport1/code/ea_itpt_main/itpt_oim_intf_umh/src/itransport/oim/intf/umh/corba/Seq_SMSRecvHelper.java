package itransport.oim.intf.umh.corba;


/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSRecv&gt Seq_SMSRecv;
 * </pre>
 */
public final class Seq_SMSRecvHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.SMSRecv[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.SMSRecv[] result;
    final int $length25 = _input.read_long();
    if($length25 != 0) {
    result = new itransport.oim.intf.umh.corba.SMSRecv[$length25];
    for (int $counter26 = 0; $counter26 < $length25; $counter26++) {
    result[$counter26] = itransport.oim.intf.umh.corba.SMSRecvHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.SMSRecv[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter27 = 0;  $counter27 < _vis_value.length; $counter27++) {
    if (_vis_value[$counter27] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.SMSRecvHelper.write(_output, _vis_value[$counter27]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.SMSRecv[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_SMSRecvHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.SMSRecv[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.SMSRecv[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_SMSRecvHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_SMSRecvHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.SMSRecvHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_SMSRecv", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_SMSRecv:1.0";
  }
  public final static itransport.oim.intf.umh.corba.SMSRecv[] EMPTY_LIST = {};
}
