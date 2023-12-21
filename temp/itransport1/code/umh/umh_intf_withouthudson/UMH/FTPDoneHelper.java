package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPDone {
  ...
};
 * </pre>
 */
public final class FTPDoneHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.FTPDone read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.FTPDone _result = new UMH.FTPDone();
    _result.MsgSentDateTime = _input.read_longlong();
    _result.Filenames = UMH.Seq_StringHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.FTPDone _vis_value) {
    _output.write_longlong((long)_vis_value.MsgSentDateTime);
    UMH.Seq_StringHelper.write(_output, _vis_value.Filenames);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.FTPDone _vis_value) {
    any.insert_Streamable(new UMH.FTPDoneHolder(_vis_value));
  }

  public static UMH.FTPDone extract (final org.omg.CORBA.Any any) {
    UMH.FTPDone _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.FTPDoneHolder _vis_holder = new UMH.FTPDoneHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.FTPDoneHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("MsgSentDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("Filenames", UMH.Seq_StringHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "FTPDone", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/FTPDone:1.0";
  }
}
