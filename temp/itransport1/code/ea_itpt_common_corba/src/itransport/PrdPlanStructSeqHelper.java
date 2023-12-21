package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PrdPlanStruct&gt PrdPlanStructSeq;
 * </pre>
 */
public final class PrdPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PrdPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PrdPlanStruct[] result;
    final int $length45 = _input.read_long();
    if($length45 != 0) {
    result = new itransport.PrdPlanStruct[$length45];
    for (int $counter46 = 0; $counter46 < $length45; $counter46++) {
    result[$counter46] = itransport.PrdPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.PrdPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PrdPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter47 = 0;  $counter47 < _vis_value.length; $counter47++) {
    if (_vis_value[$counter47] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PrdPlanStructHelper.write(_output, _vis_value[$counter47]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PrdPlanStruct[] _vis_value) {
    any.type(itransport.PrdPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.PrdPlanStructSeqHolder(_vis_value));
  }

  public static itransport.PrdPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.PrdPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PrdPlanStructSeqHolder _vis_holder = new itransport.PrdPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PrdPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PrdPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "PrdPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PrdPlanStructSeq:1.0";
  }
  public final static itransport.PrdPlanStruct[] EMPTY_LIST = {};
}
