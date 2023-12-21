package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_AckStatus_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Equip_AckStatus_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Equip_AckStatus&gt Equip_AckStatus_Seq;
 * </pre>
 */
public final class Equip_AckStatus_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Equip_AckStatus[] value;

public Equip_AckStatus_SeqHolder () {
}

public Equip_AckStatus_SeqHolder (final itransport.Equip_AckStatus[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Equip_AckStatus_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Equip_AckStatus_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Equip_AckStatus_SeqHelper.type();
}
}
