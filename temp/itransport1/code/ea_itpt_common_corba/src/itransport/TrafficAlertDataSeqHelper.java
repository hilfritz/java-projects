package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficAlertDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TrafficAlertDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TrafficAlertData&gt TrafficAlertDataSeq;
 * </pre>
 */
public final class TrafficAlertDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TrafficAlertData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TrafficAlertData[] result;
    final int $length78 = _input.read_long();
    if($length78 != 0) {
    result = new itransport.TrafficAlertData[$length78];
    for (int $counter79 = 0; $counter79 < $length78; $counter79++) {
    result[$counter79] = itransport.TrafficAlertDataHelper.read(_input);
    }
    }
    else {
    result = itransport.TrafficAlertDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TrafficAlertData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter80 = 0;  $counter80 < _vis_value.length; $counter80++) {
    if (_vis_value[$counter80] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TrafficAlertDataHelper.write(_output, _vis_value[$counter80]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TrafficAlertData[] _vis_value) {
    any.type(itransport.TrafficAlertDataSeqHelper.type());
    any.insert_Streamable(new itransport.TrafficAlertDataSeqHolder(_vis_value));
  }

  public static itransport.TrafficAlertData[] extract (final org.omg.CORBA.Any any) {
    itransport.TrafficAlertData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TrafficAlertDataSeqHolder _vis_holder = new itransport.TrafficAlertDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TrafficAlertDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TrafficAlertDataHelper.type());
          _type = _orb().create_alias_tc(id(), "TrafficAlertDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TrafficAlertDataSeq:1.0";
  }
  public final static itransport.TrafficAlertData[] EMPTY_LIST = {};
}
