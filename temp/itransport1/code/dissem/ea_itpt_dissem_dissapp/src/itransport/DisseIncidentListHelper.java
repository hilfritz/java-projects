package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::DisseIncidentList
 * <li> <b>Repository Id</b> IDL:itransport/DisseIncidentList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structDisseIncident&gt DisseIncidentList;
 * </pre>
 */
public final class DisseIncidentListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structDisseIncident[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structDisseIncident[] result;
    final int $length34 = _input.read_long();
    if($length34 != 0) {
    result = new itransport.structDisseIncident[$length34];
    for (int $counter35 = 0; $counter35 < $length34; $counter35++) {
    result[$counter35] = itransport.structDisseIncidentHelper.read(_input);
    }
    }
    else {
    result = itransport.DisseIncidentListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structDisseIncident[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter36 = 0;  $counter36 < _vis_value.length; $counter36++) {
    if (_vis_value[$counter36] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structDisseIncidentHelper.write(_output, _vis_value[$counter36]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structDisseIncident[] _vis_value) {
    any.type(itransport.DisseIncidentListHelper.type());
    any.insert_Streamable(new itransport.DisseIncidentListHolder(_vis_value));
  }

  public static itransport.structDisseIncident[] extract (final org.omg.CORBA.Any any) {
    itransport.structDisseIncident[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.DisseIncidentListHolder _vis_holder = new itransport.DisseIncidentListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.DisseIncidentListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structDisseIncidentHelper.type());
          _type = _orb().create_alias_tc(id(), "DisseIncidentList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/DisseIncidentList:1.0";
  }
  public final static itransport.structDisseIncident[] EMPTY_LIST = {};
}
