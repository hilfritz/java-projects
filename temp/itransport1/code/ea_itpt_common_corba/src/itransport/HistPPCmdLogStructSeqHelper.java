package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistPPCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistPPCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistPPCmdLogStruct&gt HistPPCmdLogStructSeq;
 * </pre>
 */
public final class HistPPCmdLogStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistPPCmdLogStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.HistPPCmdLogStruct[] result;
    final int $length201 = _input.read_long();
    if($length201 != 0) {
    result = new itransport.HistPPCmdLogStruct[$length201];
    for (int $counter202 = 0; $counter202 < $length201; $counter202++) {
    result[$counter202] = itransport.HistPPCmdLogStructHelper.read(_input);
    }
    }
    else {
    result = itransport.HistPPCmdLogStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistPPCmdLogStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter203 = 0;  $counter203 < _vis_value.length; $counter203++) {
    if (_vis_value[$counter203] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.HistPPCmdLogStructHelper.write(_output, _vis_value[$counter203]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistPPCmdLogStruct[] _vis_value) {
    any.type(itransport.HistPPCmdLogStructSeqHelper.type());
    any.insert_Streamable(new itransport.HistPPCmdLogStructSeqHolder(_vis_value));
  }

  public static itransport.HistPPCmdLogStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.HistPPCmdLogStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistPPCmdLogStructSeqHolder _vis_holder = new itransport.HistPPCmdLogStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.HistPPCmdLogStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.HistPPCmdLogStructHelper.type());
          _type = _orb().create_alias_tc(id(), "HistPPCmdLogStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistPPCmdLogStructSeq:1.0";
  }
  public final static itransport.HistPPCmdLogStruct[] EMPTY_LIST = {};
}
