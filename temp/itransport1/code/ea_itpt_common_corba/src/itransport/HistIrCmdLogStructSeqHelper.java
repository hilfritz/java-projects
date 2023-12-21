package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIrCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistIrCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistIrCmdLogStruct&gt HistIrCmdLogStructSeq;
 * </pre>
 */
public final class HistIrCmdLogStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistIrCmdLogStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.HistIrCmdLogStruct[] result;
    final int $length198 = _input.read_long();
    if($length198 != 0) {
    result = new itransport.HistIrCmdLogStruct[$length198];
    for (int $counter199 = 0; $counter199 < $length198; $counter199++) {
    result[$counter199] = itransport.HistIrCmdLogStructHelper.read(_input);
    }
    }
    else {
    result = itransport.HistIrCmdLogStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistIrCmdLogStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter200 = 0;  $counter200 < _vis_value.length; $counter200++) {
    if (_vis_value[$counter200] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.HistIrCmdLogStructHelper.write(_output, _vis_value[$counter200]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistIrCmdLogStruct[] _vis_value) {
    any.type(itransport.HistIrCmdLogStructSeqHelper.type());
    any.insert_Streamable(new itransport.HistIrCmdLogStructSeqHolder(_vis_value));
  }

  public static itransport.HistIrCmdLogStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.HistIrCmdLogStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistIrCmdLogStructSeqHolder _vis_holder = new itransport.HistIrCmdLogStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.HistIrCmdLogStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.HistIrCmdLogStructHelper.type());
          _type = _orb().create_alias_tc(id(), "HistIrCmdLogStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistIrCmdLogStructSeq:1.0";
  }
  public final static itransport.HistIrCmdLogStruct[] EMPTY_LIST = {};
}
