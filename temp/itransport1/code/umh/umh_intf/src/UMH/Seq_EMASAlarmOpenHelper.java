package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EMASAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EMASAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EMASAlarmOpen&gt Seq_EMASAlarmOpen;
 * </pre>
 */
public final class Seq_EMASAlarmOpenHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmOpen[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmOpen[] result;
    final int $length13 = _input.read_long();
    result = new UMH.GenericAlarmOpen[$length13];
    for (int $counter14 = 0; $counter14 < $length13; $counter14++) {
      result[$counter14] = UMH.GenericAlarmOpenHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmOpen[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter15 = 0;  $counter15 < _vis_value.length; $counter15++) {
      UMH.GenericAlarmOpenHelper.write(_output, _vis_value[$counter15]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmOpen[] _vis_value) {
    any.type(UMH.Seq_EMASAlarmOpenHelper.type());
    any.insert_Streamable(new UMH.Seq_EMASAlarmOpenHolder(_vis_value));
  }

  public static UMH.GenericAlarmOpen[] extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmOpen[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_EMASAlarmOpenHolder _vis_holder = new UMH.Seq_EMASAlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_EMASAlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.EMASAlarmOpenHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_EMASAlarmOpen", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_EMASAlarmOpen:1.0";
  }
}
