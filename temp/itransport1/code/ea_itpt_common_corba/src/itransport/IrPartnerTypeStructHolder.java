package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPartnerTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrPartnerTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrPartnerTypeStruct {
  ...
};
 * </pre>
 */
public final class IrPartnerTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrPartnerTypeStruct value;

public IrPartnerTypeStructHolder () {
}

public IrPartnerTypeStructHolder (final itransport.IrPartnerTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrPartnerTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrPartnerTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrPartnerTypeStructHelper.type();
}
}
