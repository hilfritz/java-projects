package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteOffsetPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteOffsetPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteOffsetPlanStruct&gt SiteOffsetPlanStructSeq;
 * </pre>
 */
public final class SiteOffsetPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteOffsetPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteOffsetPlanStruct[] result;
    final int $length93 = _input.read_long();
    if($length93 != 0) {
    result = new itransport.SiteOffsetPlanStruct[$length93];
    for (int $counter94 = 0; $counter94 < $length93; $counter94++) {
    result[$counter94] = itransport.SiteOffsetPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteOffsetPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteOffsetPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter95 = 0;  $counter95 < _vis_value.length; $counter95++) {
    if (_vis_value[$counter95] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteOffsetPlanStructHelper.write(_output, _vis_value[$counter95]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteOffsetPlanStruct[] _vis_value) {
    any.type(itransport.SiteOffsetPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteOffsetPlanStructSeqHolder(_vis_value));
  }

  public static itransport.SiteOffsetPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteOffsetPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteOffsetPlanStructSeqHolder _vis_holder = new itransport.SiteOffsetPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteOffsetPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteOffsetPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteOffsetPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteOffsetPlanStructSeq:1.0";
  }
  public final static itransport.SiteOffsetPlanStruct[] EMPTY_LIST = {};
}
