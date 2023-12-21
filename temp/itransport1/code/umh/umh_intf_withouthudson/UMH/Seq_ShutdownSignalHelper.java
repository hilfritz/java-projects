package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/Seq_ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.ShutdownSignal&gt Seq_ShutdownSignal;
 * </pre>
 */
public final class Seq_ShutdownSignalHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.ShutdownSignal[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.ShutdownSignal[] result;
    final int $length28 = _input.read_long();
    result = new UMH.ShutdownSignal[$length28];
    for (int $counter29 = 0; $counter29 < $length28; $counter29++) {
      result[$counter29] = UMH.ShutdownSignalHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.ShutdownSignal[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter30 = 0;  $counter30 < _vis_value.length; $counter30++) {
      UMH.ShutdownSignalHelper.write(_output, _vis_value[$counter30]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.ShutdownSignal[] _vis_value) {
    any.type(UMH.Seq_ShutdownSignalHelper.type());
    any.insert_Streamable(new UMH.Seq_ShutdownSignalHolder(_vis_value));
  }

  public static UMH.ShutdownSignal[] extract (final org.omg.CORBA.Any any) {
    UMH.ShutdownSignal[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_ShutdownSignalHolder _vis_holder = new UMH.Seq_ShutdownSignalHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_ShutdownSignalHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.ShutdownSignalHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_ShutdownSignal", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_ShutdownSignal:1.0";
  }
}
