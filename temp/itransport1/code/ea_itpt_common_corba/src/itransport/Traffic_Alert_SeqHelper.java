package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert&gt Traffic_Alert_Seq;
 * </pre>
 */
public final class Traffic_Alert_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Traffic_Alert[] result;
    final int $length87 = _input.read_long();
    if($length87 != 0) {
    result = new itransport.Traffic_Alert[$length87];
    for (int $counter88 = 0; $counter88 < $length87; $counter88++) {
    result[$counter88] = itransport.Traffic_AlertHelper.read(_input);
    }
    }
    else {
    result = itransport.Traffic_Alert_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter89 = 0;  $counter89 < _vis_value.length; $counter89++) {
    if (_vis_value[$counter89] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Traffic_AlertHelper.write(_output, _vis_value[$counter89]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert[] _vis_value) {
    any.type(itransport.Traffic_Alert_SeqHelper.type());
    any.insert_Streamable(new itransport.Traffic_Alert_SeqHolder(_vis_value));
  }

  public static itransport.Traffic_Alert[] extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_SeqHolder _vis_holder = new itransport.Traffic_Alert_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Traffic_Alert_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Traffic_AlertHelper.type());
          _type = _orb().create_alias_tc(id(), "Traffic_Alert_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_Seq:1.0";
  }
  public final static itransport.Traffic_Alert[] EMPTY_LIST = {};
}
