package umh.pda.core;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.Date;
import java.util.Iterator;
import java.util.StringTokenizer;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.Transaction;

//import edu.emory.mathcs.backport.java.util.concurrent.atomic.AtomicBoolean;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.mbo.WFMboRemote;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.workflow.WFActionRemote;
import psdi.workflow.WFActionSetRemote;
import psdi.workflow.WFAssignmentRemote;
import psdi.workflow.WFAssignmentSetRemote;
import psdi.workflow.WFInstanceRemote;
import psdi.workflow.WFNodeRemote;
import psdi.workflow.WFNodeSetRemote;

import umh.common.Configurator;
import umh.common.dao.hibernate.ResultList;
import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;
import umh.constants.EnvConditionType;
import umh.constants.WorkType;
import umh.constants.WorkflowAction;
import umh.constants.WorkorderStatus;
import umh.dao.DaoFactory;
import umh.dao.hibernate.PDAWoChangesDao;
import umh.dao.hibernate.WorkorderDao;
import umh.dao.vo.PDAWoChangesVO;
import umh.parser.WorkflowStatus;
import umh.parser.WorkflowStatus.NextStatus;

public class UMHBatchWorkerThread //extends Thread 
{
	private static Log logger = LogFactory.getLog(UMHBatchWorkerThread.class);

	//private AtomicBoolean actionProcessed = new AtomicBoolean(false);
	private final WorkflowStatus workflowStatus;

	public UMHBatchWorkerThread(final WorkflowStatus workflowStatus)
	{
		super();

		this.workflowStatus = workflowStatus;
	}

	/*public synchronized void run() 
	{
		if (!Thread.interrupted() && !actionProcessed.get()) 
        {
			logger.trace("Running.. = "+ Thread.currentThread().getName());

			//update the Workorder
			syncWorkorder();
			actionProcessed.set(true);
        }
	}*/
	
