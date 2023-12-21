package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EqptStatus&gt Seq_EqptStatus;
 * </pre>
 */
public final class Seq_EqptStatusHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.EqptStatus[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.EqptStatus[] result;
    final int $length31 = _input.read_long();
    result = new UMH.EqptStatus[$length31];
    for (int $counter32 = 0; $counter32 < $length31; $counter32++) {
      result[$counter32] = UMH.EqptStatusHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.EqptStatus[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter33 = 0;  $counter33 < _vis_value.length; $counter33++) {
      UMH.EqptStatusHelper.write(_output, _vis_value[$counter33]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.EqptStatus[] _vis_value) {
    any.type(UMH.Seq_EqptStatusHelper.type());
    any.insert_Streamable(new UMH.Seq_EqptStatusHolder(_vis_value));
  }

  public static UMH.EqptStatus[] extract (final org.omg.CORBA.Any any) {
    UMH.EqptStatus[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_EqptStatusHolder _vis_holder = new UMH.Seq_EqptStatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_EqptStatusHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.EqptStatusHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_EqptStatus", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_EqptStatus:1.0";
  }
}
