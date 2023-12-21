package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIDTrafficAlertList
 * <li> <b>Repository Id</b> IDL:itransport/AIDTrafficAlertList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structAIDTrafficAlert&gt AIDTrafficAlertList;
 * </pre>
 */
public final class AIDTrafficAlertListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structAIDTrafficAlert[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structAIDTrafficAlert[] result;
    final int $length27 = _input.read_long();
    if($length27 != 0) {
    result = new itransport.structAIDTrafficAlert[$length27];
    for (int $counter28 = 0; $counter28 < $length27; $counter28++) {
    result[$counter28] = itransport.structAIDTrafficAlertHelper.read(_input);
    }
    }
    else {
    result = itransport.AIDTrafficAlertListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structAIDTrafficAlert[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter29 = 0;  $counter29 < _vis_value.length; $counter29++) {
    if (_vis_value[$counter29] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structAIDTrafficAlertHelper.write(_output, _vis_value[$counter29]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structAIDTrafficAlert[] _vis_value) {
    any.type(itransport.AIDTrafficAlertListHelper.type());
    any.insert_Streamable(new itransport.AIDTrafficAlertListHolder(_vis_value));
  }

  public static itransport.structAIDTrafficAlert[] extract (final org.omg.CORBA.Any any) {
    itransport.structAIDTrafficAlert[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.AIDTrafficAlertListHolder _vis_holder = new itransport.AIDTrafficAlertListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.AIDTrafficAlertListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structAIDTrafficAlertHelper.type());
          _type = _orb().create_alias_tc(id(), "AIDTrafficAlertList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/AIDTrafficAlertList:1.0";
  }
  public final static itransport.structAIDTrafficAlert[] EMPTY_LIST = {};
}
