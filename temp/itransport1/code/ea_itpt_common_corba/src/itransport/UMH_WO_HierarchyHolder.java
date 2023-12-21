package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Hierarchy
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Hierarchy:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Hierarchy {
  ...
};
 * </pre>
 */
public final class UMH_WO_HierarchyHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_WO_Hierarchy value;

public UMH_WO_HierarchyHolder () {
}

public UMH_WO_HierarchyHolder (final itransport.UMH_WO_Hierarchy _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_WO_HierarchyHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_WO_HierarchyHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_WO_HierarchyHelper.type();
}
}
