package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PredefPlanDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PredefPlanDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PredefPlanData&gt PredefPlanDataSeq;
 * </pre>
 */
public final class PredefPlanDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PredefPlanData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PredefPlanData[] result;
    final int $length31 = _input.read_long();
    if($length31 != 0) {
    result = new itransport.PredefPlanData[$length31];
    for (int $counter32 = 0; $counter32 < $length31; $counter32++) {
    result[$counter32] = itransport.PredefPlanDataHelper.read(_input);
    }
    }
    else {
    result = itransport.PredefPlanDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PredefPlanData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter33 = 0;  $counter33 < _vis_value.length; $counter33++) {
    if (_vis_value[$counter33] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PredefPlanDataHelper.write(_output, _vis_value[$counter33]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PredefPlanData[] _vis_value) {
    any.type(itransport.PredefPlanDataSeqHelper.type());
    any.insert_Streamable(new itransport.PredefPlanDataSeqHolder(_vis_value));
  }

  public static itransport.PredefPlanData[] extract (final org.omg.CORBA.Any any) {
    itransport.PredefPlanData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PredefPlanDataSeqHolder _vis_holder = new itransport.PredefPlanDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PredefPlanDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PredefPlanDataHelper.type());
          _type = _orb().create_alias_tc(id(), "PredefPlanDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PredefPlanDataSeq:1.0";
  }
  public final static itransport.PredefPlanData[] EMPTY_LIST = {};
}
