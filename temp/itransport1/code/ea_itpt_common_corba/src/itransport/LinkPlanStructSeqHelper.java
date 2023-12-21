package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/LinkPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LinkPlanStruct&gt LinkPlanStructSeq;
 * </pre>
 */
public final class LinkPlanStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LinkPlanStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.LinkPlanStruct[] result;
    final int $length87 = _input.read_long();
    if($length87 != 0) {
    result = new itransport.LinkPlanStruct[$length87];
    for (int $counter88 = 0; $counter88 < $length87; $counter88++) {
    result[$counter88] = itransport.LinkPlanStructHelper.read(_input);
    }
    }
    else {
    result = itransport.LinkPlanStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LinkPlanStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter89 = 0;  $counter89 < _vis_value.length; $counter89++) {
    if (_vis_value[$counter89] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.LinkPlanStructHelper.write(_output, _vis_value[$counter89]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LinkPlanStruct[] _vis_value) {
    any.type(itransport.LinkPlanStructSeqHelper.type());
    any.insert_Streamable(new itransport.LinkPlanStructSeqHolder(_vis_value));
  }

  public static itransport.LinkPlanStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.LinkPlanStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LinkPlanStructSeqHolder _vis_holder = new itransport.LinkPlanStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LinkPlanStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.LinkPlanStructHelper.type());
          _type = _orb().create_alias_tc(id(), "LinkPlanStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LinkPlanStructSeq:1.0";
  }
  public final static itransport.LinkPlanStruct[] EMPTY_LIST = {};
}
