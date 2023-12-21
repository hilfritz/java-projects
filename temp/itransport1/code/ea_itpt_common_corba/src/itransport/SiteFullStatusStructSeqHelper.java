package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFullStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteFullStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteFullStatusStruct&gt SiteFullStatusStructSeq;
 * </pre>
 */
public final class SiteFullStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteFullStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteFullStatusStruct[] result;
    final int $length71 = _input.read_long();
    if($length71 != 0) {
    result = new itransport.SiteFullStatusStruct[$length71];
    for (int $counter72 = 0; $counter72 < $length71; $counter72++) {
    result[$counter72] = itransport.SiteFullStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteFullStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteFullStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter73 = 0;  $counter73 < _vis_value.length; $counter73++) {
    if (_vis_value[$counter73] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteFullStatusStructHelper.write(_output, _vis_value[$counter73]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteFullStatusStruct[] _vis_value) {
    any.type(itransport.SiteFullStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteFullStatusStructSeqHolder(_vis_value));
  }

  public static itransport.SiteFullStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteFullStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteFullStatusStructSeqHolder _vis_holder = new itransport.SiteFullStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteFullStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteFullStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteFullStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteFullStatusStructSeq:1.0";
  }
  public final static itransport.SiteFullStatusStruct[] EMPTY_LIST = {};
}
