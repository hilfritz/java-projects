package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA2HrNowCastList
 * <li> <b>Repository Id</b> IDL:itransport/NEA2HrNowCastList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA2HrNowCast&gt NEA2HrNowCastList;
 * </pre>
 */
public final class NEA2HrNowCastListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA2HrNowCast[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structNEA2HrNowCast[] result;
    final int $length64 = _input.read_long();
    if($length64 != 0) {
    result = new itransport.structNEA2HrNowCast[$length64];
    for (int $counter65 = 0; $counter65 < $length64; $counter65++) {
    result[$counter65] = itransport.structNEA2HrNowCastHelper.read(_input);
    }
    }
    else {
    result = itransport.NEA2HrNowCastListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA2HrNowCast[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter66 = 0;  $counter66 < _vis_value.length; $counter66++) {
    if (_vis_value[$counter66] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structNEA2HrNowCastHelper.write(_output, _vis_value[$counter66]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA2HrNowCast[] _vis_value) {
    any.type(itransport.NEA2HrNowCastListHelper.type());
    any.insert_Streamable(new itransport.NEA2HrNowCastListHolder(_vis_value));
  }

  public static itransport.structNEA2HrNowCast[] extract (final org.omg.CORBA.Any any) {
    itransport.structNEA2HrNowCast[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.NEA2HrNowCastListHolder _vis_holder = new itransport.NEA2HrNowCastListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.NEA2HrNowCastListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structNEA2HrNowCastHelper.type());
          _type = _orb().create_alias_tc(id(), "NEA2HrNowCastList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/NEA2HrNowCastList:1.0";
  }
  public final static itransport.structNEA2HrNowCast[] EMPTY_LIST = {};
}
