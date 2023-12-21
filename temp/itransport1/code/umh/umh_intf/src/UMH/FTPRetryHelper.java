package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPRetry
 * <li> <b>Repository Id</b> IDL:UMH/FTPRetry:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPRetry {
  ...
};
 * </pre>
 */
public final class FTPRetryHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.FTPRetry read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.FTPRetry _result = new UMH.FTPRetry();
    _result.Filenames = UMH.Seq_StringHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.FTPRetry _vis_value) {
    UMH.Seq_StringHelper.write(_output, _vis_value.Filenames);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.FTPRetry _vis_value) {
    any.insert_Streamable(new UMH.FTPRetryHolder(_vis_value));
  }

  public static UMH.FTPRetry extract (final org.omg.CORBA.Any any) {
    UMH.FTPRetry _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.FTPRetryHolder _vis_holder = new UMH.FTPRetryHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.FTPRetryHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          if (_initializing) {
            return _orb().create_recursive_tc(id());
          }
          _initializing = true;
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[1];
          members[0] = new org.omg.CORBA.StructMember("Filenames", UMH.Seq_StringHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "FTPRetry", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/FTPRetry:1.0";
  }
}
