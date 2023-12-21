package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Ent_Ext_Desc_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Ent_Ext_Desc_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Eway_Ent_Ext_Desc&gt Eway_Ent_Ext_Desc_Seq;
 * </pre>
 */
public final class Eway_Ent_Ext_Desc_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Eway_Ent_Ext_Desc[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Eway_Ent_Ext_Desc[] result;
    final int $length268 = _input.read_long();
    if($length268 != 0) {
    result = new itransport.Eway_Ent_Ext_Desc[$length268];
    for (int $counter269 = 0; $counter269 < $length268; $counter269++) {
    result[$counter269] = itransport.Eway_Ent_Ext_DescHelper.read(_input);
    }
    }
    else {
    result = itransport.Eway_Ent_Ext_Desc_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Eway_Ent_Ext_Desc[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter270 = 0;  $counter270 < _vis_value.length; $counter270++) {
    if (_vis_value[$counter270] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Eway_Ent_Ext_DescHelper.write(_output, _vis_value[$counter270]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Eway_Ent_Ext_Desc[] _vis_value) {
    any.type(itransport.Eway_Ent_Ext_Desc_SeqHelper.type());
    any.insert_Streamable(new itransport.Eway_Ent_Ext_Desc_SeqHolder(_vis_value));
  }

  public static itransport.Eway_Ent_Ext_Desc[] extract (final org.omg.CORBA.Any any) {
    itransport.Eway_Ent_Ext_Desc[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Eway_Ent_Ext_Desc_SeqHolder _vis_holder = new itransport.Eway_Ent_Ext_Desc_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Eway_Ent_Ext_Desc_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Eway_Ent_Ext_DescHelper.type());
          _type = _orb().create_alias_tc(id(), "Eway_Ent_Ext_Desc_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Eway_Ent_Ext_Desc_Seq:1.0";
  }
  public final static itransport.Eway_Ent_Ext_Desc[] EMPTY_LIST = {};
}
