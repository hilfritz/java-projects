package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVehCateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrVehCateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrVehCateStruct&gt IrVehCateStructSeq;
 * </pre>
 */
public final class IrVehCateStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrVehCateStruct[] value;

public IrVehCateStructSeqHolder () {
}

public IrVehCateStructSeqHolder (final itransport.IrVehCateStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrVehCateStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrVehCateStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrVehCateStructSeqHelper.type();
}
}
