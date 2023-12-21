package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistEqpCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistEqpCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistEqpCmdLogStruct&gt HistEqpCmdLogStructSeq;
 * </pre>
 */
public final class HistEqpCmdLogStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistEqpCmdLogStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.HistEqpCmdLogStruct[] result;
    final int $length195 = _input.read_long();
    if($length195 != 0) {
    result = new itransport.HistEqpCmdLogStruct[$length195];
    for (int $counter196 = 0; $counter196 < $length195; $counter196++) {
    result[$counter196] = itransport.HistEqpCmdLogStructHelper.read(_input);
    }
    }
    else {
    result = itransport.HistEqpCmdLogStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistEqpCmdLogStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter197 = 0;  $counter197 < _vis_value.length; $counter197++) {
    if (_vis_value[$counter197] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.HistEqpCmdLogStructHelper.write(_output, _vis_value[$counter197]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistEqpCmdLogStruct[] _vis_value) {
    any.type(itransport.HistEqpCmdLogStructSeqHelper.type());
    any.insert_Streamable(new itransport.HistEqpCmdLogStructSeqHolder(_vis_value));
  }

  public static itransport.HistEqpCmdLogStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.HistEqpCmdLogStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistEqpCmdLogStructSeqHolder _vis_holder = new itransport.HistEqpCmdLogStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.HistEqpCmdLogStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.HistEqpCmdLogStructHelper.type());
          _type = _orb().create_alias_tc(id(), "HistEqpCmdLogStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistEqpCmdLogStructSeq:1.0";
  }
  public final static itransport.HistEqpCmdLogStruct[] EMPTY_LIST = {};
}
