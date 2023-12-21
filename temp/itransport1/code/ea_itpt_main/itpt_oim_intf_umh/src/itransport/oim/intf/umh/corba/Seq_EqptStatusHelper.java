package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EqptStatus&gt Seq_EqptStatus;
 * </pre>
 */
public final class Seq_EqptStatusHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.EqptStatus[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.EqptStatus[] result;
    final int $length31 = _input.read_long();
    if($length31 != 0) {
    result = new itransport.oim.intf.umh.corba.EqptStatus[$length31];
    for (int $counter32 = 0; $counter32 < $length31; $counter32++) {
    result[$counter32] = itransport.oim.intf.umh.corba.EqptStatusHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.EqptStatus[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter33 = 0;  $counter33 < _vis_value.length; $counter33++) {
    if (_vis_value[$counter33] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.EqptStatusHelper.write(_output, _vis_value[$counter33]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.EqptStatus[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_EqptStatusHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.EqptStatus[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.EqptStatus[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_EqptStatusHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_EqptStatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.EqptStatusHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_EqptStatus", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_EqptStatus:1.0";
  }
  public final static itransport.oim.intf.umh.corba.EqptStatus[] EMPTY_LIST = {};
}
