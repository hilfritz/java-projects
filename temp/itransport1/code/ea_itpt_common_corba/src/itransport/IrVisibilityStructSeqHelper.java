package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVisibilityStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrVisibilityStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrVisibilityStruct&gt IrVisibilityStructSeq;
 * </pre>
 */
public final class IrVisibilityStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrVisibilityStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrVisibilityStruct[] result;
    final int $length147 = _input.read_long();
    if($length147 != 0) {
    result = new itransport.IrVisibilityStruct[$length147];
    for (int $counter148 = 0; $counter148 < $length147; $counter148++) {
    result[$counter148] = itransport.IrVisibilityStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrVisibilityStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrVisibilityStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter149 = 0;  $counter149 < _vis_value.length; $counter149++) {
    if (_vis_value[$counter149] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrVisibilityStructHelper.write(_output, _vis_value[$counter149]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrVisibilityStruct[] _vis_value) {
    any.type(itransport.IrVisibilityStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrVisibilityStructSeqHolder(_vis_value));
  }

  public static itransport.IrVisibilityStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrVisibilityStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrVisibilityStructSeqHolder _vis_holder = new itransport.IrVisibilityStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrVisibilityStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrVisibilityStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrVisibilityStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrVisibilityStructSeq:1.0";
  }
  public final static itransport.IrVisibilityStruct[] EMPTY_LIST = {};
}
