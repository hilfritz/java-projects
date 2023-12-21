package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDE_Tech_Alarm_Desc_Seq
 * <li> <b>Repository Id</b> IDL:itransport/GLIDE_Tech_Alarm_Desc_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GLIDE_Tech_Alarm_Desc&gt GLIDE_Tech_Alarm_Desc_Seq;
 * </pre>
 */
public final class GLIDE_Tech_Alarm_Desc_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GLIDE_Tech_Alarm_Desc[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GLIDE_Tech_Alarm_Desc[] result;
    final int $length271 = _input.read_long();
    if($length271 != 0) {
    result = new itransport.GLIDE_Tech_Alarm_Desc[$length271];
    for (int $counter272 = 0; $counter272 < $length271; $counter272++) {
    result[$counter272] = itransport.GLIDE_Tech_Alarm_DescHelper.read(_input);
    }
    }
    else {
    result = itransport.GLIDE_Tech_Alarm_Desc_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GLIDE_Tech_Alarm_Desc[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter273 = 0;  $counter273 < _vis_value.length; $counter273++) {
    if (_vis_value[$counter273] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GLIDE_Tech_Alarm_DescHelper.write(_output, _vis_value[$counter273]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GLIDE_Tech_Alarm_Desc[] _vis_value) {
    any.type(itransport.GLIDE_Tech_Alarm_Desc_SeqHelper.type());
    any.insert_Streamable(new itransport.GLIDE_Tech_Alarm_Desc_SeqHolder(_vis_value));
  }

  public static itransport.GLIDE_Tech_Alarm_Desc[] extract (final org.omg.CORBA.Any any) {
    itransport.GLIDE_Tech_Alarm_Desc[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GLIDE_Tech_Alarm_Desc_SeqHolder _vis_holder = new itransport.GLIDE_Tech_Alarm_Desc_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GLIDE_Tech_Alarm_Desc_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GLIDE_Tech_Alarm_DescHelper.type());
          _type = _orb().create_alias_tc(id(), "GLIDE_Tech_Alarm_Desc_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GLIDE_Tech_Alarm_Desc_Seq:1.0";
  }
  public final static itransport.GLIDE_Tech_Alarm_Desc[] EMPTY_LIST = {};
}
