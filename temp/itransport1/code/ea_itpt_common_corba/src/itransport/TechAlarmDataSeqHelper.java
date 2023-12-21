package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TechAlarmData&gt TechAlarmDataSeq;
 * </pre>
 */
public final class TechAlarmDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TechAlarmData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TechAlarmData[] result;
    final int $length72 = _input.read_long();
    if($length72 != 0) {
    result = new itransport.TechAlarmData[$length72];
    for (int $counter73 = 0; $counter73 < $length72; $counter73++) {
    result[$counter73] = itransport.TechAlarmDataHelper.read(_input);
    }
    }
    else {
    result = itransport.TechAlarmDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TechAlarmData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter74 = 0;  $counter74 < _vis_value.length; $counter74++) {
    if (_vis_value[$counter74] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TechAlarmDataHelper.write(_output, _vis_value[$counter74]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TechAlarmData[] _vis_value) {
    any.type(itransport.TechAlarmDataSeqHelper.type());
    any.insert_Streamable(new itransport.TechAlarmDataSeqHolder(_vis_value));
  }

  public static itransport.TechAlarmData[] extract (final org.omg.CORBA.Any any) {
    itransport.TechAlarmData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TechAlarmDataSeqHolder _vis_holder = new itransport.TechAlarmDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TechAlarmDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TechAlarmDataHelper.type());
          _type = _orb().create_alias_tc(id(), "TechAlarmDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TechAlarmDataSeq:1.0";
  }
  public final static itransport.TechAlarmData[] EMPTY_LIST = {};
}
