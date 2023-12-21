package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSAlarmSeq
 * <li> <b>Repository Id</b> IDL:itransport/TSAlarmSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TS_Alarm&gt TSAlarmSeq;
 * </pre>
 */
public final class TSAlarmSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TS_Alarm[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TS_Alarm[] result;
    final int $length3 = _input.read_long();
    if($length3 != 0) {
    result = new itransport.TS_Alarm[$length3];
    for (int $counter4 = 0; $counter4 < $length3; $counter4++) {
    result[$counter4] = itransport.TS_AlarmHelper.read(_input);
    }
    }
    else {
    result = itransport.TSAlarmSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TS_Alarm[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter5 = 0;  $counter5 < _vis_value.length; $counter5++) {
    if (_vis_value[$counter5] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TS_AlarmHelper.write(_output, _vis_value[$counter5]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TS_Alarm[] _vis_value) {
    any.type(itransport.TSAlarmSeqHelper.type());
    any.insert_Streamable(new itransport.TSAlarmSeqHolder(_vis_value));
  }

  public static itransport.TS_Alarm[] extract (final org.omg.CORBA.Any any) {
    itransport.TS_Alarm[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TSAlarmSeqHolder _vis_holder = new itransport.TSAlarmSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TSAlarmSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TS_AlarmHelper.type());
          _type = _orb().create_alias_tc(id(), "TSAlarmSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TSAlarmSeq:1.0";
  }
  public final static itransport.TS_Alarm[] EMPTY_LIST = {};
}
