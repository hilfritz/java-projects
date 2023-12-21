package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ITPT_WO_List
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ITPT_WO_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_ITPT_WO&gt UMH_ITPT_WO_List;
 * </pre>
 */
public final class UMH_ITPT_WO_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_ITPT_WO[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_ITPT_WO[] result;
    final int $length12 = _input.read_long();
    if($length12 != 0) {
    result = new itransport.UMH_ITPT_WO[$length12];
    for (int $counter13 = 0; $counter13 < $length12; $counter13++) {
    result[$counter13] = itransport.UMH_ITPT_WOHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_ITPT_WO_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_ITPT_WO[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter14 = 0;  $counter14 < _vis_value.length; $counter14++) {
    if (_vis_value[$counter14] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_ITPT_WOHelper.write(_output, _vis_value[$counter14]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_ITPT_WO[] _vis_value) {
    any.type(itransport.UMH_ITPT_WO_ListHelper.type());
    any.insert_Streamable(new itransport.UMH_ITPT_WO_ListHolder(_vis_value));
  }

  public static itransport.UMH_ITPT_WO[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_ITPT_WO[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_ITPT_WO_ListHolder _vis_holder = new itransport.UMH_ITPT_WO_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_ITPT_WO_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_ITPT_WOHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_ITPT_WO_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_ITPT_WO_List:1.0";
  }
  public final static itransport.UMH_ITPT_WO[] EMPTY_LIST = {};
}
