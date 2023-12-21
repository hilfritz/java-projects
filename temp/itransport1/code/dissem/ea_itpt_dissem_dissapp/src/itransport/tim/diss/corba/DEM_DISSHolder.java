package itransport.tim.diss.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/hzlim/Desktop/Project_Code/itransport1_code/ea_itpt_main/itpt_common_corba/idl/dem_dissIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::diss::corba::DEM_DISS
 * <li> <b>Repository Id</b> IDL:itransport/tim/diss/corba/DEM_DISS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_DISS {
  ...
};
 * </pre>
 */
public final class DEM_DISSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.tim.diss.corba.DEM_DISS value;

public DEM_DISSHolder () {
}

public DEM_DISSHolder (final itransport.tim.diss.corba.DEM_DISS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.tim.diss.corba.DEM_DISSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.tim.diss.corba.DEM_DISSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.tim.diss.corba.DEM_DISSHelper.type();
}
}
