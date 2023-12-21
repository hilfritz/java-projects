package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSTrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/TSTrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TSTrafficMeasure&gt TSTrafficMeasureSeq;
 * </pre>
 */
public final class TSTrafficMeasureSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TSTrafficMeasure[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TSTrafficMeasure[] result;
    final int $length0 = _input.read_long();
    if($length0 != 0) {
    result = new itransport.TSTrafficMeasure[$length0];
    for (int $counter1 = 0; $counter1 < $length0; $counter1++) {
    result[$counter1] = itransport.TSTrafficMeasureHelper.read(_input);
    }
    }
    else {
    result = itransport.TSTrafficMeasureSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TSTrafficMeasure[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter2 = 0;  $counter2 < _vis_value.length; $counter2++) {
    if (_vis_value[$counter2] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TSTrafficMeasureHelper.write(_output, _vis_value[$counter2]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TSTrafficMeasure[] _vis_value) {
    any.type(itransport.TSTrafficMeasureSeqHelper.type());
    any.insert_Streamable(new itransport.TSTrafficMeasureSeqHolder(_vis_value));
  }

  public static itransport.TSTrafficMeasure[] extract (final org.omg.CORBA.Any any) {
    itransport.TSTrafficMeasure[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TSTrafficMeasureSeqHolder _vis_holder = new itransport.TSTrafficMeasureSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TSTrafficMeasureSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TSTrafficMeasureHelper.type());
          _type = _orb().create_alias_tc(id(), "TSTrafficMeasureSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TSTrafficMeasureSeq:1.0";
  }
  public final static itransport.TSTrafficMeasure[] EMPTY_LIST = {};
}
