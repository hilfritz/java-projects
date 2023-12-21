package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutStreetStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutStreetStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutStreetStruct&gt SiteLayoutStreetStructSeq;
 * </pre>
 */
public final class SiteLayoutStreetStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutStreetStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteLayoutStreetStruct[] result;
    final int $length125 = _input.read_long();
    if($length125 != 0) {
    result = new itransport.SiteLayoutStreetStruct[$length125];
    for (int $counter126 = 0; $counter126 < $length125; $counter126++) {
    result[$counter126] = itransport.SiteLayoutStreetStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteLayoutStreetStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutStreetStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter127 = 0;  $counter127 < _vis_value.length; $counter127++) {
    if (_vis_value[$counter127] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteLayoutStreetStructHelper.write(_output, _vis_value[$counter127]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutStreetStruct[] _vis_value) {
    any.type(itransport.SiteLayoutStreetStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteLayoutStreetStructSeqHolder(_vis_value));
  }

  public static itransport.SiteLayoutStreetStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutStreetStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutStreetStructSeqHolder _vis_holder = new itransport.SiteLayoutStreetStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteLayoutStreetStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteLayoutStreetStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteLayoutStreetStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutStreetStructSeq:1.0";
  }
  public final static itransport.SiteLayoutStreetStruct[] EMPTY_LIST = {};
}
