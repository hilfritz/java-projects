package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN_PROG_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN_PROG_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_SCN_PROG&gt T_SCN_PROG_Seq;
 * </pre>
 */
public final class T_SCN_PROG_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_SCN_PROG[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.T_SCN_PROG[] result;
    final int $length50 = _input.read_long();
    if($length50 != 0) {
    result = new itransport.T_SCN_PROG[$length50];
    for (int $counter51 = 0; $counter51 < $length50; $counter51++) {
    result[$counter51] = itransport.T_SCN_PROGHelper.read(_input);
    }
    }
    else {
    result = itransport.T_SCN_PROG_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_SCN_PROG[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter52 = 0;  $counter52 < _vis_value.length; $counter52++) {
    if (_vis_value[$counter52] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.T_SCN_PROGHelper.write(_output, _vis_value[$counter52]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_SCN_PROG[] _vis_value) {
    any.type(itransport.T_SCN_PROG_SeqHelper.type());
    any.insert_Streamable(new itransport.T_SCN_PROG_SeqHolder(_vis_value));
  }

  public static itransport.T_SCN_PROG[] extract (final org.omg.CORBA.Any any) {
    itransport.T_SCN_PROG[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_SCN_PROG_SeqHolder _vis_holder = new itransport.T_SCN_PROG_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.T_SCN_PROG_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.T_SCN_PROGHelper.type());
          _type = _orb().create_alias_tc(id(), "T_SCN_PROG_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_SCN_PROG_Seq:1.0";
  }
  public final static itransport.T_SCN_PROG[] EMPTY_LIST = {};
}
