package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_ST_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_ST_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Reading_Alarm_ST&gt Reading_Alarm_ST_Seq;
 * </pre>
 */
public final class Reading_Alarm_ST_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Reading_Alarm_ST[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Reading_Alarm_ST[] result;
    final int $length12 = _input.read_long();
    if($length12 != 0) {
    result = new itransport.Reading_Alarm_ST[$length12];
    for (int $counter13 = 0; $counter13 < $length12; $counter13++) {
    result[$counter13] = itransport.Reading_Alarm_STHelper.read(_input);
    }
    }
    else {
    result = itransport.Reading_Alarm_ST_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Reading_Alarm_ST[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter14 = 0;  $counter14 < _vis_value.length; $counter14++) {
    if (_vis_value[$counter14] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Reading_Alarm_STHelper.write(_output, _vis_value[$counter14]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Reading_Alarm_ST[] _vis_value) {
    any.type(itransport.Reading_Alarm_ST_SeqHelper.type());
    any.insert_Streamable(new itransport.Reading_Alarm_ST_SeqHolder(_vis_value));
  }

  public static itransport.Reading_Alarm_ST[] extract (final org.omg.CORBA.Any any) {
    itransport.Reading_Alarm_ST[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Reading_Alarm_ST_SeqHolder _vis_holder = new itransport.Reading_Alarm_ST_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Reading_Alarm_ST_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Reading_Alarm_STHelper.type());
          _type = _orb().create_alias_tc(id(), "Reading_Alarm_ST_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Reading_Alarm_ST_Seq:1.0";
  }
  public final static itransport.Reading_Alarm_ST[] EMPTY_LIST = {};
}
