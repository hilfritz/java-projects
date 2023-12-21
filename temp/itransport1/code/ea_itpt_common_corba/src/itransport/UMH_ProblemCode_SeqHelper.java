package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ProblemCode_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ProblemCode_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_ProblemCode&gt UMH_ProblemCode_Seq;
 * </pre>
 */
public final class UMH_ProblemCode_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_ProblemCode[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_ProblemCode[] result;
    final int $length247 = _input.read_long();
    if($length247 != 0) {
    result = new itransport.UMH_ProblemCode[$length247];
    for (int $counter248 = 0; $counter248 < $length247; $counter248++) {
    result[$counter248] = itransport.UMH_ProblemCodeHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_ProblemCode_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_ProblemCode[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter249 = 0;  $counter249 < _vis_value.length; $counter249++) {
    if (_vis_value[$counter249] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_ProblemCodeHelper.write(_output, _vis_value[$counter249]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_ProblemCode[] _vis_value) {
    any.type(itransport.UMH_ProblemCode_SeqHelper.type());
    any.insert_Streamable(new itransport.UMH_ProblemCode_SeqHolder(_vis_value));
  }

  public static itransport.UMH_ProblemCode[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_ProblemCode[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_ProblemCode_SeqHolder _vis_holder = new itransport.UMH_ProblemCode_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_ProblemCode_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_ProblemCodeHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_ProblemCode_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_ProblemCode_Seq:1.0";
  }
  public final static itransport.UMH_ProblemCode[] EMPTY_LIST = {};
}
