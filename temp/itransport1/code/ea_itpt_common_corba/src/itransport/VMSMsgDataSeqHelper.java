package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VMSMsgData&gt VMSMsgDataSeq;
 * </pre>
 */
public final class VMSMsgDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSMsgData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.VMSMsgData[] result;
    final int $length34 = _input.read_long();
    if($length34 != 0) {
    result = new itransport.VMSMsgData[$length34];
    for (int $counter35 = 0; $counter35 < $length34; $counter35++) {
    result[$counter35] = itransport.VMSMsgDataHelper.read(_input);
    }
    }
    else {
    result = itransport.VMSMsgDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSMsgData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter36 = 0;  $counter36 < _vis_value.length; $counter36++) {
    if (_vis_value[$counter36] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.VMSMsgDataHelper.write(_output, _vis_value[$counter36]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSMsgData[] _vis_value) {
    any.type(itransport.VMSMsgDataSeqHelper.type());
    any.insert_Streamable(new itransport.VMSMsgDataSeqHolder(_vis_value));
  }

  public static itransport.VMSMsgData[] extract (final org.omg.CORBA.Any any) {
    itransport.VMSMsgData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSMsgDataSeqHolder _vis_holder = new itransport.VMSMsgDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.VMSMsgDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.VMSMsgDataHelper.type());
          _type = _orb().create_alias_tc(id(), "VMSMsgDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSMsgDataSeq:1.0";
  }
  public final static itransport.VMSMsgData[] EMPTY_LIST = {};
}
