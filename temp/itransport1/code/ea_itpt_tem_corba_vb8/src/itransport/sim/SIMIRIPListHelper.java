package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::SIMIRIPList
 * <li> <b>Repository Id</b> IDL:itransport/sim/SIMIRIPList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sim.structSIMIRIP&gt SIMIRIPList;
 * </pre>
 */
public final class SIMIRIPListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sim.structSIMIRIP[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.sim.structSIMIRIP[] result;
    final int $length5 = _input.read_long();
    if($length5 != 0) {
    result = new itransport.sim.structSIMIRIP[$length5];
    for (int $counter6 = 0; $counter6 < $length5; $counter6++) {
    result[$counter6] = itransport.sim.structSIMIRIPHelper.read(_input);
    }
    }
    else {
    result = itransport.sim.SIMIRIPListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sim.structSIMIRIP[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter7 = 0;  $counter7 < _vis_value.length; $counter7++) {
    if (_vis_value[$counter7] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.sim.structSIMIRIPHelper.write(_output, _vis_value[$counter7]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sim.structSIMIRIP[] _vis_value) {
    any.type(itransport.sim.SIMIRIPListHelper.type());
    any.insert_Streamable(new itransport.sim.SIMIRIPListHolder(_vis_value));
  }

  public static itransport.sim.structSIMIRIP[] extract (final org.omg.CORBA.Any any) {
    itransport.sim.structSIMIRIP[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sim.SIMIRIPListHolder _vis_holder = new itransport.sim.SIMIRIPListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.sim.SIMIRIPListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.sim.structSIMIRIPHelper.type());
          _type = _orb().create_alias_tc(id(), "SIMIRIPList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sim/SIMIRIPList:1.0";
  }
  public final static itransport.sim.structSIMIRIP[] EMPTY_LIST = {};
}
