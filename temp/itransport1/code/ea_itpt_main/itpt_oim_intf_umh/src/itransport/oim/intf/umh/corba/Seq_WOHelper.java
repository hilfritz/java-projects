package itransport.oim.intf.umh.corba;


/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_WO
 * <li> <b>Repository Id</b> IDL:UMH/Seq_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.WO&gt Seq_WO;
 * </pre>
 */
public final class Seq_WOHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.WO[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.oim.intf.umh.corba.WO[] result;
    final int $length43 = _input.read_long();
    if($length43 != 0) {
    result = new itransport.oim.intf.umh.corba.WO[$length43];
    for (int $counter44 = 0; $counter44 < $length43; $counter44++) {
    result[$counter44] = itransport.oim.intf.umh.corba.WOHelper.read(_input);
    }
    }
    else {
    result = itransport.oim.intf.umh.corba.Seq_WOHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.WO[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter45 = 0;  $counter45 < _vis_value.length; $counter45++) {
    if (_vis_value[$counter45] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.WOHelper.write(_output, _vis_value[$counter45]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.WO[] _vis_value) {
    any.type(itransport.oim.intf.umh.corba.Seq_WOHelper.type());
    any.insert_Streamable(new itransport.oim.intf.umh.corba.Seq_WOHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.WO[] extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.WO[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.Seq_WOHolder _vis_holder = new itransport.oim.intf.umh.corba.Seq_WOHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.oim.intf.umh.corba.Seq_WOHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.oim.intf.umh.corba.WOHelper.type());
          _type = _orb().create_alias_tc(id(), "Seq_WO", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/Seq_WO:1.0";
  }
  public final static itransport.oim.intf.umh.corba.WO[] EMPTY_LIST = {};
}
