package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmOpen&gt Seq_GLIDEAlarmOpen;
 * </pre>
 */
public final class Seq_GLIDEAlarmOpenHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmOpen[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmOpen[] result;
    final int $length16 = _input.read_long();
    result = new UMH.GenericAlarmOpen[$length16];
    for (int $counter17 = 0; $counter17 < $length16; $counter17++) {
      result[$counter17] = UMH.GenericAlarmOpenHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmOpen[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter18 = 0;  $counter18 < _vis_value.length; $counter18++) {
      UMH.GenericAlarmOpenHelper.write(_output, _vis_value[$counter18]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmOpen[] _vis_value) {
    any.type(UMH.Seq_GLIDEAlarmOpenHelper.type());
    any.insert_Streamable(new UMH.Seq_GLIDEAlarmOpenHolder(_vis_value));
  }

  public static UMH.GenericAlarmOpen[] extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmOpen[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_GLIDEAlarmOpenHolder _vis_holder = new UMH.Seq_GLIDEAlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_GLIDEAlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.GLIDEAlarmOpenHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_GLIDEAlarmOpen", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_GLIDEAlarmOpen:1.0";
  }
}
