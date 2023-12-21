package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_AlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_AlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.AlarmOpen&gt Seq_AlarmOpen;
 * </pre>
 */
public final class Seq_AlarmOpenHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmOpen[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmOpen[] result;
    final int $length34 = _input.read_long();
    result = new UMH.GenericAlarmOpen[$length34];
    for (int $counter35 = 0; $counter35 < $length34; $counter35++) {
      result[$counter35] = UMH.GenericAlarmOpenHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmOpen[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter36 = 0;  $counter36 < _vis_value.length; $counter36++) {
      UMH.GenericAlarmOpenHelper.write(_output, _vis_value[$counter36]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmOpen[] _vis_value) {
    any.type(UMH.Seq_AlarmOpenHelper.type());
    any.insert_Streamable(new UMH.Seq_AlarmOpenHolder(_vis_value));
  }

  public static UMH.GenericAlarmOpen[] extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmOpen[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_AlarmOpenHolder _vis_holder = new UMH.Seq_AlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_AlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.AlarmOpenHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_AlarmOpen", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_AlarmOpen:1.0";
  }
}
