package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPEFusedDataList
 * <li> <b>Repository Id</b> IDL:itransport/KPEFusedDataList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structKPEFusedData&gt KPEFusedDataList;
 * </pre>
 */
public final class KPEFusedDataListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structKPEFusedData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structKPEFusedData[] result;
    final int $length33 = _input.read_long();
    if($length33 != 0) {
    result = new itransport.structKPEFusedData[$length33];
    for (int $counter34 = 0; $counter34 < $length33; $counter34++) {
    result[$counter34] = itransport.structKPEFusedDataHelper.read(_input);
    }
    }
    else {
    result = itransport.KPEFusedDataListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structKPEFusedData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter35 = 0;  $counter35 < _vis_value.length; $counter35++) {
    if (_vis_value[$counter35] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structKPEFusedDataHelper.write(_output, _vis_value[$counter35]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structKPEFusedData[] _vis_value) {
    any.type(itransport.KPEFusedDataListHelper.type());
    any.insert_Streamable(new itransport.KPEFusedDataListHolder(_vis_value));
  }

  public static itransport.structKPEFusedData[] extract (final org.omg.CORBA.Any any) {
    itransport.structKPEFusedData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.KPEFusedDataListHolder _vis_holder = new itransport.KPEFusedDataListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.KPEFusedDataListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structKPEFusedDataHelper.type());
          _type = _orb().create_alias_tc(id(), "KPEFusedDataList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/KPEFusedDataList:1.0";
  }
  public final static itransport.structKPEFusedData[] EMPTY_LIST = {};
}
