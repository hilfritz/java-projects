package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficMeasureDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TrafficMeasureDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TrafficMeasureData&gt TrafficMeasureDataSeq;
 * </pre>
 */
public final class TrafficMeasureDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TrafficMeasureData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TrafficMeasureData[] result;
    final int $length75 = _input.read_long();
    if($length75 != 0) {
    result = new itransport.TrafficMeasureData[$length75];
    for (int $counter76 = 0; $counter76 < $length75; $counter76++) {
    result[$counter76] = itransport.TrafficMeasureDataHelper.read(_input);
    }
    }
    else {
    result = itransport.TrafficMeasureDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TrafficMeasureData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter77 = 0;  $counter77 < _vis_value.length; $counter77++) {
    if (_vis_value[$counter77] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TrafficMeasureDataHelper.write(_output, _vis_value[$counter77]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TrafficMeasureData[] _vis_value) {
    any.type(itransport.TrafficMeasureDataSeqHelper.type());
    any.insert_Streamable(new itransport.TrafficMeasureDataSeqHolder(_vis_value));
  }

  public static itransport.TrafficMeasureData[] extract (final org.omg.CORBA.Any any) {
    itransport.TrafficMeasureData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TrafficMeasureDataSeqHolder _vis_holder = new itransport.TrafficMeasureDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TrafficMeasureDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TrafficMeasureDataHelper.type());
          _type = _orb().create_alias_tc(id(), "TrafficMeasureDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TrafficMeasureDataSeq:1.0";
  }
  public final static itransport.TrafficMeasureData[] EMPTY_LIST = {};
}
