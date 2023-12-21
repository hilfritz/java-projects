package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Tech_Alarm&gt Tech_Alarm_Seq;
 * </pre>
 */
public final class Tech_Alarm_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Tech_Alarm[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Tech_Alarm[] result;
    final int $length81 = _input.read_long();
    if($length81 != 0) {
    result = new itransport.Tech_Alarm[$length81];
    for (int $counter82 = 0; $counter82 < $length81; $counter82++) {
    result[$counter82] = itransport.Tech_AlarmHelper.read(_input);
    }
    }
    else {
    result = itransport.Tech_Alarm_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Tech_Alarm[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter83 = 0;  $counter83 < _vis_value.length; $counter83++) {
    if (_vis_value[$counter83] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Tech_AlarmHelper.write(_output, _vis_value[$counter83]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Tech_Alarm[] _vis_value) {
    any.type(itransport.Tech_Alarm_SeqHelper.type());
    any.insert_Streamable(new itransport.Tech_Alarm_SeqHolder(_vis_value));
  }

  public static itransport.Tech_Alarm[] extract (final org.omg.CORBA.Any any) {
    itransport.Tech_Alarm[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Tech_Alarm_SeqHolder _vis_holder = new itransport.Tech_Alarm_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Tech_Alarm_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Tech_AlarmHelper.type());
          _type = _orb().create_alias_tc(id(), "Tech_Alarm_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Tech_Alarm_Seq:1.0";
  }
  public final static itransport.Tech_Alarm[] EMPTY_LIST = {};
}
