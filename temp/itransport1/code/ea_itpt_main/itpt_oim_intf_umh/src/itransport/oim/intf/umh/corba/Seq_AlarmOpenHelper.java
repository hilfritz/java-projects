package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_AlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_AlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.AlarmOpen&gt Seq_AlarmOpen;
 * </pre>
 */
public final class Seq_AlarmOpenHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.GenericAlarmOpen[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.GenericAlarmOpen[] result;
    final int $length34 = _input.read_long();
    if($length34 != 0) {
    result = new itransport.oim.intf.umh.corba.GenericAlarmOpen[$length34];
    for (int $counter35 = 0; $counter35 < $length34; $counter35++) {
    result[$counter35] = itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_AlarmOpenHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.GenericAlarmOpen[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter36 = 0;  $counter36 < _vis_value.length; $counter36++) {
    if (_vis_value[$counter36] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.write(_output, _vis_value[$counter36]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.GenericAlarmOpen[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_AlarmOpenHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_AlarmOpenHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.GenericAlarmOpen[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.GenericAlarmOpen[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_AlarmOpenHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_AlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_AlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.AlarmOpenHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_AlarmOpen", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_AlarmOpen:1.0";
  }
  public final static itransport.oim.intf.umh.corba.GenericAlarmOpen[] EMPTY_LIST = {};
}
