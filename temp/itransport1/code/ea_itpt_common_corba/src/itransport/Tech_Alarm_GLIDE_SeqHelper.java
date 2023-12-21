package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_GLIDE_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_GLIDE_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Tech_Alarm_GLIDE&gt Tech_Alarm_GLIDE_Seq;
 * </pre>
 */
public final class Tech_Alarm_GLIDE_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Tech_Alarm_GLIDE[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Tech_Alarm_GLIDE[] result;
    final int $length12 = _input.read_long();
    if($length12 != 0) {
    result = new itransport.Tech_Alarm_GLIDE[$length12];
    for (int $counter13 = 0; $counter13 < $length12; $counter13++) {
    result[$counter13] = itransport.Tech_Alarm_GLIDEHelper.read(_input);
    }
    }
    else {
    result = itransport.Tech_Alarm_GLIDE_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Tech_Alarm_GLIDE[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter14 = 0;  $counter14 < _vis_value.length; $counter14++) {
    if (_vis_value[$counter14] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Tech_Alarm_GLIDEHelper.write(_output, _vis_value[$counter14]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Tech_Alarm_GLIDE[] _vis_value) {
    any.type(itransport.Tech_Alarm_GLIDE_SeqHelper.type());
    any.insert_Streamable(new itransport.Tech_Alarm_GLIDE_SeqHolder(_vis_value));
  }

  public static itransport.Tech_Alarm_GLIDE[] extract (final org.omg.CORBA.Any any) {
    itransport.Tech_Alarm_GLIDE[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Tech_Alarm_GLIDE_SeqHolder _vis_holder = new itransport.Tech_Alarm_GLIDE_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Tech_Alarm_GLIDE_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Tech_Alarm_GLIDEHelper.type());
          _type = _orb().create_alias_tc(id(), "Tech_Alarm_GLIDE_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Tech_Alarm_GLIDE_Seq:1.0";
  }
  public final static itransport.Tech_Alarm_GLIDE[] EMPTY_LIST = {};
}
