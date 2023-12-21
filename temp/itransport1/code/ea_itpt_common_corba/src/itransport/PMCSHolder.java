package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PMCS
 * <li> <b>Repository Id</b> IDL:itransport/PMCS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PMCS {
  ...
};
 * </pre>
 */
public final class PMCSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PMCS value;

public PMCSHolder () {
}

public PMCSHolder (final itransport.PMCS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PMCSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PMCSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PMCSHelper.type();
}
}
