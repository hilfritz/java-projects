package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFlagsStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteFlagsStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteFlagsStatusStruct&gt SiteFlagsStatusStructSeq;
 * </pre>
 */
public final class SiteFlagsStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteFlagsStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteFlagsStatusStruct[] result;
    final int $length65 = _input.read_long();
    if($length65 != 0) {
    result = new itransport.SiteFlagsStatusStruct[$length65];
    for (int $counter66 = 0; $counter66 < $length65; $counter66++) {
    result[$counter66] = itransport.SiteFlagsStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteFlagsStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteFlagsStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter67 = 0;  $counter67 < _vis_value.length; $counter67++) {
    if (_vis_value[$counter67] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteFlagsStatusStructHelper.write(_output, _vis_value[$counter67]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteFlagsStatusStruct[] _vis_value) {
    any.type(itransport.SiteFlagsStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteFlagsStatusStructSeqHolder(_vis_value));
  }

  public static itransport.SiteFlagsStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteFlagsStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteFlagsStatusStructSeqHolder _vis_holder = new itransport.SiteFlagsStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteFlagsStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteFlagsStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteFlagsStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteFlagsStatusStructSeq:1.0";
  }
  public final static itransport.SiteFlagsStatusStruct[] EMPTY_LIST = {};
}
