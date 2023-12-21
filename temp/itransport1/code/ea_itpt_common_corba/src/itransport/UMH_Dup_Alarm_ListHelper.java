package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Dup_Alarm_List
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Dup_Alarm_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_Dup_Alarm&gt UMH_Dup_Alarm_List;
 * </pre>
 */
public final class UMH_Dup_Alarm_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_Dup_Alarm[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_Dup_Alarm[] result;
    final int $length21 = _input.read_long();
    if($length21 != 0) {
    result = new itransport.UMH_Dup_Alarm[$length21];
    for (int $counter22 = 0; $counter22 < $length21; $counter22++) {
    result[$counter22] = itransport.UMH_Dup_AlarmHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_Dup_Alarm_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_Dup_Alarm[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter23 = 0;  $counter23 < _vis_value.length; $counter23++) {
    if (_vis_value[$counter23] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_Dup_AlarmHelper.write(_output, _vis_value[$counter23]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_Dup_Alarm[] _vis_value) {
    any.type(itransport.UMH_Dup_Alarm_ListHelper.type());
    any.insert_Streamable(new itransport.UMH_Dup_Alarm_ListHolder(_vis_value));
  }

  public static itransport.UMH_Dup_Alarm[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_Dup_Alarm[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_Dup_Alarm_ListHolder _vis_holder = new itransport.UMH_Dup_Alarm_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_Dup_Alarm_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_Dup_AlarmHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_Dup_Alarm_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_Dup_Alarm_List:1.0";
  }
  public final static itransport.UMH_Dup_Alarm[] EMPTY_LIST = {};
}
