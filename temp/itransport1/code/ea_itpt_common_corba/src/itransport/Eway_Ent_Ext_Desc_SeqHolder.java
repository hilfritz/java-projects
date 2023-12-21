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
public final class Eway_Ent_Ext_Desc_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Eway_Ent_Ext_Desc[] value;

public Eway_Ent_Ext_Desc_SeqHolder () {
}

public Eway_Ent_Ext_Desc_SeqHolder (final itransport.Eway_Ent_Ext_Desc[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Eway_Ent_Ext_Desc_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Eway_Ent_Ext_Desc_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Eway_Ent_Ext_Desc_SeqHelper.type();
}
}
