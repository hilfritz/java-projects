package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSignalGroupStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteSignalGroupStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteSignalGroupStatusStruct&gt SiteSignalGroupStatusStructSeq;
 * </pre>
 */
public final class SiteSignalGroupStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteSignalGroupStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteSignalGroupStatusStruct[] result;
    final int $length68 = _input.read_long();
    if($length68 != 0) {
    result = new itransport.SiteSignalGroupStatusStruct[$length68];
    for (int $counter69 = 0; $counter69 < $length68; $counter69++) {
    result[$counter69] = itransport.SiteSignalGroupStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteSignalGroupStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteSignalGroupStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter70 = 0;  $counter70 < _vis_value.length; $counter70++) {
    if (_vis_value[$counter70] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteSignalGroupStatusStructHelper.write(_output, _vis_value[$counter70]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteSignalGroupStatusStruct[] _vis_value) {
    any.type(itransport.SiteSignalGroupStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteSignalGroupStatusStructSeqHolder(_vis_value));
  }

  public static itransport.SiteSignalGroupStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteSignalGroupStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteSignalGroupStatusStructSeqHolder _vis_holder = new itransport.SiteSignalGroupStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteSignalGroupStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteSignalGroupStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteSignalGroupStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteSignalGroupStatusStructSeq:1.0";
  }
  public final static itransport.SiteSignalGroupStatusStruct[] EMPTY_LIST = {};
}
