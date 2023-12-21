package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkSAVStruct
 * <li> <b>Repository Id</b> IDL:itransport/LinkSAVStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LinkSAVStruct {
  ...
};
 * </pre>
 */
public final class LinkSAVStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LinkSAVStruct value;

public LinkSAVStructHolder () {
}

public LinkSAVStructHolder (final itransport.LinkSAVStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LinkSAVStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LinkSAVStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LinkSAVStructHelper.type();
}
}
