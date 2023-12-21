package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrExitStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrExitStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrExitStruct&gt IrExitStructSeq;
 * </pre>
 */
public final class IrExitStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrExitStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrExitStruct[] result;
    final int $length105 = _input.read_long();
    if($length105 != 0) {
    result = new itransport.IrExitStruct[$length105];
    for (int $counter106 = 0; $counter106 < $length105; $counter106++) {
    result[$counter106] = itransport.IrExitStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrExitStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrExitStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter107 = 0;  $counter107 < _vis_value.length; $counter107++) {
    if (_vis_value[$counter107] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrExitStructHelper.write(_output, _vis_value[$counter107]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrExitStruct[] _vis_value) {
    any.type(itransport.IrExitStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrExitStructSeqHolder(_vis_value));
  }

  public static itransport.IrExitStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrExitStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrExitStructSeqHolder _vis_holder = new itransport.IrExitStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrExitStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrExitStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrExitStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrExitStructSeq:1.0";
  }
  public final static itransport.IrExitStruct[] EMPTY_LIST = {};
}
