package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SchedulePrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SchedulePrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SchedulePrdPlanStruct&gt SchedulePrdPlanStructSeq;
 * </pre>
 */
public final class SchedulePrdPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SchedulePrdPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SchedulePrdPlanStruct[] result;
    final int $length48 = _input.read_long();
    if($length48 != 0) {
    result = new itransport.SchedulePrdPlanStruct[$length48];
    for (int $counter49 = 0; $counter49 < $length48; $counter49++) {
    result[$counter49] = itransport.SchedulePrdPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SchedulePrdPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SchedulePrdPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter50 = 0;  $counter50 < _vis_value.length; $counter50++) {
    if (_vis_value[$counter50] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SchedulePrdPlanStructHelper.write(_output, _vis_value[$counter50]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SchedulePrdPlanStruct[] _vis_value) {
    any.type(itransport.SchedulePrdPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.SchedulePrdPlanStructSeqHolder(_vis_value));
  }

  public static itransport.SchedulePrdPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SchedulePrdPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SchedulePrdPlanStructSeqHolder _vis_holder = new itransport.SchedulePrdPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SchedulePrdPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SchedulePrdPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SchedulePrdPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SchedulePrdPlanStructSeq:1.0";
  }
  public final static itransport.SchedulePrdPlanStruct[] EMPTY_LIST = {};
}
