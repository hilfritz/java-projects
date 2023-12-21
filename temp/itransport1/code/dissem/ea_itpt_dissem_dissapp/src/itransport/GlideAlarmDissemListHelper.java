package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideAlarmDissemList
 * <li> <b>Repository Id</b> IDL:itransport/GlideAlarmDissemList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structGlideAlarmDissem&gt GlideAlarmDissemList;
 * </pre>
 */
public final class GlideAlarmDissemListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structGlideAlarmDissem[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structGlideAlarmDissem[] result;
    final int $length32 = _input.read_long();
    if($length32 != 0) {
    result = new itransport.structGlideAlarmDissem[$length32];
    for (int $counter33 = 0; $counter33 < $length32; $counter33++) {
    result[$counter33] = itransport.structGlideAlarmDissemHelper.read(_input);
    }
    }
    else {
    result = itransport.GlideAlarmDissemListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structGlideAlarmDissem[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter34 = 0;  $counter34 < _vis_value.length; $counter34++) {
    if (_vis_value[$counter34] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structGlideAlarmDissemHelper.write(_output, _vis_value[$counter34]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structGlideAlarmDissem[] _vis_value) {
    any.type(itransport.GlideAlarmDissemListHelper.type());
    any.insert_Streamable(new itransport.GlideAlarmDissemListHolder(_vis_value));
  }

  public static itransport.structGlideAlarmDissem[] extract (final org.omg.CORBA.Any any) {
    itransport.structGlideAlarmDissem[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GlideAlarmDissemListHolder _vis_holder = new itransport.GlideAlarmDissemListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GlideAlarmDissemListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structGlideAlarmDissemHelper.type());
          _type = _orb().create_alias_tc(id(), "GlideAlarmDissemList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GlideAlarmDissemList:1.0";
  }
  public final static itransport.structGlideAlarmDissem[] EMPTY_LIST = {};
}
