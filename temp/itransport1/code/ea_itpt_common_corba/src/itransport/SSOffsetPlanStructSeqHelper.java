package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSOffsetPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SSOffsetPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SSOffsetPlanStruct&gt SSOffsetPlanStructSeq;
 * </pre>
 */
public final class SSOffsetPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SSOffsetPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SSOffsetPlanStruct[] result;
    final int $length90 = _input.read_long();
    if($length90 != 0) {
    result = new itransport.SSOffsetPlanStruct[$length90];
    for (int $counter91 = 0; $counter91 < $length90; $counter91++) {
    result[$counter91] = itransport.SSOffsetPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SSOffsetPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SSOffsetPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter92 = 0;  $counter92 < _vis_value.length; $counter92++) {
    if (_vis_value[$counter92] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SSOffsetPlanStructHelper.write(_output, _vis_value[$counter92]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SSOffsetPlanStruct[] _vis_value) {
    any.type(itransport.SSOffsetPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.SSOffsetPlanStructSeqHolder(_vis_value));
  }

  public static itransport.SSOffsetPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SSOffsetPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SSOffsetPlanStructSeqHolder _vis_holder = new itransport.SSOffsetPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SSOffsetPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SSOffsetPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SSOffsetPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SSOffsetPlanStructSeq:1.0";
  }
  public final static itransport.SSOffsetPlanStruct[] EMPTY_LIST = {};
}
