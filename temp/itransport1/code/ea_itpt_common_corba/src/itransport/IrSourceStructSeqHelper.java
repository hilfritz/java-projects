package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrSourceStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrSourceStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrSourceStruct&gt IrSourceStructSeq;
 * </pre>
 */
public final class IrSourceStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrSourceStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrSourceStruct[] result;
    final int $length114 = _input.read_long();
    if($length114 != 0) {
    result = new itransport.IrSourceStruct[$length114];
    for (int $counter115 = 0; $counter115 < $length114; $counter115++) {
    result[$counter115] = itransport.IrSourceStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrSourceStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrSourceStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter116 = 0;  $counter116 < _vis_value.length; $counter116++) {
    if (_vis_value[$counter116] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrSourceStructHelper.write(_output, _vis_value[$counter116]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrSourceStruct[] _vis_value) {
    any.type(itransport.IrSourceStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrSourceStructSeqHolder(_vis_value));
  }

  public static itransport.IrSourceStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrSourceStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrSourceStructSeqHolder _vis_holder = new itransport.IrSourceStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrSourceStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrSourceStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrSourceStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrSourceStructSeq:1.0";
  }
  public final static itransport.IrSourceStruct[] EMPTY_LIST = {};
}
