package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA24HrForeCastList
 * <li> <b>Repository Id</b> IDL:itransport/NEA24HrForeCastList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA24HrForeCast&gt NEA24HrForeCastList;
 * </pre>
 */
public final class NEA24HrForeCastListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA24HrForeCast[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structNEA24HrForeCast[] result;
    final int $length67 = _input.read_long();
    if($length67 != 0) {
    result = new itransport.structNEA24HrForeCast[$length67];
    for (int $counter68 = 0; $counter68 < $length67; $counter68++) {
    result[$counter68] = itransport.structNEA24HrForeCastHelper.read(_input);
    }
    }
    else {
    result = itransport.NEA24HrForeCastListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA24HrForeCast[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter69 = 0;  $counter69 < _vis_value.length; $counter69++) {
    if (_vis_value[$counter69] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structNEA24HrForeCastHelper.write(_output, _vis_value[$counter69]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA24HrForeCast[] _vis_value) {
    any.type(itransport.NEA24HrForeCastListHelper.type());
    any.insert_Streamable(new itransport.NEA24HrForeCastListHolder(_vis_value));
  }

  public static itransport.structNEA24HrForeCast[] extract (final org.omg.CORBA.Any any) {
    itransport.structNEA24HrForeCast[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.NEA24HrForeCastListHolder _vis_holder = new itransport.NEA24HrForeCastListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.NEA24HrForeCastListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structNEA24HrForeCastHelper.type());
          _type = _orb().create_alias_tc(id(), "NEA24HrForeCastList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/NEA24HrForeCastList:1.0";
  }
  public final static itransport.structNEA24HrForeCast[] EMPTY_LIST = {};
}
