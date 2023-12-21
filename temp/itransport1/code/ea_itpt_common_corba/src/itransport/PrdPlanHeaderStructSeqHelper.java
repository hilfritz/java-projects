package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanHeaderStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanHeaderStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PrdPlanHeaderStruct&gt PrdPlanHeaderStructSeq;
 * </pre>
 */
public final class PrdPlanHeaderStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PrdPlanHeaderStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PrdPlanHeaderStruct[] result;
    final int $length37 = _input.read_long();
    if($length37 != 0) {
    result = new itransport.PrdPlanHeaderStruct[$length37];
    for (int $counter38 = 0; $counter38 < $length37; $counter38++) {
    result[$counter38] = itransport.PrdPlanHeaderStructHelper.read(_input);
    }
    }
    else {
    result = itransport.PrdPlanHeaderStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PrdPlanHeaderStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter39 = 0;  $counter39 < _vis_value.length; $counter39++) {
    if (_vis_value[$counter39] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PrdPlanHeaderStructHelper.write(_output, _vis_value[$counter39]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PrdPlanHeaderStruct[] _vis_value) {
    any.type(itransport.PrdPlanHeaderStructSeqHelper.type());
    any.insert_Streamable(new itransport.PrdPlanHeaderStructSeqHolder(_vis_value));
  }

  public static itransport.PrdPlanHeaderStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.PrdPlanHeaderStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PrdPlanHeaderStructSeqHolder _vis_holder = new itransport.PrdPlanHeaderStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PrdPlanHeaderStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PrdPlanHeaderStructHelper.type());
          _type = _orb().create_alias_tc(id(), "PrdPlanHeaderStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PrdPlanHeaderStructSeq:1.0";
  }
  public final static itransport.PrdPlanHeaderStruct[] EMPTY_LIST = {};
}
