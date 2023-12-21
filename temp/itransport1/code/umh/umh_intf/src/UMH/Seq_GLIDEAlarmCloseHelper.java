package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmClose&gt Seq_GLIDEAlarmClose;
 * </pre>
 */
public final class Seq_GLIDEAlarmCloseHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmClose[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmClose[] result;
    final int $length19 = _input.read_long();
    result = new UMH.GenericAlarmClose[$length19];
    for (int $counter20 = 0; $counter20 < $length19; $counter20++) {
      result[$counter20] = UMH.GenericAlarmCloseHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmClose[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter21 = 0;  $counter21 < _vis_value.length; $counter21++) {
      UMH.GenericAlarmCloseHelper.write(_output, _vis_value[$counter21]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmClose[] _vis_value) {
    any.type(UMH.Seq_GLIDEAlarmCloseHelper.type());
    any.insert_Streamable(new UMH.Seq_GLIDEAlarmCloseHolder(_vis_value));
  }

  public static UMH.GenericAlarmClose[] extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmClose[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_GLIDEAlarmCloseHolder _vis_holder = new UMH.Seq_GLIDEAlarmCloseHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_GLIDEAlarmCloseHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.GLIDEAlarmCloseHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_GLIDEAlarmClose", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_GLIDEAlarmClose:1.0";
  }
}
