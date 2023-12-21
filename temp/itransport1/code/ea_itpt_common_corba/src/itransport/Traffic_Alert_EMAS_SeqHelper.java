package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_EMAS_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_EMAS_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert_EMAS&gt Traffic_Alert_EMAS_Seq;
 * </pre>
 */
public final class Traffic_Alert_EMAS_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert_EMAS[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Traffic_Alert_EMAS[] result;
    final int $length3 = _input.read_long();
    if($length3 != 0) {
    result = new itransport.Traffic_Alert_EMAS[$length3];
    for (int $counter4 = 0; $counter4 < $length3; $counter4++) {
    result[$counter4] = itransport.Traffic_Alert_EMASHelper.read(_input);
    }
    }
    else {
    result = itransport.Traffic_Alert_EMAS_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert_EMAS[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter5 = 0;  $counter5 < _vis_value.length; $counter5++) {
    if (_vis_value[$counter5] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Traffic_Alert_EMASHelper.write(_output, _vis_value[$counter5]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert_EMAS[] _vis_value) {
    any.type(itransport.Traffic_Alert_EMAS_SeqHelper.type());
    any.insert_Streamable(new itransport.Traffic_Alert_EMAS_SeqHolder(_vis_value));
  }

  public static itransport.Traffic_Alert_EMAS[] extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert_EMAS[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_EMAS_SeqHolder _vis_holder = new itransport.Traffic_Alert_EMAS_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Traffic_Alert_EMAS_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Traffic_Alert_EMASHelper.type());
          _type = _orb().create_alias_tc(id(), "Traffic_Alert_EMAS_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_EMAS_Seq:1.0";
  }
  public final static itransport.Traffic_Alert_EMAS[] EMPTY_LIST = {};
}
