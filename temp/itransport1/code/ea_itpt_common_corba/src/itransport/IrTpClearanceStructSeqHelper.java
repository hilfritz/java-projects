package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTpClearanceStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTpClearanceStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTpClearanceStruct&gt IrTpClearanceStructSeq;
 * </pre>
 */
public final class IrTpClearanceStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrTpClearanceStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrTpClearanceStruct[] result;
    final int $length135 = _input.read_long();
    if($length135 != 0) {
    result = new itransport.IrTpClearanceStruct[$length135];
    for (int $counter136 = 0; $counter136 < $length135; $counter136++) {
    result[$counter136] = itransport.IrTpClearanceStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrTpClearanceStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrTpClearanceStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter137 = 0;  $counter137 < _vis_value.length; $counter137++) {
    if (_vis_value[$counter137] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrTpClearanceStructHelper.write(_output, _vis_value[$counter137]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrTpClearanceStruct[] _vis_value) {
    any.type(itransport.IrTpClearanceStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrTpClearanceStructSeqHolder(_vis_value));
  }

  public static itransport.IrTpClearanceStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrTpClearanceStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrTpClearanceStructSeqHolder _vis_holder = new itransport.IrTpClearanceStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrTpClearanceStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrTpClearanceStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrTpClearanceStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrTpClearanceStructSeq:1.0";
  }
  public final static itransport.IrTpClearanceStruct[] EMPTY_LIST = {};
}
