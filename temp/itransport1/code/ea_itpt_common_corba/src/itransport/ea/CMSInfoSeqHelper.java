package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::CMSInfoSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/CMSInfoSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.CMSInfo&gt CMSInfoSeq;
 * </pre>
 */
public final class CMSInfoSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.CMSInfo[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.CMSInfo[] result;
    final int $length27 = _input.read_long();
    if($length27 != 0) {
    result = new itransport.ea.CMSInfo[$length27];
    for (int $counter28 = 0; $counter28 < $length27; $counter28++) {
    result[$counter28] = itransport.ea.CMSInfoHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.CMSInfoSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.CMSInfo[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter29 = 0;  $counter29 < _vis_value.length; $counter29++) {
    if (_vis_value[$counter29] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.CMSInfoHelper.write(_output, _vis_value[$counter29]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.CMSInfo[] _vis_value) {
    any.type(itransport.ea.CMSInfoSeqHelper.type());
    any.insert_Streamable(new itransport.ea.CMSInfoSeqHolder(_vis_value));
  }

  public static itransport.ea.CMSInfo[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.CMSInfo[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.CMSInfoSeqHolder _vis_holder = new itransport.ea.CMSInfoSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.CMSInfoSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.CMSInfoHelper.type());
          _type = _orb().create_alias_tc(id(), "CMSInfoSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/CMSInfoSeq:1.0";
  }
  public final static itransport.ea.CMSInfo[] EMPTY_LIST = {};
}
