package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePhaseStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SitePhaseStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SitePhaseStatusStruct&gt SitePhaseStatusStructSeq;
 * </pre>
 */
public final class SitePhaseStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SitePhaseStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SitePhaseStatusStruct[] result;
    final int $length114 = _input.read_long();
    if($length114 != 0) {
    result = new itransport.SitePhaseStatusStruct[$length114];
    for (int $counter115 = 0; $counter115 < $length114; $counter115++) {
    result[$counter115] = itransport.SitePhaseStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SitePhaseStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SitePhaseStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter116 = 0;  $counter116 < _vis_value.length; $counter116++) {
    if (_vis_value[$counter116] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SitePhaseStatusStructHelper.write(_output, _vis_value[$counter116]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SitePhaseStatusStruct[] _vis_value) {
    any.type(itransport.SitePhaseStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.SitePhaseStatusStructSeqHolder(_vis_value));
  }

  public static itransport.SitePhaseStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SitePhaseStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SitePhaseStatusStructSeqHolder _vis_holder = new itransport.SitePhaseStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SitePhaseStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SitePhaseStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SitePhaseStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SitePhaseStatusStructSeq:1.0";
  }
  public final static itransport.SitePhaseStatusStruct[] EMPTY_LIST = {};
}
