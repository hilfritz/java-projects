package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgCateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgCateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VMSMsgCateStruct&gt VMSMsgCateStructSeq;
 * </pre>
 */
public final class VMSMsgCateStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSMsgCateStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.VMSMsgCateStruct[] result;
    final int $length54 = _input.read_long();
    if($length54 != 0) {
    result = new itransport.VMSMsgCateStruct[$length54];
    for (int $counter55 = 0; $counter55 < $length54; $counter55++) {
    result[$counter55] = itransport.VMSMsgCateStructHelper.read(_input);
    }
    }
    else {
    result = itransport.VMSMsgCateStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSMsgCateStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter56 = 0;  $counter56 < _vis_value.length; $counter56++) {
    if (_vis_value[$counter56] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.VMSMsgCateStructHelper.write(_output, _vis_value[$counter56]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSMsgCateStruct[] _vis_value) {
    any.type(itransport.VMSMsgCateStructSeqHelper.type());
    any.insert_Streamable(new itransport.VMSMsgCateStructSeqHolder(_vis_value));
  }

  public static itransport.VMSMsgCateStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.VMSMsgCateStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSMsgCateStructSeqHolder _vis_holder = new itransport.VMSMsgCateStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.VMSMsgCateStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.VMSMsgCateStructHelper.type());
          _type = _orb().create_alias_tc(id(), "VMSMsgCateStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSMsgCateStructSeq:1.0";
  }
  public final static itransport.VMSMsgCateStruct[] EMPTY_LIST = {};
}
