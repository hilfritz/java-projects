package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TED_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_TED_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_TED&gt T_TED_Seq;
 * </pre>
 */
public final class T_TED_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_TED[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.T_TED[] result;
    final int $length36 = _input.read_long();
    if($length36 != 0) {
    result = new itransport.T_TED[$length36];
    for (int $counter37 = 0; $counter37 < $length36; $counter37++) {
    result[$counter37] = itransport.T_TEDHelper.read(_input);
    }
    }
    else {
    result = itransport.T_TED_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_TED[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter38 = 0;  $counter38 < _vis_value.length; $counter38++) {
    if (_vis_value[$counter38] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.T_TEDHelper.write(_output, _vis_value[$counter38]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_TED[] _vis_value) {
    any.type(itransport.T_TED_SeqHelper.type());
    any.insert_Streamable(new itransport.T_TED_SeqHolder(_vis_value));
  }

  public static itransport.T_TED[] extract (final org.omg.CORBA.Any any) {
    itransport.T_TED[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_TED_SeqHolder _vis_holder = new itransport.T_TED_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.T_TED_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.T_TEDHelper.type());
          _type = _orb().create_alias_tc(id(), "T_TED_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_TED_Seq:1.0";
  }
  public final static itransport.T_TED[] EMPTY_LIST = {};
}
