package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemUser
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemUser:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DissemUser {
  ...
};
 * </pre>
 */
public final class DissemUserHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sysaw.corba.DissemUser value;

public DissemUserHolder () {
}

public DissemUserHolder (final itransport.sysaw.corba.DissemUser _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sysaw.corba.DissemUserHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sysaw.corba.DissemUserHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sysaw.corba.DissemUserHelper.type();
}
}
