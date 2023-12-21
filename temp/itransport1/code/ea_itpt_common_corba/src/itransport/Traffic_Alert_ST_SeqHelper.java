package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_ST_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_ST_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert_ST&gt Traffic_Alert_ST_Seq;
 * </pre>
 */
public final class Traffic_Alert_ST_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert_ST[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Traffic_Alert_ST[] result;
    final int $length6 = _input.read_long();
    if($length6 != 0) {
    result = new itransport.Traffic_Alert_ST[$length6];
    for (int $counter7 = 0; $counter7 < $length6; $counter7++) {
    result[$counter7] = itransport.Traffic_Alert_STHelper.read(_input);
    }
    }
    else {
    result = itransport.Traffic_Alert_ST_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert_ST[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter8 = 0;  $counter8 < _vis_value.length; $counter8++) {
    if (_vis_value[$counter8] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Traffic_Alert_STHelper.write(_output, _vis_value[$counter8]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert_ST[] _vis_value) {
    any.type(itransport.Traffic_Alert_ST_SeqHelper.type());
    any.insert_Streamable(new itransport.Traffic_Alert_ST_SeqHolder(_vis_value));
  }

  public static itransport.Traffic_Alert_ST[] extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert_ST[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_ST_SeqHolder _vis_holder = new itransport.Traffic_Alert_ST_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Traffic_Alert_ST_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Traffic_Alert_STHelper.type());
          _type = _orb().create_alias_tc(id(), "Traffic_Alert_ST_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_ST_Seq:1.0";
  }
  public final static itransport.Traffic_Alert_ST[] EMPTY_LIST = {};
}
