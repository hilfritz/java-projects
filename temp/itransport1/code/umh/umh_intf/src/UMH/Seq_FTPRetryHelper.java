package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_FTPRetry
 * <li> <b>Repository Id</b> IDL:UMH/Seq_FTPRetry:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.FTPRetry&gt Seq_FTPRetry;
 * </pre>
 */
public final class Seq_FTPRetryHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.FTPRetry[] read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.FTPRetry[] result;
    final int $length46 = _input.read_long();
    result = new UMH.FTPRetry[$length46];
    for (int $counter47 = 0; $counter47 < $length46; $counter47++) {
      result[$counter47] = UMH.FTPRetryHelper.read(_input);
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.FTPRetry[] _vis_value) {
    _output.write_long(_vis_value.length);
    for (int $counter48 = 0;  $counter48 < _vis_value.length; $counter48++) {
      UMH.FTPRetryHelper.write(_output, _vis_value[$counter48]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.FTPRetry[] _vis_value) {
    any.type(UMH.Seq_FTPRetryHelper.type());
    any.insert_Streamable(new UMH.Seq_FTPRetryHolder(_vis_value));
  }

  public static UMH.FTPRetry[] extract (final org.omg.CORBA.Any any) {
    UMH.FTPRetry[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.Seq_FTPRetryHolder _vis_holder = new UMH.Seq_FTPRetryHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = UMH.Seq_FTPRetryHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, UMH.FTPRetryHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_FTPRetry", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_FTPRetry:1.0";
  }
}
