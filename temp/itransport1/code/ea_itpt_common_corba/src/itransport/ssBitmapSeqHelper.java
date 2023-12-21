package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ssBitmapSeq
 * <li> <b>Repository Id</b> IDL:itransport/ssBitmapSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltunsigned long,8&gt ssBitmapSeq;
 * </pre>
 */
public final class ssBitmapSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static int[] read (final org.omg.CORBA.portable.InputStream _input) {
    int[] result;
    final int $length1 = _input.read_long();
    if($length1 != 0) {
    result = new int[$length1];
    _input.read_ulong_array(result, 0, $length1);
    }
    else {
    result = itransport.ssBitmapSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final int[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    if (_vis_value.length > 8) {
      throw new org.omg.CORBA.MARSHAL("Invalid sequence length");
    }
    _output.write_long(_vis_value.length);
    _output.write_ulong_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final int[] _vis_value) {
    any.type(itransport.ssBitmapSeqHelper.type());
    any.insert_Streamable(new itransport.ssBitmapSeqHolder(_vis_value));
  }

  public static int[] extract (final org.omg.CORBA.Any any) {
    int[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ssBitmapSeqHolder _vis_holder = new itransport.ssBitmapSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ssBitmapSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(8, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong));
          _type = _orb().create_alias_tc(id(), "ssBitmapSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ssBitmapSeq:1.0";
  }
  public final static int[] EMPTY_LIST = {};
}
