package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTrafficStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTrafficStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTrafficStateStruct&gt IrTrafficStateStructSeq;
 * </pre>
 */
public final class IrTrafficStateStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrTrafficStateStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrTrafficStateStruct[] result;
    final int $length141 = _input.read_long();
    if($length141 != 0) {
    result = new itransport.IrTrafficStateStruct[$length141];
    for (int $counter142 = 0; $counter142 < $length141; $counter142++) {
    result[$counter142] = itransport.IrTrafficStateStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrTrafficStateStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrTrafficStateStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter143 = 0;  $counter143 < _vis_value.length; $counter143++) {
    if (_vis_value[$counter143] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrTrafficStateStructHelper.write(_output, _vis_value[$counter143]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrTrafficStateStruct[] _vis_value) {
    any.type(itransport.IrTrafficStateStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrTrafficStateStructSeqHolder(_vis_value));
  }

  public static itransport.IrTrafficStateStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrTrafficStateStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrTrafficStateStructSeqHolder _vis_holder = new itransport.IrTrafficStateStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrTrafficStateStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrTrafficStateStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrTrafficStateStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrTrafficStateStructSeq:1.0";
  }
  public final static itransport.IrTrafficStateStruct[] EMPTY_LIST = {};
}
