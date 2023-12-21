/*
 * COP.java
 *
 * Created on March 24, 2005, 5:24 PM
 */

package ste.umh.app.cop;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.mbo.custapp.*;
import psdi.util.MXException;
import psdi.server.*;
import psdi.util.MXAccessException;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class COP extends CustomMbo implements COPRemote 
{

     	/*
 	 *	COP
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_12 $
 	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/02/07 10:33:07 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: COP.java,v $
 	 *	@Revision History Revision 1.5  2006/02/07 10:33:07  thauhuang
 	 *	@Revision History athau20060207 : added setvalue(pay_id) in add() function
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/06/22 13:40:12  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public COP(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
    }
    
    public MboRemote duplicate()
        throws MXException, RemoteException
    {
        return copy();
    }
    
    protected boolean skipCopyField(MboValueInfo mbovalueinfo)
        throws RemoteException, MXException
    {
        return !mbovalueinfo.getAttributeName().equalsIgnoreCase("SITEID") && !mbovalueinfo.getAttributeName().equalsIgnoreCase("ORGID") && mbovalueinfo.isKey();
    }
    
    public void add() throws MXException, RemoteException
    {
        super.add();
        setValue("JMS_RECVD", "N");        
        setValue("PAY_ID", MXServer.getMXServer().getDate().toString(),11L);
    }
    
    public void modify() throws MXException, RemoteException
    {
        if (isNew() || toBeUpdated())
        {
            setValue("change_by", getUserInfo().getUserName(), 2L);
            setValue("change_date", MXServer.getMXServer().getDate(), 2L);
        }
    }
    
    public void save() throws MXException, RemoteException
    {
        double cost_progress = 0.00;
        if (isNull("cost_progress"))
            cost_progress = 0.00;
        else
            cost_progress = getDouble("cost_progress");
        
        double cost_final = 0.00;
        if (isNull("cost_final"))
            cost_final = 0.00;
        else
            cost_final = getDouble("cost_final");
        
        double total_cost = cost_progress + cost_final;
        setValue("cost_total", total_cost, 11L);
        
//        if (getString("claim_status").equalsIgnoreCase("CLOSED"))
//        {
//            setFieldFlag(allReadOnly, 7L, true);
//        }
        
        super.save();
        
    }
    
    public void init()
        throws MXException
    {
        super.init();
        try
        {
            setFieldFlag(allReadOnly, 7L, isPaymentClosed());
            if (!isPaymentClosed())
                setFieldFlag(nonTLSupervisorReadOnly, 7L, !isTLSupervisor());
        }
        catch (RemoteException re)
        {
            
        }
        catch (MXException me)
        {
            
        }
        
    }
    
    protected boolean isPaymentClosed() throws MXException, RemoteException
    {
        if (getString("claim_status").equalsIgnoreCase("CLOSED"))
            return true;
        else
            return false;
    }
    
    protected boolean isTLSupervisor() throws MXException, RemoteException
    {
        if (getUserInfo().getUserGroup().equalsIgnoreCase("TL_SUPERVISOR"))
            return true;
        else
            return false;
    }
    
//    public void generateAutoKey()
//        throws RemoteException, MXException
//    {
//        System.out.println("ipod mini");
//        if(toBeAdded())
//        {
//            System.out.println("ipod beneran");
//            getMboValue("pay_id").autoKey();
//            System.out.println("ipod beneranku: " + getMboValue("pay_id").getString());
//        } else
//        {
//            Object aobj[] = {
//                getName()
//            };
//            throw new MXAccessException("access", "CantGenAutoKey", aobj);
//        }
//    }
    
    private static final String nonTLSupervisorReadOnly[] = { "VERIFY_BY", "VERIFY_DATE", "RMK_VERIFY", "CLAIM_STATUS" };
    
    private static final String allReadOnly[] = 
    { "WONUM", "CCS_WONUM", "CHANGE_BY", "CHANGE_DATE", "JMS_RECVD", "JMS_RECVD_DT", "JMS_REV_NUM", "JMS_APPR", "RMK_JMS", "COP_NUM_PROGRESS", "COP_NUM_FINAL",
    "DESCRIPTION", "COST_PROGRESS", "COST_FINAL", "COST_TOTAL", "COST_TOTAL", "VERIFY_BY", "VERIFY_DATE", "RMK_VERIFY", "CLAIM_STATUS" };
    
}