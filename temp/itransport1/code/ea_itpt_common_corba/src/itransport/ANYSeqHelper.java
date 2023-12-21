package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ANYSeq
 * <li> <b>Repository Id</b> IDL:itransport/ANYSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltany&gt ANYSeq;
 * </pre>
 */
public final class ANYSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static org.omg.CORBA.Any[] read (final org.omg.CORBA.portable.InputStream _input) {
    org.omg.CORBA.Any[] result;
    final int $length15 = _input.read_long();
    if($length15 != 0) {
    result = new org.omg.CORBA.Any[$length15];
    org.omg.CORBA.AnySeqHolder $holder16 = new org.omg.CORBA.AnySeqHolder();
    $holder16.value = result;
    ((com.inprise.vbroker.orb.CDRInputStream)_input).read_any_array($holder16, 0, $length15);
    result = $holder16.value;
    }
    else {
    result = itransport.ANYSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final org.omg.CORBA.Any[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    ((com.inprise.vbroker.orb.CDROutputStream)_output).write_any_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final org.omg.CORBA.Any[] _vis_value) {
    any.type(itransport.ANYSeqHelper.type());
    any.insert_Streamable(new itransport.ANYSeqHolder(_vis_value));
  }

  public static org.omg.CORBA.Any[] extract (final org.omg.CORBA.Any any) {
    org.omg.CORBA.Any[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ANYSeqHolder _vis_holder = new itransport.ANYSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ANYSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any));
          _type = _orb().create_alias_tc(id(), "ANYSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ANYSeq:1.0";
  }
  public final static org.omg.CORBA.Any[] EMPTY_LIST = {};
}
