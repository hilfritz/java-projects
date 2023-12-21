package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/RP147/Code/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::PubCCTVInfoList
 * <li> <b>Repository Id</b> IDL:itransport/PubCCTVInfoList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structPubCCTVInfo&gt PubCCTVInfoList;
 * </pre>
 */
public final class PubCCTVInfoListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structPubCCTVInfo[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structPubCCTVInfo[] result;
    final int $length73 = _input.read_long();
    if($length73 != 0) {
    result = new itransport.structPubCCTVInfo[$length73];
    for (int $counter74 = 0; $counter74 < $length73; $counter74++) {
    result[$counter74] = itransport.structPubCCTVInfoHelper.read(_input);
    }
    }
    else {
    result = itransport.PubCCTVInfoListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structPubCCTVInfo[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter75 = 0;  $counter75 < _vis_value.length; $counter75++) {
    if (_vis_value[$counter75] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structPubCCTVInfoHelper.write(_output, _vis_value[$counter75]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structPubCCTVInfo[] _vis_value) {
    any.type(itransport.PubCCTVInfoListHelper.type());
    any.insert_Streamable(new itransport.PubCCTVInfoListHolder(_vis_value));
  }

  public static itransport.structPubCCTVInfo[] extract (final org.omg.CORBA.Any any) {
    itransport.structPubCCTVInfo[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PubCCTVInfoListHolder _vis_holder = new itransport.PubCCTVInfoListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PubCCTVInfoListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structPubCCTVInfoHelper.type());
          _type = _orb().create_alias_tc(id(), "PubCCTVInfoList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PubCCTVInfoList:1.0";
  }
  public final static itransport.structPubCCTVInfo[] EMPTY_LIST = {};
}
