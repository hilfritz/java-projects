package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideAlarmList
 * <li> <b>Repository Id</b> IDL:itransport/GlideAlarmList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structGlideAlarm&gt GlideAlarmList;
 * </pre>
 */
public final class GlideAlarmListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structGlideAlarm[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structGlideAlarm[] result;
    final int $length15 = _input.read_long();
    if($length15 != 0) {
    result = new itransport.structGlideAlarm[$length15];
    for (int $counter16 = 0; $counter16 < $length15; $counter16++) {
    result[$counter16] = itransport.structGlideAlarmHelper.read(_input);
    }
    }
    else {
    result = itransport.GlideAlarmListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structGlideAlarm[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter17 = 0;  $counter17 < _vis_value.length; $counter17++) {
    if (_vis_value[$counter17] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structGlideAlarmHelper.write(_output, _vis_value[$counter17]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structGlideAlarm[] _vis_value) {
    any.type(itransport.GlideAlarmListHelper.type());
    any.insert_Streamable(new itransport.GlideAlarmListHolder(_vis_value));
  }

  public static itransport.structGlideAlarm[] extract (final org.omg.CORBA.Any any) {
    itransport.structGlideAlarm[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GlideAlarmListHolder _vis_holder = new itransport.GlideAlarmListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GlideAlarmListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structGlideAlarmHelper.type());
          _type = _orb().create_alias_tc(id(), "GlideAlarmList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GlideAlarmList:1.0";
  }
  public final static itransport.structGlideAlarm[] EMPTY_LIST = {};
}
