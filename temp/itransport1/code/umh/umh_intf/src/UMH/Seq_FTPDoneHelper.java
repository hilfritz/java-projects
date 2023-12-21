package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/Seq_FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.FTPDone&gt Seq_FTPDone;
 * </pre>
 */
public final class Seq_FTPDoneHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.FTPDone[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.FTPDone[] result;
    final int $length22 = _input.read_long();
    result = new UMH.FTPDone[$length22];
    for (int $counter23 = 0; $counter23 < $length22; $counter23++) {
      result[$counter23] = UMH.FTPDoneHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.FTPDone[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter24 = 0;  $counter24 < _vis_value.length; $counter24++) {
      UMH.FTPDoneHelper.write(_output, _vis_value[$counter24]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.FTPDone[] _vis_value) {
    any.type(UMH.Seq_FTPDoneHelper.type());
    any.insert_Streamable(new UMH.Seq_FTPDoneHolder(_vis_value));
  }

  public static UMH.FTPDone[] extract (final org.omg.CORBA.Any any) {
    UMH.FTPDone[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_FTPDoneHolder _vis_holder = new UMH.Seq_FTPDoneHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_FTPDoneHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.FTPDoneHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_FTPDone", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_FTPDone:1.0";
  }
}
