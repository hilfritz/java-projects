package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_AlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/Seq_AlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.AlarmClose&gt Seq_AlarmClose;
 * </pre>
 */
public final class Seq_AlarmCloseHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmClose[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmClose[] result;
    final int $length37 = _input.read_long();
    result = new UMH.GenericAlarmClose[$length37];
    for (int $counter38 = 0; $counter38 < $length37; $counter38++) {
      result[$counter38] = UMH.GenericAlarmCloseHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmClose[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter39 = 0;  $counter39 < _vis_value.length; $counter39++) {
      UMH.GenericAlarmCloseHelper.write(_output, _vis_value[$counter39]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmClose[] _vis_value) {
    any.type(UMH.Seq_AlarmCloseHelper.type());
    any.insert_Streamable(new UMH.Seq_AlarmCloseHolder(_vis_value));
  }

  public static UMH.GenericAlarmClose[] extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmClose[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_AlarmCloseHolder _vis_holder = new UMH.Seq_AlarmCloseHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_AlarmCloseHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.AlarmCloseHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_AlarmClose", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_AlarmClose:1.0";
  }
}
