package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrBrkdnTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrBrkdnTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrBrkdnTypeStruct {
  ...
};
 * </pre>
 */
public final class IrBrkdnTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrBrkdnTypeStruct value;

public IrBrkdnTypeStructHolder () {
}

public IrBrkdnTypeStructHolder (final itransport.IrBrkdnTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrBrkdnTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrBrkdnTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrBrkdnTypeStructHelper.type();
}
}
