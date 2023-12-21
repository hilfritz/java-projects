package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DimLvl
 * <li> <b>Repository Id</b> IDL:itransport/DimLvl:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DimLvl {
  ...
};
 * </pre>
 */
public final class DimLvlHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DimLvl value;

public DimLvlHolder () {
}

public DimLvlHolder (final itransport.DimLvl _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DimLvlHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DimLvlHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DimLvlHelper.type();
}
}
