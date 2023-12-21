package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FCTEquipment_Seq
 * <li> <b>Repository Id</b> IDL:itransport/FCTEquipment_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FCTEquipment&gt FCTEquipment_Seq;
 * </pre>
 */
public final class FCTEquipment_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FCTEquipment[] value;

public FCTEquipment_SeqHolder () {
}

public FCTEquipment_SeqHolder (final itransport.FCTEquipment[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FCTEquipment_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FCTEquipment_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FCTEquipment_SeqHelper.type();
}
}
