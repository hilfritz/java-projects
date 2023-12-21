package itransport.tem.demtem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/dem_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::demtem::corba::DEM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/demtem/corba/DEM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_TEM {
  ...
};
 * </pre>
 */
public final class DEM_TEMHolder implements org.omg.CORBA.portable.Streamable {
public itransport.tem.demtem.corba.DEM_TEM value;

public DEM_TEMHolder () {
}

public DEM_TEMHolder (final itransport.tem.demtem.corba.DEM_TEM _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.tem.demtem.corba.DEM_TEMHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.tem.demtem.corba.DEM_TEMHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.tem.demtem.corba.DEM_TEMHelper.type();
}
}
