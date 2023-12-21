package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDangerTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrDangerTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrDangerTypeStruct&gt IrDangerTypeStructSeq;
 * </pre>
 */
public final class IrDangerTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrDangerTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrDangerTypeStruct[] result;
    final int $length126 = _input.read_long();
    if($length126 != 0) {
    result = new itransport.IrDangerTypeStruct[$length126];
    for (int $counter127 = 0; $counter127 < $length126; $counter127++) {
    result[$counter127] = itransport.IrDangerTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrDangerTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrDangerTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter128 = 0;  $counter128 < _vis_value.length; $counter128++) {
    if (_vis_value[$counter128] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrDangerTypeStructHelper.write(_output, _vis_value[$counter128]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrDangerTypeStruct[] _vis_value) {
    any.type(itransport.IrDangerTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrDangerTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrDangerTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrDangerTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrDangerTypeStructSeqHolder _vis_holder = new itransport.IrDangerTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrDangerTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrDangerTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrDangerTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrDangerTypeStructSeq:1.0";
  }
  public final static itransport.IrDangerTypeStruct[] EMPTY_LIST = {};
}
