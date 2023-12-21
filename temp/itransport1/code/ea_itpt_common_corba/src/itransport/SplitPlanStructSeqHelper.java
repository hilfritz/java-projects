package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SplitPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SplitPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SplitPlanStruct&gt SplitPlanStructSeq;
 * </pre>
 */
public final class SplitPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SplitPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SplitPlanStruct[] result;
    final int $length82 = _input.read_long();
    if($length82 != 0) {
    result = new itransport.SplitPlanStruct[$length82];
    for (int $counter83 = 0; $counter83 < $length82; $counter83++) {
    result[$counter83] = itransport.SplitPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SplitPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SplitPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter84 = 0;  $counter84 < _vis_value.length; $counter84++) {
    if (_vis_value[$counter84] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SplitPlanStructHelper.write(_output, _vis_value[$counter84]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SplitPlanStruct[] _vis_value) {
    any.type(itransport.SplitPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.SplitPlanStructSeqHolder(_vis_value));
  }

  public static itransport.SplitPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SplitPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SplitPlanStructSeqHolder _vis_holder = new itransport.SplitPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SplitPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SplitPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SplitPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SplitPlanStructSeq:1.0";
  }
  public final static itransport.SplitPlanStruct[] EMPTY_LIST = {};
}
