package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_Tagging
 * <li> <b>Repository Id</b> IDL:itransport/Equip_Tagging:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_Tagging {
  ...
};
 * </pre>
 */
public final class Equip_TaggingHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Equip_Tagging value;

public Equip_TaggingHolder () {
}

public Equip_TaggingHolder (final itransport.Equip_Tagging _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Equip_TaggingHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Equip_TaggingHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Equip_TaggingHelper.type();
}
}
