package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSSend&gt Seq_SMSSend;
 * </pre>
 */
public final class Seq_SMSSendHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.SMSSend[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.SMSSend[] result;
    final int $length49 = _input.read_long();
    result = new UMH.SMSSend[$length49];
    for (int $counter50 = 0; $counter50 < $length49; $counter50++) {
      result[$counter50] = UMH.SMSSendHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.SMSSend[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter51 = 0;  $counter51 < _vis_value.length; $counter51++) {
      UMH.SMSSendHelper.write(_output, _vis_value[$counter51]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.SMSSend[] _vis_value) {
    any.type(UMH.Seq_SMSSendHelper.type());
    any.insert_Streamable(new UMH.Seq_SMSSendHolder(_vis_value));
  }

  public static UMH.SMSSend[] extract (final org.omg.CORBA.Any any) {
    UMH.SMSSend[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_SMSSendHolder _vis_holder = new UMH.Seq_SMSSendHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_SMSSendHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.SMSSendHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_SMSSend", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_SMSSend:1.0";
  }
}
