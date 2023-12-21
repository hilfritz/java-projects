package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserProfileConfigStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IWUserProfileConfigStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IWUserProfileConfigStruct&gt IWUserProfileConfigStructSeq;
 * </pre>
 */
public final class IWUserProfileConfigStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IWUserProfileConfigStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IWUserProfileConfigStruct[] result;
    final int $length11 = _input.read_long();
    if($length11 != 0) {
    result = new itransport.IWUserProfileConfigStruct[$length11];
    for (int $counter12 = 0; $counter12 < $length11; $counter12++) {
    result[$counter12] = itransport.IWUserProfileConfigStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IWUserProfileConfigStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IWUserProfileConfigStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter13 = 0;  $counter13 < _vis_value.length; $counter13++) {
    if (_vis_value[$counter13] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IWUserProfileConfigStructHelper.write(_output, _vis_value[$counter13]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IWUserProfileConfigStruct[] _vis_value) {
    any.type(itransport.IWUserProfileConfigStructSeqHelper.type());
    any.insert_Streamable(new itransport.IWUserProfileConfigStructSeqHolder(_vis_value));
  }

  public static itransport.IWUserProfileConfigStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IWUserProfileConfigStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IWUserProfileConfigStructSeqHolder _vis_holder = new itransport.IWUserProfileConfigStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IWUserProfileConfigStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IWUserProfileConfigStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IWUserProfileConfigStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IWUserProfileConfigStructSeq:1.0";
  }
  public final static itransport.IWUserProfileConfigStruct[] EMPTY_LIST = {};
}
