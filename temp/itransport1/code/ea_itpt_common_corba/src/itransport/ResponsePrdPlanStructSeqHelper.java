package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ResponsePrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ResponsePrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ResponsePrdPlanStruct&gt ResponsePrdPlanStructSeq;
 * </pre>
 */
public final class ResponsePrdPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ResponsePrdPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ResponsePrdPlanStruct[] result;
    final int $length51 = _input.read_long();
    if($length51 != 0) {
    result = new itransport.ResponsePrdPlanStruct[$length51];
    for (int $counter52 = 0; $counter52 < $length51; $counter52++) {
    result[$counter52] = itransport.ResponsePrdPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ResponsePrdPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ResponsePrdPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter53 = 0;  $counter53 < _vis_value.length; $counter53++) {
    if (_vis_value[$counter53] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ResponsePrdPlanStructHelper.write(_output, _vis_value[$counter53]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ResponsePrdPlanStruct[] _vis_value) {
    any.type(itransport.ResponsePrdPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.ResponsePrdPlanStructSeqHolder(_vis_value));
  }

  public static itransport.ResponsePrdPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ResponsePrdPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ResponsePrdPlanStructSeqHolder _vis_holder = new itransport.ResponsePrdPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ResponsePrdPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ResponsePrdPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "ResponsePrdPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ResponsePrdPlanStructSeq:1.0";
  }
  public final static itransport.ResponsePrdPlanStruct[] EMPTY_LIST = {};
}
