package itransport.tim.dem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_demIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::dem::corba::TEM_DEM
 * <li> <b>Repository Id</b> IDL:itransport/tim/dem/corba/TEM_DEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_DEM {
  ...
};
 * </pre>
 */
public final class TEM_DEMHolder implements org.omg.CORBA.portable.Streamable {
public itransport.tim.dem.corba.TEM_DEM value;

public TEM_DEMHolder () {
}

public TEM_DEMHolder (final itransport.tim.dem.corba.TEM_DEM _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.tim.dem.corba.TEM_DEMHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.tim.dem.corba.TEM_DEMHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.tim.dem.corba.TEM_DEMHelper.type();
}
}
