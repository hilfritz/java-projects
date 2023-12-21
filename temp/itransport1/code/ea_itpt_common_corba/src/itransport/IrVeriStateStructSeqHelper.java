package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVeriStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrVeriStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrVeriStateStruct&gt IrVeriStateStructSeq;
 * </pre>
 */
public final class IrVeriStateStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrVeriStateStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrVeriStateStruct[] result;
    final int $length108 = _input.read_long();
    if($length108 != 0) {
    result = new itransport.IrVeriStateStruct[$length108];
    for (int $counter109 = 0; $counter109 < $length108; $counter109++) {
    result[$counter109] = itransport.IrVeriStateStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrVeriStateStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrVeriStateStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter110 = 0;  $counter110 < _vis_value.length; $counter110++) {
    if (_vis_value[$counter110] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrVeriStateStructHelper.write(_output, _vis_value[$counter110]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrVeriStateStruct[] _vis_value) {
    any.type(itransport.IrVeriStateStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrVeriStateStructSeqHolder(_vis_value));
  }

  public static itransport.IrVeriStateStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrVeriStateStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrVeriStateStructSeqHolder _vis_holder = new itransport.IrVeriStateStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrVeriStateStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrVeriStateStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrVeriStateStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrVeriStateStructSeq:1.0";
  }
  public final static itransport.IrVeriStateStruct[] EMPTY_LIST = {};
}
