package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STEquipment_Seq
 * <li> <b>Repository Id</b> IDL:itransport/STEquipment_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.STEquipment&gt STEquipment_Seq;
 * </pre>
 */
public final class STEquipment_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STEquipment[] value;

public STEquipment_SeqHolder () {
}

public STEquipment_SeqHolder (final itransport.STEquipment[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STEquipment_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STEquipment_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STEquipment_SeqHelper.type();
}
}
