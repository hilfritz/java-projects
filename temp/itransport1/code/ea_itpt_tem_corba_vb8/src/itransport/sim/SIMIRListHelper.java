package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::SIMIRList
 * <li> <b>Repository Id</b> IDL:itransport/sim/SIMIRList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structSIMIR&gt SIMIRList;
 * </pre>
 */
public final class SIMIRListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structSIMIR[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structSIMIR[] result;
    final int $length0 = _input.read_long();
    if($length0 != 0) {
    result = new itransport.structSIMIR[$length0];
    for (int $counter1 = 0; $counter1 < $length0; $counter1++) {
    result[$counter1] = itransport.structSIMIRHelper.read(_input);
    }
    }
    else {
    result = itransport.sim.SIMIRListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structSIMIR[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter2 = 0;  $counter2 < _vis_value.length; $counter2++) {
    if (_vis_value[$counter2] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structSIMIRHelper.write(_output, _vis_value[$counter2]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structSIMIR[] _vis_value) {
    any.type(itransport.sim.SIMIRListHelper.type());
    any.insert_Streamable(new itransport.sim.SIMIRListHolder(_vis_value));
  }

  public static itransport.structSIMIR[] extract (final org.omg.CORBA.Any any) {
    itransport.structSIMIR[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sim.SIMIRListHolder _vis_holder = new itransport.sim.SIMIRListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.sim.SIMIRListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structSIMIRHelper.type());
          _type = _orb().create_alias_tc(id(), "SIMIRList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sim/SIMIRList:1.0";
  }
  public final static itransport.structSIMIR[] EMPTY_LIST = {};
}
