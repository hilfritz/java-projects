package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusCodeValueDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusCodeValueDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EquipStatusCodeValueData&gt EquipStatusCodeValueDataSeq;
 * </pre>
 */
public final class EquipStatusCodeValueDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EquipStatusCodeValueData[] value;

public EquipStatusCodeValueDataSeqHolder () {
}

public EquipStatusCodeValueDataSeqHolder (final itransport.EquipStatusCodeValueData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EquipStatusCodeValueDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EquipStatusCodeValueDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EquipStatusCodeValueDataSeqHelper.type();
}
}
