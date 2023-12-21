package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEAWeatherDataList
 * <li> <b>Repository Id</b> IDL:itransport/NEAWeatherDataList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEAWeatherData&gt NEAWeatherDataList;
 * </pre>
 */
public final class NEAWeatherDataListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEAWeatherData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structNEAWeatherData[] result;
    final int $length58 = _input.read_long();
    if($length58 != 0) {
    result = new itransport.structNEAWeatherData[$length58];
    for (int $counter59 = 0; $counter59 < $length58; $counter59++) {
    result[$counter59] = itransport.structNEAWeatherDataHelper.read(_input);
    }
    }
    else {
    result = itransport.NEAWeatherDataListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEAWeatherData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter60 = 0;  $counter60 < _vis_value.length; $counter60++) {
    if (_vis_value[$counter60] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structNEAWeatherDataHelper.write(_output, _vis_value[$counter60]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEAWeatherData[] _vis_value) {
    any.type(itransport.NEAWeatherDataListHelper.type());
    any.insert_Streamable(new itransport.NEAWeatherDataListHolder(_vis_value));
  }

  public static itransport.structNEAWeatherData[] extract (final org.omg.CORBA.Any any) {
    itransport.structNEAWeatherData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.NEAWeatherDataListHolder _vis_holder = new itransport.NEAWeatherDataListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.NEAWeatherDataListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structNEAWeatherDataHelper.type());
          _type = _orb().create_alias_tc(id(), "NEAWeatherDataList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/NEAWeatherDataList:1.0";
  }
  public final static itransport.structNEAWeatherData[] EMPTY_LIST = {};
}
