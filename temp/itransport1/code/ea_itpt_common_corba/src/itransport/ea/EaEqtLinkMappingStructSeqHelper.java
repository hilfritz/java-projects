package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EaEqtLinkMappingStruct&gt EaEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EaEqtLinkMappingStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EaEqtLinkMappingStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.EaEqtLinkMappingStruct[] result;
    final int $length12 = _input.read_long();
    if($length12 != 0) {
    result = new itransport.ea.EaEqtLinkMappingStruct[$length12];
    for (int $counter13 = 0; $counter13 < $length12; $counter13++) {
    result[$counter13] = itransport.ea.EaEqtLinkMappingStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.EaEqtLinkMappingStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EaEqtLinkMappingStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter14 = 0;  $counter14 < _vis_value.length; $counter14++) {
    if (_vis_value[$counter14] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.EaEqtLinkMappingStructHelper.write(_output, _vis_value[$counter14]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EaEqtLinkMappingStruct[] _vis_value) {
    any.type(itransport.ea.EaEqtLinkMappingStructSeqHelper.type());
    any.insert_Streamable(new itransport.ea.EaEqtLinkMappingStructSeqHolder(_vis_value));
  }

  public static itransport.ea.EaEqtLinkMappingStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.EaEqtLinkMappingStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EaEqtLinkMappingStructSeqHolder _vis_holder = new itransport.ea.EaEqtLinkMappingStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.EaEqtLinkMappingStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.EaEqtLinkMappingStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EaEqtLinkMappingStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EaEqtLinkMappingStructSeq:1.0";
  }
  public final static itransport.ea.EaEqtLinkMappingStruct[] EMPTY_LIST = {};
}