	public void syncWorkorder()
	{
		// Get current time 
		long start = System.currentTimeMillis(); 

		DaoFactory factory =  DaoFactory.getInstance();
		Transaction tx = null;

		//Get Maximo Session
    	MXSession mxsession = MXSession.getSession();

    	synchronized(mxsession)
	    {
			try
			{
				WorkorderDao workorderDao = factory.getWorkorderDao();
				PDAWoChangesDao pdaWoChangesDao = factory.getPDAWoChangesDao();
	
				Session session = workorderDao.getSession();
				tx = session.beginTransaction();
	
				String pass = "";
				String maximoLoginPassword = Configurator.getString("PTY_BATCH_ENCMAXIMOLOGIN", "");
				if (maximoLoginPassword != null)
				{
					byte abyte0[] = Base64.decodeBase64(maximoLoginPassword.getBytes());
					pass = new String(abyte0, "UTF8");
				}
	
				ResultList resultList = pdaWoChangesDao.findAllByUnsyncRecord(null, null, null, 0, 0);
				if (resultList != null && resultList.getResults() != null )
				{
					for(Iterator itr = resultList.getResults().iterator(); itr.hasNext(); )
					{
						PDAWoChangesVO pdaWoChangesVO = (PDAWoChangesVO) itr.next();
	
						logger.debug("PDA ID = "+pdaWoChangesVO.getId());
	
						boolean error = false;
						String errorMsg = "";
						try
						{
							//Workorder workorder = (Workorder) workorderDao.findById(pdaWoChangesVO.getWoNum(), false);
							//if (workorder != null)
							//{
								logger.debug("Synchronization with Maximo DB - Site["+pdaWoChangesVO.getSiteId()+"]");
	
			                	logger.debug("Worktype = "+pdaWoChangesVO.getWorkType());
	
								//assign the site id
								mxsession.setHost(Configurator.getString("PTY_INT_HOST", ""));
						        mxsession.setUserName(Configurator.getString("PTY_BATCH_INT_USERNAME", ""));
						        mxsession.setPassword(pass);
						        mxsession.setSite(pdaWoChangesVO.getSiteId());
						        mxsession.connect();
						        
						        WOSetRemote wosetremote = (WOSetRemote)mxsession.getMboSet("WORKORDER");
	
						        StringBuffer sqlWhere = new StringBuffer("wonum='" + pdaWoChangesVO.getWoNum().trim() + "'");
						        if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(pdaWoChangesVO.getWorkType()))
						        {
						        	sqlWhere.append("or parent='" + pdaWoChangesVO.getWoNum().trim() + "'");
						        }
					            wosetremote.setWhere(sqlWhere.toString());
	
					            if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(pdaWoChangesVO.getWorkType()))
						        {
					            	wosetremote.setOrderBy("PARENT ASC");
						        }
					            WORemote woremote = null;
	
					            //11L stands for NOACCESSCHECK | NOVALIDATION_AND_NOACTION
					            if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(pdaWoChangesVO.getWorkType()))
						        {
					                for(int i = 0; (woremote = (WORemote)wosetremote.getMbo(i)) != null; i++)          
					                {
							            String initialStatus = woremote.getString("STATUS");
							            String wfid = woremote.getString("WFID");
	
					                	logger.debug("wonum = "+woremote.getString("WONUM"));
								        logger.debug("parent = "+woremote.getString("PARENT"));
								        logger.debug("initialStatus = "+initialStatus);
								        logger.debug("newStatus = "+pdaWoChangesVO.getStatus());
	
						            	//V10 - Set Status
								        //Status change happened upon maximo workflow routing, hence we need to disable this
								        //otherwise it will give you an error
								        if (initialStatus != null && 
									        !initialStatus.equalsIgnoreCase(pdaWoChangesVO.getStatus()))
									    {
								            //woremote.setValue("STATUS", pdaWoChangesVO.getStatus(), 11L);
								            //woremote.setValue("STATUSDATE", pdaWoChangesVO.getStatusDate(), 11L);
							            }
	
						            	//V11 - Arrival date/time
							            woremote.setValue("PDA_INPRG_TM", pdaWoChangesVO.getPdaInprgTm(), 11L);
							            woremote.setValue("MAN_INPRG_TM", pdaWoChangesVO.getPdaInprgTm(), 11L);

							            //Compute response duration
							            Date man_inprg_tm = pdaWoChangesVO.getPdaInprgTm();
							            Date notify_dt = null;
							            try
							            {
							            	notify_dt = DateUtil.toDate(woremote.getString("NOTIFY_DT"), DateUtil.ORACLE_FORMAT);
							            }
							            catch(DateFormatException de)
							            {
							            }

							            if ( man_inprg_tm != null && notify_dt != null )
						                {
						                    long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
						                    double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
						                    woremote.setValue("RESPONSE_DUR", response_dur);
						                }

							            //V12 - 2nd arrival date/time
							            if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
							            {
							            	woremote.setValue("PDA_INPRGSCD_TM", pdaWoChangesVO.getPdaInprgscdTm(), 11L);
							            	woremote.setValue("MAN_FINAL_TM", pdaWoChangesVO.getPdaInprgscdTm(), 11L);
							            }
	
							            logger.debug("failureCode = "+pdaWoChangesVO.getFailureCode());
							            logger.debug("problemCode = "+pdaWoChangesVO.getProblemCode());
							            logger.debug("causeCode = "+pdaWoChangesVO.getTskCausecode());
							            logger.debug("remedyCode = "+pdaWoChangesVO.getTskRemedycode());
	
							            if (!StringUtils.isEmpty(pdaWoChangesVO.getFailureCode()))
							            {
								            //V13 - Actual Failure Class
								            woremote.setValue("FAILURECODE", pdaWoChangesVO.getFailureCode(), 11L);
			
								            //V14 - Actual Problem Code
								            woremote.setValue("PROBLEMCODE", pdaWoChangesVO.getProblemCode(), 11L);
			
								            //V15 - Actual Cause Code
								            woremote.setValue("TSK_CAUSECODE", pdaWoChangesVO.getTskCausecode(), 11L);
			
								            //V16 - Actual Remedy Code
								            woremote.setValue("TSK_REMEDYCODE", pdaWoChangesVO.getTskRemedycode(), 11L);
							            }
		
							            //V17 - Weather Conditions
							            if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
							            {
								            woremote.setValue("WEATHER_COND_DRIZZ", pdaWoChangesVO.getWeatherCondDrizz(), 11L);
								            
								            woremote.setValue("WEATHER_COND_HRAIN", pdaWoChangesVO.getWeatherCondHRain(), 11L);
								            
								            woremote.setValue("WEATHER_COND_LIGHT", pdaWoChangesVO.getWeatherCondLight(), 11L);
								            
								            woremote.setValue("WEATHER_COND_RAIN", pdaWoChangesVO.getWeatherCondRain(), 11L);
								            
								            woremote.setValue("WEATHER_COND_SUNNY", pdaWoChangesVO.getWeatherCondSunny(), 11L);
								            
								            woremote.setValue("WEATHER_COND_THUND", pdaWoChangesVO.getWeatherCondThund(), 11L);
							            }
							            else
							            {
							            	if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondDrizz()))
							            	{
							            		//no environmental condition for drizzling
							            	}
							            	else if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondCloudy()))
							            	{
							            		woremote.setValue("ENV_COND", EnvConditionType.CLOUDY, 11L);
							            	}
							            	else if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondHRain()))
							            	{
							            		woremote.setValue("ENV_COND", EnvConditionType.HEAVY_RAIN, 11L);
							            	}
							            	else if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondRain()))
							            	{
							            		woremote.setValue("ENV_COND", EnvConditionType.RAINY, 11L);
							            	}
							            	else if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondSunny()))
							            	{
							            		woremote.setValue("ENV_COND", EnvConditionType.SUNNY, 11L);
							            	}
							            	else if ("Y".equalsIgnoreCase(pdaWoChangesVO.getWeatherCondThund()))
							            	{
							            		woremote.setValue("ENV_COND", EnvConditionType.THUNDER, 11L);
							            	}						            	
							            }
		
							            //V19 - Actual Job Completion Date/Time
							            woremote.setValue("PDA_JOBDONE_TM", pdaWoChangesVO.getPdaJobdoneTm(), 11L);
							            woremote.setValue("MAN_JOBDONE_TM", pdaWoChangesVO.getPdaJobdoneTm(), 11L);
	
							            //Compute downtime duration
							            Date man_jobdone_tm = pdaWoChangesVO.getPdaJobdoneTm();
							            if ( man_jobdone_tm != null && notify_dt != null )
						                {
							            	long totaldays = man_jobdone_tm.getTime() - notify_dt.getTime(); // miliseconds
						                    double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00 ;
						                    woremote.setValue("DOWN_DUR", total_down_tm);
						                }

							            //V21 - Final Job Completion Date/Time for 2nd Contractor 
							            if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
							            {
							            	woremote.setValue("PDA_JOBDONESCD_TM", pdaWoChangesVO.getPdaJobdonescdTm(), 11L);
								            woremote.setValue("MAN_JBDONE_FNL_TM", pdaWoChangesVO.getPdaJobdonescdTm(), 11L);
							            }
	
							            //V20 - Simcard No 1
							            woremote.setValue("PDA_INPRG_SIMNUM", pdaWoChangesVO.getPdaInprgSimnum(), 11L);
		
							            //V22 - Simcard No 2
							            woremote.setValue("PDA_INPSCD_SIMNUM", pdaWoChangesVO.getPdaInprgscdSimnum(), 11L);
		
							            //V24 - ITSC staff name
										woremote.setValue("MT_VERIFY_NAME", pdaWoChangesVO.getMtVerifyName(), 11L);
		
										//V25 - ITSC verification Date/Time
										woremote.setValue("VER_DT", pdaWoChangesVO.getVerDt(), 11L);
										
										//V26 - Simcard No 3
							            woremote.setValue("PDA_JOBDONE_SIMNUM", pdaWoChangesVO.getPdaJobdoneSimnum(), 11L);
		
							            //V27 - Simcard No 4
							            woremote.setValue("PDA_JOBDONESCD_SIM", pdaWoChangesVO.getPdaJobdonescdSimnum(), 11L);
	
							            //V18 - Remarks 
							            //Modified on 23/12/2010 from RMK to RMK_CT
							            if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
							            {
							            	woremote.setValue("RMK_REMEDY", pdaWoChangesVO.getRmk(), 11L);
							            }
							            else
							            {
							            	woremote.setValue("RMK_CT", pdaWoChangesVO.getRmk(), 11L);
							            }
	
							            //V23 - Contractor Name
							            woremote.setValue("ENGINEER", pdaWoChangesVO.getEngineer(), 11L);
	
							            //Acknowledged time
							            if (WorkorderStatus.APPR.equalsIgnoreCase(initialStatus) && 
							                initialStatus != null && 
							                !initialStatus.equalsIgnoreCase(pdaWoChangesVO.getStatus()))
							            {
							            	woremote.setValue("MAN_ACK_TM", pdaWoChangesVO.getStatusDate(), 11L);
							            	woremote.setValue("PDA_ACK_TM", pdaWoChangesVO.getStatusDate(), 11L);
							            }

							            //If status changed to JOBDONE or FAULTFOUND then need route to maintenace team
							            if (WorkorderStatus.JOBDONE.equalsIgnoreCase(pdaWoChangesVO.getStatus()) || 
							            	WorkorderStatus.FAULTFOUND.equalsIgnoreCase(pdaWoChangesVO.getStatus()))
							            {
							            	woremote.setValue("ROUTE_TO_MTEAM", "Y", 11L);
							            }
	
							            //Save only if workflow id is not empty or status is not changed
							            if (!StringUtils.isEmpty(wfid) ||
							            	initialStatus != null && initialStatus.equalsIgnoreCase(pdaWoChangesVO.getStatus()))
							            {
							            	wosetremote.save();
							            }
	
							            //Route workflow
							            if (initialStatus != null && 
								            !initialStatus.equalsIgnoreCase(pdaWoChangesVO.getStatus()))
								        {
							            	int skipCount = getTotalSkippedWorkflowStatus(pdaWoChangesVO.getSiteId(), initialStatus, pdaWoChangesVO.getStatus());

							            	for(int j = 0; j < skipCount+1; j++)
							            	{
							            		routeWorkflow(woremote, mxsession, pdaWoChangesVO);
							            	}
							            }
					                }
						        }
					            else if (WorkType.PREVENTIVE_MAINTENANCE.equalsIgnoreCase(pdaWoChangesVO.getWorkType()))
						        {
					            	woremote = (WORemote)wosetremote.getMbo(0);
					            	logger.debug("PM woremote = "+ woremote);

					            	logger.debug("wonum = "+woremote.getString("WONUM"));

					            	if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
					            	{
					            		if (pdaWoChangesVO.getPdaInprgTm() != null && pdaWoChangesVO.getPdaJobdoneTm() != null && 
						            			pdaWoChangesVO.getPdaInprgTm().compareTo(pdaWoChangesVO.getPdaJobdoneTm()) <= 0) 
						            	{
					            			//V8 - Actual Service Date/Time 
					            			woremote.setValue("ACT_PM_DT", pdaWoChangesVO.getPdaInprgTm(), 11L);
						            	}
	
							            //V9 - Actual Completion Date/Time  
							            woremote.setValue("ACT_COMP_DT", pdaWoChangesVO.getPdaJobdoneTm(), 11L);
					            	}
					            	else
						            {
					            		if (pdaWoChangesVO.getPdaInprgTm() != null && pdaWoChangesVO.getPdaJobdoneTm() != null && 
					            			pdaWoChangesVO.getPdaInprgTm().compareTo(pdaWoChangesVO.getPdaJobdoneTm()) <= 0) 
					            		{
					            			//V8 - Actual Service Date/Time 
					            			woremote.setValue("ACT_STRT_PM_DT", pdaWoChangesVO.getPdaInprgTm(), 11L);
					            		}

							            //V9 - Actual Completion Date/Time  
							            woremote.setValue("ACT_COMP_PM_DT", pdaWoChangesVO.getPdaJobdoneTm(), 11L);
						            }

					            	//V10 - Defect Found Check
						            woremote.setValue("DEFECT_FOUND", pdaWoChangesVO.getDefectFound(), 11L);

						            //V11 - Defect Found Check
						            woremote.setValue("RMK_CT", pdaWoChangesVO.getDefectFoundRmk(), 11L);

						            //V12 - Reported failure class
						            if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()))
						            {
						            	woremote.setValue("REPT_FAILURECODE", pdaWoChangesVO.getFailureCode(), 11L);
						            }
						            else
						            {
						            	woremote.setValue("FAILURECODE", pdaWoChangesVO.getFailureCode(), 11L);
						            }

						            //Remarks
						            //woremote.setValue("RMK", pdaWoChangesVO.getRmk(), 11L);

									//Contractor Name
						            woremote.setValue("ENGINEER", pdaWoChangesVO.getEngineer(), 11L);

						            //Save
						            wosetremote.save();

						            //Search for parent
						            WOSetRemote wosetremoteParent = (WOSetRemote)mxsession.getMboSet("WORKORDER");
							        StringBuffer sqlWhereParent = new StringBuffer("wonum='" + pdaWoChangesVO.getParent().trim() + "'");
							        wosetremoteParent.setWhere(sqlWhereParent.toString());

							        WORemote woremoteParent = (WORemote)wosetremoteParent.getMbo(0);
							        if (woremoteParent != null)
							        {
							        	if ("TLS".equalsIgnoreCase(pdaWoChangesVO.getSiteId()) &&
							        		"APPR".equalsIgnoreCase(woremoteParent.getString("STATUS")))
							        	{
							        		//V10 - Set Status
							        		//woremoteParent.setValue("STATUS", "INPRG", 11L);
							        		//woremoteParent.setValue("STATUSDATE", pdaWoChangesVO.getStatusDate(), 11L);

							        		//Save
							        		//wosetremoteParent.save();

							        		//most of the sites on PM workorder there is no 'ACK' status
							        		routeWorkflow(woremoteParent, mxsession, pdaWoChangesVO);
							        	}
							        }
						        }

					            if (mxsession.isConnected())
					            {
					            	mxsession.disconnect();
					            }

					            //delay
					            Thread.sleep(0);

								//Update Equipment RFID
								session.createQuery( "UPDATE umh.dao.entity.Equipment SET eqptrfid = :eqptrfid WHERE eqnum = :eqnum" )
								.setString("eqptrfid", pdaWoChangesVO.getEqptrfid())
								.setString("eqnum", pdaWoChangesVO.getEqNum())
								.executeUpdate();

								//Update PDA_WOCHANGES
								session.createQuery( "UPDATE umh.dao.entity.PDAWoChanges SET syncFlag = 'Y', syncDate = sysdate WHERE id = :id" )
								.setLong("id", pdaWoChangesVO.getId().longValue())
								.executeUpdate();

								logger.info("Workorder ["+pdaWoChangesVO.getWoNum()+"] has been update successfully..");
							//}
						}
						catch(ObjectNotFoundException oe)
						{
							error = true;
							logger.info("Workorder ["+ pdaWoChangesVO.getWoNum()+"] cannot be found.");
						}
						catch (MXException e) 
						{
							//String stacktrace = UMHUtil.getStackTrace(e);
							String stacktrace = e.getMessage();
				        	logger.error("Encountered MXException = " + stacktrace);
				        	
				        	error = true;
				        	errorMsg = e.getMessage();
						} 
						catch(HibernateException hex)
						{
							//String stacktrace = UMHUtil.getStackTrace(hex);
							String stacktrace = hex.getMessage();
				        	logger.error("Encountered HibernateException = " + stacktrace);
				        	
				        	error = true;
				        	errorMsg = hex.getMessage();
						}
						catch (InterruptedException e) 
						{
							//String stacktrace = UMHUtil.getStackTrace(e);
							String stacktrace = e.getMessage();
				        	logger.error("Encountered InterruptedException = " + stacktrace);
	
				        	error = true;
				        	errorMsg = stacktrace;
						}

						if (error)
						{
							if (tx != null)
							{
								tx.rollback();
							}
	
							if (mxsession != null)
							{
								if (mxsession.isConnected())
								{
									mxsession.disconnect();
								}
								else
								{
									//continue;
								}
							}

				        	//Try to update PDA_WOCHANGES, if an update failed due to error caused by MAXIMO
							//the error record will not be pick up anymore

							try
							{
								tx = session.beginTransaction();
								session.createQuery( "UPDATE umh.dao.entity.PDAWoChanges SET syncFlag = 'Y', errorMessage = :errorMsg WHERE id = :id" )
								.setLong("id", pdaWoChangesVO.getId().longValue())
								.setString("errorMsg", (errorMsg.length() > 500) ? errorMsg.substring(0, 500) : errorMsg)
								.executeUpdate();
								tx.commit();
							}
							catch(HibernateException hex)
							{
								//String stacktrace = UMHUtil.getStackTrace(hex);
								String stacktrace = hex.getMessage();
					        	logger.error("Encountered HibernateException = " + stacktrace);
	
					        	if (tx != null)
								{
									tx.rollback();
								}
							}
							finally
							{
								//set to null, otherwise it will throw "Transaction not successfully started" for the next tx.commit()
								tx = null;
							}
						}
					}
				}

				//delay
				Thread.sleep(100);

				//COMMIT the transaction
				if (session != null)
				{
					session.flush();
				}

				if (tx != null)
				{
					tx.commit();
				}
			}
			catch(IOException ioe)
			{
				//String stacktrace = UMHUtil.getStackTrace(ioe);
				String stacktrace = ioe.getMessage();
	        	logger.error("Encountered exception = " + stacktrace);

	        	if (tx != null)
				{
					tx.rollback();
				}
			}
			catch(InterruptedException ie)
			{
				//String stacktrace = UMHUtil.getStackTrace(ie);
				String stacktrace = ie.getMessage();
	        	logger.error("Encountered InterruptedException = " + stacktrace);

	        	if (tx != null)
				{
					tx.rollback();
				}
			}
			finally
	        {
				if (mxsession != null && mxsession.isConnected())
				{
					mxsession.disconnect();
				}

	        	factory.closeSession();
	        	tx = null;
	        }
    	}

		// Get elapsed time in milliseconds 
		long elapsedTimeMillis = System.currentTimeMillis()-start; 
		logger.trace("End time = "+ (elapsedTimeMillis/1000F) + " seconds.");
	}

	public void routeWorkflow(WORemote woremote, MXSession mxsession, PDAWoChangesVO pdaWoChangesVO) 
		throws MXException, RemoteException
	{
		logger.debug("Routing workflow..");

		String contractorId = Configurator.getString("batchserver.contractor_id", "");
		contractorId = StringUtils.isEmpty(contractorId) ? "" : contractorId; 

		String wfid = woremote.getString("WFID");
    	String wonum = woremote.getString("WONUM");
    	String siteid = woremote.getString("SITEID");
    	String status = woremote.getString("STATUS");
    	String userid = contractorId;

    	wfid = StringUtils.replace(wfid, ",", "");

    	//only interested with parents only
    	if (!StringUtils.isEmpty(wfid))
    	{
	    	String sql = "WFID = "+wfid+" AND RECORDKEY = '"+wonum+"' AND ASSIGNSTATUS='ACTIVE' AND SITEID = '"+siteid+"' AND ASSIGNCODE='"+userid+"'";
	    	logger.debug("status => "+status);
	    	logger.debug("sql => "+ sql);

	    	WFAssignmentSetRemote wfAssignmentSetRemote = (WFAssignmentSetRemote) mxsession.getMboSet("WFASSIGNMENT");
	    	wfAssignmentSetRemote.setWhere(sql);

	    	WFAssignmentRemote wfAssignmentRemote = (WFAssignmentRemote) wfAssignmentSetRemote.getMbo(0);
	    	if (wfAssignmentRemote != null)
	    	{
	        	WFInstanceRemote wfinstanceremote = wfAssignmentRemote.getWFInstance();

	    		String assignID = wfAssignmentRemote.getString("ASSIGNID");
	    		assignID = StringUtils.replace(assignID, ",", "");
	    		logger.debug("assignID => "+ assignID);

	            int processID = wfAssignmentRemote.getInt("PROCESSID");
	            String processrev = wfAssignmentRemote.getString("PROCESSREV");
	            String nodeid = wfAssignmentRemote.getString("NODEID");
	
	            String sql1 = "ProcessId = " + processID + "";
	            sql1 = sql1 + " AND ProcessRev = '" + processrev + "'";
	            sql1 = sql1 + " AND ActionValue = 'ACCEPT'";
	            sql1 = sql1 + " AND OwnerNodeId = '" + nodeid + "'";
	            logger.debug("sql1 => "+ sql1);

	            WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
	            wfactionsetremote.setWhere(sql1);

	            WFActionRemote wfactionremote = (WFActionRemote)wfactionsetremote.getMbo(0);
	            if (wfactionremote != null)
	            {
	            	String actionID = wfactionremote.getString("ACTIONID");
               	 	String memberNodeID = wfactionremote.getString("MEMBERNODEID");
               	 	String OwnerNodeId = wfactionremote.getString("OWNERNODEID");

	            	logger.debug("actionID["+ actionID+"], memberNodeID["+ memberNodeID+"], ownerNodeId["+ OwnerNodeId+"]");

	            	WFMboRemote wfmboremote = wfinstanceremote.getWFMbo();
	            	 
	            	String sql2 = "NodeId = " + OwnerNodeId + " AND ProcessId = " + processID + " AND ProcessRev = '" + processrev + "'";
	            	logger.debug("sql2 => "+ sql2);

                	WFNodeSetRemote wfnodesetremote = (WFNodeSetRemote)mxsession.getMboSet("WFNODE");
                	wfnodesetremote.setWhere(sql2);

               	 	WFNodeRemote wfnoderemote = (WFNodeRemote)wfnodesetremote.getMbo(0);
                    String title = (wfnoderemote != null) ? wfnoderemote.getString("TITLE") : "";
                    logger.debug("title => "+ title);

                    //CHGSTAT is defined in the workflow
                    if ("CHGSTAT".equalsIgnoreCase(title))
                    {
                		//wfmboremote.addWorkflowNotification(null, userid, "test "+ wonum, "test "+ wonum);

                    	wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote.getString("ACTIONID"), "");

                    	String sql3 = "ProcessId = " + processID + " AND OwnerNodeId = " + memberNodeID + " AND ProcessRev = '" + processrev + "'";
                    	logger.debug("sql3 => "+ sql3);

                    	WFActionSetRemote wfactionsetremote2 = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
                        wfactionsetremote2.setWhere(sql3);

                        WFActionRemote wfactionremote2 = null;
                        for(int j = 0; (wfactionremote2 = (WFActionRemote)wfactionsetremote2.getMbo(j)) != null; j++)          
			            {
                        	String action = wfactionremote2.getString("ACTION");

                        	//retrieve the correct action id based on the new status 
                        	if ((WorkorderStatus.JOBDONE.equalsIgnoreCase(pdaWoChangesVO.getStatus()) && WorkflowAction.WF_JOBDONE.equalsIgnoreCase(action)) ||
                        	    (WorkorderStatus.PENDING.equalsIgnoreCase(pdaWoChangesVO.getStatus()) && WorkflowAction.WF_PENDING.equalsIgnoreCase(action)) ||
                        	    (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(pdaWoChangesVO.getStatus()) && WorkflowAction.WF_FAULTFOUND.equalsIgnoreCase(action)) ||
                        	    (WorkorderStatus.WEOT.equalsIgnoreCase(pdaWoChangesVO.getStatus()) && WorkflowAction.WF_WEOT.equalsIgnoreCase(action)))
                        	{
                        		actionID = wfactionremote2.getString("ACTIONID");
                        		logger.debug(pdaWoChangesVO.getStatus() + " actionID => "+ actionID);

                        		wfactionremote = wfactionremote2;
                        	}
			            }
                    }

                    wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote.getString("ACTIONID"), "");
	            }
	            wfAssignmentSetRemote.save();
	    	}
    	}
    	else
    	{
    		logger.debug("WFID is empty.");
    	}
	}

	/**
	 * Retrieve skipped workflow status
	 * 
	 * @param siteId         - the site id
	 * @param currentStatus  - the current workorder status
	 * @param updateStatus   - the updated status from current status
	 * @return total of skipped status
	 */
	private int getTotalSkippedWorkflowStatus(String siteId, String currentStatus, String updateStatus)
	{
		if (this.workflowStatus != null && this.workflowStatus.sites != null)
		{
			WorkflowStatus.Site site = null;
			try
			{
				site = (WorkflowStatus.Site) this.workflowStatus.sites.get(siteId);
			}
			catch(NullPointerException e)
			{
			}

			if (site != null && site.getStatus() != null)
			{
				for(Iterator itr1 = site.getStatus().iterator(); itr1.hasNext(); )
				{
					WorkflowStatus.Status status = (WorkflowStatus.Status) itr1.next();
					if (status != null && 
						status.getId() != null && status.getId().equalsIgnoreCase(currentStatus) && 
						status.getNextStatus() != null)
					{
						for(Iterator itr2 = status.getNextStatus().iterator(); itr2.hasNext(); )
						{
							NextStatus nextStatus = (NextStatus)itr2.next();
							String value = nextStatus.getStatus();

							if (value != null && value.equalsIgnoreCase(updateStatus))
							{
								String skipId = StringUtils.isEmpty(nextStatus.getId()) ? "" : nextStatus.getId();

								StringTokenizer st = new StringTokenizer(skipId, ",");
								return st.countTokens();
							}
						}
					}
				}
			}
		}

		return 0;
	}
}
