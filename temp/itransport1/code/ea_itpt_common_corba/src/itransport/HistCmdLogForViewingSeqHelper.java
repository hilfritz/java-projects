package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistCmdLogForViewingSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistCmdLogForViewingSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistCmdLogForViewing&gt HistCmdLogForViewingSeq;
 * </pre>
 */
public final class HistCmdLogForViewingSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistCmdLogForViewing[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.HistCmdLogForViewing[] result;
    final int $length204 = _input.read_long();
    if($length204 != 0) {
    result = new itransport.HistCmdLogForViewing[$length204];
    for (int $counter205 = 0; $counter205 < $length204; $counter205++) {
    result[$counter205] = itransport.HistCmdLogForViewingHelper.read(_input);
    }
    }
    else {
    result = itransport.HistCmdLogForViewingSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistCmdLogForViewing[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter206 = 0;  $counter206 < _vis_value.length; $counter206++) {
    if (_vis_value[$counter206] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.HistCmdLogForViewingHelper.write(_output, _vis_value[$counter206]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistCmdLogForViewing[] _vis_value) {
    any.type(itransport.HistCmdLogForViewingSeqHelper.type());
    any.insert_Streamable(new itransport.HistCmdLogForViewingSeqHolder(_vis_value));
  }

  public static itransport.HistCmdLogForViewing[] extract (final org.omg.CORBA.Any any) {
    itransport.HistCmdLogForViewing[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistCmdLogForViewingSeqHolder _vis_holder = new itransport.HistCmdLogForViewingSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.HistCmdLogForViewingSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.HistCmdLogForViewingHelper.type());
          _type = _orb().create_alias_tc(id(), "HistCmdLogForViewingSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistCmdLogForViewingSeq:1.0";
  }
  public final static itransport.HistCmdLogForViewing[] EMPTY_LIST = {};
}
