package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/je1_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JE1TrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/JE1TrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.JE1TrafficMeasure&gt JE1TrafficMeasureSeq;
 * </pre>
 */
public final class JE1TrafficMeasureSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.JE1TrafficMeasure[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.JE1TrafficMeasure[] result;
    final int $length0 = _input.read_long();
    if($length0 != 0) {
    result = new itransport.JE1TrafficMeasure[$length0];
    for (int $counter1 = 0; $counter1 < $length0; $counter1++) {
    result[$counter1] = itransport.JE1TrafficMeasureHelper.read(_input);
    }
    }
    else {
    result = itransport.JE1TrafficMeasureSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.JE1TrafficMeasure[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter2 = 0;  $counter2 < _vis_value.length; $counter2++) {
    if (_vis_value[$counter2] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.JE1TrafficMeasureHelper.write(_output, _vis_value[$counter2]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.JE1TrafficMeasure[] _vis_value) {
    any.type(itransport.JE1TrafficMeasureSeqHelper.type());
    any.insert_Streamable(new itransport.JE1TrafficMeasureSeqHolder(_vis_value));
  }

  public static itransport.JE1TrafficMeasure[] extract (final org.omg.CORBA.Any any) {
    itransport.JE1TrafficMeasure[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.JE1TrafficMeasureSeqHolder _vis_holder = new itransport.JE1TrafficMeasureSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.JE1TrafficMeasureSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.JE1TrafficMeasureHelper.type());
          _type = _orb().create_alias_tc(id(), "JE1TrafficMeasureSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/JE1TrafficMeasureSeq:1.0";
  }
  public final static itransport.JE1TrafficMeasure[] EMPTY_LIST = {};
}
