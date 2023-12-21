package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrEntranceStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrEntranceStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrEntranceStruct&gt IrEntranceStructSeq;
 * </pre>
 */
public final class IrEntranceStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrEntranceStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrEntranceStruct[] result;
    final int $length102 = _input.read_long();
    if($length102 != 0) {
    result = new itransport.IrEntranceStruct[$length102];
    for (int $counter103 = 0; $counter103 < $length102; $counter103++) {
    result[$counter103] = itransport.IrEntranceStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrEntranceStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrEntranceStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter104 = 0;  $counter104 < _vis_value.length; $counter104++) {
    if (_vis_value[$counter104] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrEntranceStructHelper.write(_output, _vis_value[$counter104]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrEntranceStruct[] _vis_value) {
    any.type(itransport.IrEntranceStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrEntranceStructSeqHolder(_vis_value));
  }

  public static itransport.IrEntranceStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrEntranceStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrEntranceStructSeqHolder _vis_holder = new itransport.IrEntranceStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrEntranceStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrEntranceStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrEntranceStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrEntranceStructSeq:1.0";
  }
  public final static itransport.IrEntranceStruct[] EMPTY_LIST = {};
}
