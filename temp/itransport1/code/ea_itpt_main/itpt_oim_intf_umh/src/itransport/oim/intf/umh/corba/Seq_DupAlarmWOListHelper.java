package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/Seq_DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.DupAlarmWOList&gt Seq_DupAlarmWOList;
 * </pre>
 */
public final class Seq_DupAlarmWOListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.DupAlarmWOList[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.DupAlarmWOList[] result;
    final int $length40 = _input.read_long();
    if($length40 != 0) {
    result = new itransport.oim.intf.umh.corba.DupAlarmWOList[$length40];
    for (int $counter41 = 0; $counter41 < $length40; $counter41++) {
    result[$counter41] = itransport.oim.intf.umh.corba.DupAlarmWOListHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.DupAlarmWOList[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter42 = 0;  $counter42 < _vis_value.length; $counter42++) {
    if (_vis_value[$counter42] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.DupAlarmWOListHelper.write(_output, _vis_value[$counter42]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.DupAlarmWOList[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.DupAlarmWOList[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.DupAlarmWOList[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_DupAlarmWOListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.DupAlarmWOListHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_DupAlarmWOList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_DupAlarmWOList:1.0";
  }
  public final static itransport.oim.intf.umh.corba.DupAlarmWOList[] EMPTY_LIST = {};
}
