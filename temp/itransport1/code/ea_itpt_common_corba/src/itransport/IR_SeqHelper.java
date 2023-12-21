package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Seq
 * <li> <b>Repository Id</b> IDL:itransport/IR_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IR&gt IR_Seq;
 * </pre>
 */
public final class IR_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IR[] result;
    final int $length23 = _input.read_long();
    if($length23 != 0) {
    result = new itransport.IR[$length23];
    for (int $counter24 = 0; $counter24 < $length23; $counter24++) {
    result[$counter24] = itransport.IRHelper.read(_input);
    }
    }
    else {
    result = itransport.IR_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter25 = 0;  $counter25 < _vis_value.length; $counter25++) {
    if (_vis_value[$counter25] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IRHelper.write(_output, _vis_value[$counter25]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR[] _vis_value) {
    any.type(itransport.IR_SeqHelper.type());
    any.insert_Streamable(new itransport.IR_SeqHolder(_vis_value));
  }

  public static itransport.IR[] extract (final org.omg.CORBA.Any any) {
    itransport.IR[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_SeqHolder _vis_holder = new itransport.IR_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IR_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IRHelper.type());
          _type = _orb().create_alias_tc(id(), "IR_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Seq:1.0";
  }
  public final static itransport.IR[] EMPTY_LIST = {};
}
