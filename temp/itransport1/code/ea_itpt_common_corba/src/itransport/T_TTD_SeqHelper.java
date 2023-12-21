package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TTD_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_TTD_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_TTD&gt T_TTD_Seq;
 * </pre>
 */
public final class T_TTD_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_TTD[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.T_TTD[] result;
    final int $length39 = _input.read_long();
    if($length39 != 0) {
    result = new itransport.T_TTD[$length39];
    for (int $counter40 = 0; $counter40 < $length39; $counter40++) {
    result[$counter40] = itransport.T_TTDHelper.read(_input);
    }
    }
    else {
    result = itransport.T_TTD_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_TTD[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter41 = 0;  $counter41 < _vis_value.length; $counter41++) {
    if (_vis_value[$counter41] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.T_TTDHelper.write(_output, _vis_value[$counter41]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_TTD[] _vis_value) {
    any.type(itransport.T_TTD_SeqHelper.type());
    any.insert_Streamable(new itransport.T_TTD_SeqHolder(_vis_value));
  }

  public static itransport.T_TTD[] extract (final org.omg.CORBA.Any any) {
    itransport.T_TTD[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_TTD_SeqHolder _vis_holder = new itransport.T_TTD_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.T_TTD_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.T_TTDHelper.type());
          _type = _orb().create_alias_tc(id(), "T_TTD_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_TTD_Seq:1.0";
  }
  public final static itransport.T_TTD[] EMPTY_LIST = {};
}
