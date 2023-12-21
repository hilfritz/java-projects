package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrOpinionStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrOpinionStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrOpinionStruct {
  ...
};
 * </pre>
 */
public final class IrOpinionStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrOpinionStruct value;

public IrOpinionStructHolder () {
}

public IrOpinionStructHolder (final itransport.IrOpinionStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrOpinionStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrOpinionStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrOpinionStructHelper.type();
}
}
