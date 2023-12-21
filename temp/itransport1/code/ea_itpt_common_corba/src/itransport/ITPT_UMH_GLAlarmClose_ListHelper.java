package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_GLAlarmClose_List
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_GLAlarmClose_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ITPT_UMH_GLAlarmClose&gt ITPT_UMH_GLAlarmClose_List;
 * </pre>
 */
public final class ITPT_UMH_GLAlarmClose_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ITPT_UMH_GLAlarmClose[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ITPT_UMH_GLAlarmClose[] result;
    final int $length9 = _input.read_long();
    if($length9 != 0) {
    result = new itransport.ITPT_UMH_GLAlarmClose[$length9];
    for (int $counter10 = 0; $counter10 < $length9; $counter10++) {
    result[$counter10] = itransport.ITPT_UMH_GLAlarmCloseHelper.read(_input);
    }
    }
    else {
    result = itransport.ITPT_UMH_GLAlarmClose_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ITPT_UMH_GLAlarmClose[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter11 = 0;  $counter11 < _vis_value.length; $counter11++) {
    if (_vis_value[$counter11] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ITPT_UMH_GLAlarmCloseHelper.write(_output, _vis_value[$counter11]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ITPT_UMH_GLAlarmClose[] _vis_value) {
    any.type(itransport.ITPT_UMH_GLAlarmClose_ListHelper.type());
    any.insert_Streamable(new itransport.ITPT_UMH_GLAlarmClose_ListHolder(_vis_value));
  }

  public static itransport.ITPT_UMH_GLAlarmClose[] extract (final org.omg.CORBA.Any any) {
    itransport.ITPT_UMH_GLAlarmClose[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ITPT_UMH_GLAlarmClose_ListHolder _vis_holder = new itransport.ITPT_UMH_GLAlarmClose_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ITPT_UMH_GLAlarmClose_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ITPT_UMH_GLAlarmCloseHelper.type());
          _type = _orb().create_alias_tc(id(), "ITPT_UMH_GLAlarmClose_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ITPT_UMH_GLAlarmClose_List:1.0";
  }
  public final static itransport.ITPT_UMH_GLAlarmClose[] EMPTY_LIST = {};
}
