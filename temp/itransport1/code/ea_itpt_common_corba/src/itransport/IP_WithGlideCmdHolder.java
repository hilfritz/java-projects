package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_WithGlideCmd
 * <li> <b>Repository Id</b> IDL:itransport/IP_WithGlideCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_WithGlideCmd {
  ...
};
 * </pre>
 */
public final class IP_WithGlideCmdHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IP_WithGlideCmd value;

public IP_WithGlideCmdHolder () {
}

public IP_WithGlideCmdHolder (final itransport.IP_WithGlideCmd _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IP_WithGlideCmdHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IP_WithGlideCmdHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IP_WithGlideCmdHelper.type();
}
}
