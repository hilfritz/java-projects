package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA4DaysOutlookList
 * <li> <b>Repository Id</b> IDL:itransport/NEA4DaysOutlookList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA4DaysOutlook&gt NEA4DaysOutlookList;
 * </pre>
 */
public final class NEA4DaysOutlookListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA4DaysOutlook[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structNEA4DaysOutlook[] result;
    final int $length70 = _input.read_long();
    if($length70 != 0) {
    result = new itransport.structNEA4DaysOutlook[$length70];
    for (int $counter71 = 0; $counter71 < $length70; $counter71++) {
    result[$counter71] = itransport.structNEA4DaysOutlookHelper.read(_input);
    }
    }
    else {
    result = itransport.NEA4DaysOutlookListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA4DaysOutlook[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter72 = 0;  $counter72 < _vis_value.length; $counter72++) {
    if (_vis_value[$counter72] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structNEA4DaysOutlookHelper.write(_output, _vis_value[$counter72]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA4DaysOutlook[] _vis_value) {
    any.type(itransport.NEA4DaysOutlookListHelper.type());
    any.insert_Streamable(new itransport.NEA4DaysOutlookListHolder(_vis_value));
  }

  public static itransport.structNEA4DaysOutlook[] extract (final org.omg.CORBA.Any any) {
    itransport.structNEA4DaysOutlook[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.NEA4DaysOutlookListHolder _vis_holder = new itransport.NEA4DaysOutlookListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.NEA4DaysOutlookListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structNEA4DaysOutlookHelper.type());
          _type = _orb().create_alias_tc(id(), "NEA4DaysOutlookList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/NEA4DaysOutlookList:1.0";
  }
  public final static itransport.structNEA4DaysOutlook[] EMPTY_LIST = {};
}
