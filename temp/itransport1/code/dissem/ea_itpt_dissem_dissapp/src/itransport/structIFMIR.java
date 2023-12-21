// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:25 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   structIFMIR.java

package itransport;

import org.omg.CORBA.portable.IDLEntity;

public final class structIFMIR
    implements IDLEntity
{

    public int id;
    public byte type;
    public long sdt_date;
    public long edt_date;
    public byte dir;
    public String road_name;
    public float up_point;
    public float dn_point;
    public int up_node_id;
    public int dn_node_id;
    public int up_site_id;
    public int dn_site_id;
    public byte loc_type;
    public byte loc_code;
    public String loc_detail;
    public byte veri_state;
    public String lane_blockage;
    public int cause;
    public boolean congt_status;
    public long congt_sdt_date;
    public long congt_edt_date;
    public float q_end_point;
    public long time_of_removal;
    public byte type_detail;

    public structIFMIR()
    {
        road_name = "";
        loc_detail = "";
        lane_blockage = "";
    }

    public structIFMIR(int id, byte type, long sdt_date, long edt_date, byte dir, 
            String road_name, float up_point, float dn_point, int up_node_id, int dn_node_id, int up_site_id, int dn_site_id, 
            byte loc_type, byte loc_code, String loc_detail, byte veri_state, String lane_blockage, int cause, boolean congt_status, 
            long congt_sdt_date, long congt_edt_date, float q_end_point, long time_of_removal, 
            byte type_detail)
    {
        this.id = id;
        this.type = type;
        this.sdt_date = sdt_date;
        this.edt_date = edt_date;
        this.dir = dir;
        this.road_name = road_name;
        this.up_point = up_point;
        this.dn_point = dn_point;
        this.up_node_id = up_node_id;
        this.dn_node_id = dn_node_id;
        this.up_site_id = up_site_id;
        this.dn_site_id = dn_site_id;
        this.loc_type = loc_type;
        this.loc_code = loc_code;
        this.loc_detail = loc_detail;
        this.veri_state = veri_state;
        this.lane_blockage = lane_blockage;
        this.cause = cause;
        this.congt_status = congt_status;
        this.congt_sdt_date = congt_sdt_date;
        this.congt_edt_date = congt_edt_date;
        this.q_end_point = q_end_point;
        this.time_of_removal = time_of_removal;
        this.type_detail = type_detail;
    }

    public String toString()
    {
        StringBuffer _ret = new StringBuffer("struct itransport.structIFMIR {");
        _ret.append("\n");
        _ret.append("int id=");
        _ret.append(id);
        _ret.append(",\n");
        _ret.append("byte type=");
        _ret.append(type);
        _ret.append(",\n");
        _ret.append("long sdt_date=");
        _ret.append(sdt_date);
        _ret.append(",\n");
        _ret.append("long edt_date=");
        _ret.append(edt_date);
        _ret.append(",\n");
        _ret.append("byte dir=");
        _ret.append(dir);
        _ret.append(",\n");
        _ret.append("java.lang.String road_name=");
        _ret.append(road_name == null ? null : String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf('"')))).append(road_name).append('"'))));
        _ret.append(",\n");
        _ret.append("float up_point=");
        _ret.append(up_point);
        _ret.append(",\n");
        _ret.append("float dn_point=");
        _ret.append(dn_point);
        _ret.append(",\n");
        _ret.append("int up_node_id=");
        _ret.append(up_node_id);
        _ret.append(",\n");
        _ret.append("int dn_node_id=");
        _ret.append(dn_node_id);
        _ret.append(",\n");
        _ret.append("int up_site_id=");
        _ret.append(up_site_id);
        _ret.append(",\n");
        _ret.append("int dn_site_id=");
        _ret.append(dn_site_id);
        _ret.append(",\n");
        _ret.append("byte loc_type=");
        _ret.append(loc_type);
        _ret.append(",\n");
        _ret.append("byte loc_code=");
        _ret.append(loc_code);
        _ret.append(",\n");
        _ret.append("java.lang.String loc_detail=");
        _ret.append(loc_detail == null ? null : String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf('"')))).append(loc_detail).append('"'))));
        _ret.append(",\n");
        _ret.append("byte veri_state=");
        _ret.append(veri_state);
        _ret.append(",\n");
        _ret.append("java.lang.String lane_blockage=");
        _ret.append(lane_blockage == null ? null : String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf('"')))).append(lane_blockage).append('"'))));
        _ret.append(",\n");
        _ret.append("int cause=");
        _ret.append(cause);
        _ret.append(",\n");
        _ret.append("boolean congt_status=");
        _ret.append(congt_status);
        _ret.append(",\n");
        _ret.append("long congt_sdt_date=");
        _ret.append(congt_sdt_date);
        _ret.append(",\n");
        _ret.append("long congt_edt_date=");
        _ret.append(congt_edt_date);
        _ret.append(",\n");
        _ret.append("float q_end_point=");
        _ret.append(q_end_point);
        _ret.append(",\n");
        _ret.append("long time_of_removal=");
        _ret.append(time_of_removal);
        _ret.append(",\n");
        _ret.append("byte type_detail=");
        _ret.append(type_detail);
        _ret.append("\n");
        _ret.append("}");
        return _ret.toString();
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null)
            return false;
        if(o instanceof structIFMIR)
        {
            structIFMIR obj = (structIFMIR)o;
            boolean res = true;
            res = id == obj.id;
            if(res)
            {
                res = type == obj.type;
                if(res)
                {
                    res = sdt_date == obj.sdt_date;
                    if(res)
                    {
                        res = edt_date == obj.edt_date;
                        if(res)
                        {
                            res = dir == obj.dir;
                            if(res)
                            {
                                res = road_name == obj.road_name || road_name != null && obj.road_name != null && road_name.equals(obj.road_name);
                                if(res)
                                {
                                    res = up_point == obj.up_point;
                                    if(res)
                                    {
                                        res = dn_point == obj.dn_point;
                                        if(res)
                                        {
                                            res = up_node_id == obj.up_node_id;
                                            if(res)
                                            {
                                                res = dn_node_id == obj.dn_node_id;
                                                if(res)
                                                {
                                                    res = up_site_id == obj.up_site_id;
                                                    if(res)
                                                    {
                                                        res = dn_site_id == obj.dn_site_id;
                                                        if(res)
                                                        {
                                                            res = loc_type == obj.loc_type;
                                                            if(res)
                                                            {
                                                                res = loc_code == obj.loc_code;
                                                                if(res)
                                                                {
                                                                    res = loc_detail == obj.loc_detail || loc_detail != null && obj.loc_detail != null && loc_detail.equals(obj.loc_detail);
                                                                    if(res)
                                                                    {
                                                                        res = veri_state == obj.veri_state;
                                                                        if(res)
                                                                        {
                                                                            res = lane_blockage == obj.lane_blockage || lane_blockage != null && obj.lane_blockage != null && lane_blockage.equals(obj.lane_blockage);
                                                                            if(res)
                                                                            {
                                                                                res = cause == obj.cause;
                                                                                if(res)
                                                                                {
                                                                                    res = congt_status == obj.congt_status;
                                                                                    if(res)
                                                                                    {
                                                                                        res = congt_sdt_date == obj.congt_sdt_date;
                                                                                        if(res)
                                                                                        {
                                                                                            res = congt_edt_date == obj.congt_edt_date;
                                                                                            if(res)
                                                                                            {
                                                                                                res = q_end_point == obj.q_end_point;
                                                                                                if(res)
                                                                                                {
                                                                                                    res = time_of_removal == obj.time_of_removal;
                                                                                                    if(res)
                                                                                                        res = type_detail == obj.type_detail;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return res;
        } else
        {
            return false;
        }
    }
}