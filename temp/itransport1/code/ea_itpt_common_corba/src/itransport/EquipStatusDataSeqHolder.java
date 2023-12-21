package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EquipStatusData&gt EquipStatusDataSeq;
 * </pre>
 */
public final class EquipStatusDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EquipStatusData[] value;

public EquipStatusDataSeqHolder () {
}

public EquipStatusDataSeqHolder (final itransport.EquipStatusData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EquipStatusDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EquipStatusDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EquipStatusDataSeqHelper.type();
}
}
