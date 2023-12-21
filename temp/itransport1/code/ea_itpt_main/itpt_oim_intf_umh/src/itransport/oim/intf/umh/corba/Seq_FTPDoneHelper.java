package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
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

  public static itransport.oim.intf.umh.corba.FTPDone[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.FTPDone[] result;
    final int $length22 = _input.read_long();
    if($length22 != 0) {
    result = new itransport.oim.intf.umh.corba.FTPDone[$length22];
    for (int $counter23 = 0; $counter23 < $length22; $counter23++) {
    result[$counter23] = itransport.oim.intf.umh.corba.FTPDoneHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.FTPDone[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter24 = 0;  $counter24 < _vis_value.length; $counter24++) {
    if (_vis_value[$counter24] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.FTPDoneHelper.write(_output, _vis_value[$counter24]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.FTPDone[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_FTPDoneHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.FTPDone[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.FTPDone[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_FTPDoneHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_FTPDoneHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.FTPDoneHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_FTPDone", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_FTPDone:1.0";
  }
  public final static itransport.oim.intf.umh.corba.FTPDone[] EMPTY_LIST = {};
}
