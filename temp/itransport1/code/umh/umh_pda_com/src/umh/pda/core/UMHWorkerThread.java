package umh.pda.core;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.ConnectionClosedException;
import org.apache.regexp.RE;
import org.hibernate.HibernateException;
import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import psdi.app.signature.SignatureServiceRemote;
import psdi.util.MXException;
import psdi.util.MXSession;

import edu.emory.mathcs.backport.java.util.concurrent.atomic.AtomicBoolean;
import edu.emory.mathcs.backport.java.util.concurrent.atomic.AtomicReference;

import umh.common.Configurator;
import umh.common.dao.hibernate.ResultList;
import umh.common.encrypt.DESEncrypt;
import umh.common.encrypt.DESEncryptorFactory;
import umh.common.exception.BlockedUserException;
import umh.common.exception.DateFormatException;
import umh.common.exception.PasswordExpiredException;
import umh.common.util.DateUtil;
import umh.common.util.UMHUtil;
import umh.constants.FailureClassType;
import umh.constants.MessageType;
import umh.constants.WorkType;
import umh.dao.DaoFactory;
import umh.dao.entity.Equipment;
import umh.dao.entity.FailureList;
import umh.dao.entity.PDAParameters;
import umh.dao.entity.PDASession;
import umh.dao.entity.PDAWoChanges;
import umh.dao.entity.WorkPriorityPK;
import umh.dao.entity.WorkorderXS;
import umh.dao.hibernate.EquipmentDao;
import umh.dao.hibernate.FailureListDao;
import umh.dao.hibernate.LoginDao;
import umh.dao.hibernate.PDAParametersDao;
import umh.dao.hibernate.PDASessionDao;
import umh.dao.hibernate.PDAWoChangesDao;
import umh.dao.hibernate.SiteUserDao;
import umh.dao.hibernate.WorkPriorityDao;
import umh.dao.hibernate.WorkorderDao;
import umh.dao.hibernate.WorkorderXSDao;
import umh.dao.vo.CMWorkorderDetailVO;
import umh.dao.vo.CMWorkorderVO;
import umh.dao.vo.EquipmentVO;
import umh.dao.vo.FailureListVO;
import umh.dao.vo.PDAAcknowledgeVO;
import umh.dao.vo.PDASessionVO;
import umh.dao.vo.PDAWoChangesVO;
import umh.dao.vo.PMWorkorderDetailVO;
import umh.dao.vo.SiteUserVO;
import umh.dao.vo.UserLoginVO;
import umh.dao.vo.InterfaceVO;
import umh.dao.vo.WorkorderVO;
import umh.parser.JSONParser;
import umh.parser.JSONParserFactory;
import umh.parser.WorkflowStatus;
import umh.parser.WorkflowStatus.NextStatus;
import umh.pda.message.Message;
import umh.pda.message.MessageFactory;
import umh.pda.message.MessageVO;
import umh.pda.message.impl.FailureListMessage;
import umh.pda.message.impl.LoginMessage;
import umh.pda.message.impl.LogoutMessage;
import umh.pda.message.impl.PDAWoChangesMessage;
import umh.pda.message.impl.SearchWOMessage;
import umh.pda.message.impl.WODetailMessage;

/**
 * 
 * @author suharman.djaja
 *
 */
public class UMHWorkerThread extends Thread 
{
	private static Log logger = LogFactory.getLog(UMHWorkerThread.class);

	private static final String SALT_KEY = "Zerocool";

    private final Socket socket;
    private final WorkflowStatus workflowStatus;

    private AtomicBoolean actionProcessed = new AtomicBoolean(false);
    private AtomicReference _userid = new AtomicReference();

    public UMHWorkerThread(final Socket socket, final WorkflowStatus workflowStatus)
	{
		super();

		this.socket = socket;
		this.workflowStatus = workflowStatus;
	}
	
	public synchronized void run() 
	{
        logger.trace("New connection thread ["+ Thread.currentThread().getName()+"] started.");

        try 
        {
        	//Retrieve message
    		readInput(this.socket);

    		actionProcessed.set(true);
        } 
        catch (ConnectionClosedException ex) 
        {
            logger.error("Client closed connection");
        }
        catch (IOException ex) 
        {
        	//timeout Read timed out
        	logger.error("I/O error: " + ex.getMessage());
        } 
        finally 
        {
        	//shutdown all
        	//to communicate with .NET this must be commented
            /*try 
            {
            	this.out.close();
            } 
            catch (IOException ignore) 
            {
            }*/
        }
    }

	private void readInput(Socket socket) throws IOException
    {
		if (socket == null)
			return;

		StringBuffer strMessage = null;
		BufferedReader reader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
		DataOutputStream out = new DataOutputStream(this.socket.getOutputStream());

		int c = 0;
		while(!Thread.interrupted() && !actionProcessed.get())
        {
			char[] buf = new char[5000];
			strMessage = new StringBuffer();

			c = reader.read(buf);
			/*for(int i = 0; i < buf.length; i++)
			{
				if(buf[i] == (char)0x0) break;
				strMessage.append(buf[i]);
			}*/
			strMessage.append(buf);

	    	Message message = processMessage(strMessage.toString());
			
	    	//Process action
	        String returnMsg = performAction(message);

	        //Send back to client
           	if (!StringUtils.isEmpty(returnMsg))
       		{
               	logger.debug("Send output = "+ returnMsg);
               	StringBuffer sb = new StringBuffer();
               	for(int i = 0; i < returnMsg.getBytes().length; i++)
               	{
               	   sb.append(returnMsg.getBytes()[i]+",");
               	}
               	logger.debug("Bytes = "+sb.toString());

       			out.write(returnMsg.getBytes());
       			out.flush();
       		}			
        }
    }

    private Message processMessage(String strMessage) throws IOException
    {
        Message message = null;
    	
        //JSON message always start with '{'
        if (!StringUtils.isEmpty(strMessage.toString()) /*&& strMessage.toString().startsWith("{")*/)
        {
        	logger.debug("Retrieving message = " + strMessage);

        	JSONParser jsonParser = JSONParserFactory.getInstance().create(JSONParserFactory.INPUTSTREAM_PARSER);

    		RE r = new RE("([:alnum:]*)[:cntrl:]([:digit:]*)[:cntrl:]([:punct:]*[:alnum:]*[:space:]*[:upper:]*)"); 
    		boolean matched = r.match(strMessage.toString().trim());
    		logger.debug("isMatched = "+ matched);

    		if (matched)
    		{
    			String checksum = r.getParen(1);
    			String header = r.getParen(2);
    			int length = checksum.length()+r.getParen(2).length()+2;

    			int checksumLength = checksum.length()+1;
    			String checksumStr = strMessage.toString().trim().substring(checksumLength).trim();

    			logger.info("Retrieving message = " + strMessage);
    			logger.debug("String = "+checksumStr);

    			String genChecksum = UMHUtil.generateChecksum(checksumStr);

    			logger.debug("header = "+ header);
    			logger.debug("checksum = "+ checksum);
    			logger.debug("genChecksum = "+ genChecksum);

    			//checksum not equal
    			if (!checksum.equalsIgnoreCase(genChecksum))
    			{
    				final Map aliases = new HashMap();
    	        	aliases.put("messageType", "V1");
    				aliases.put("remarks", "V2");

    				message = MessageFactory.createMessage(MessageType.SERVERNACK, null, null );
    				message.add("V1", !StringUtils.isEmpty(header) ? new Integer(header) : new Integer(0));
    				message.add("V2", "Checksum error.");

    				logError(message);

    				return message;
    			}

    			strMessage = strMessage.substring(length);

	        	//Handle login
    			if (String.valueOf(MessageType.LOGINREQUEST).equalsIgnoreCase( header ))
    			{
		    		logger.debug("JSONParser => messageType[" + header + "].");

		    		final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("username", "V1");
    				aliases.put("password", "V2");

    				InterfaceVO loginObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, UserLoginVO.class, aliases);
		        	if (loginObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.LOGINREQUEST, loginObj, null );
		        	}
    			}

    			//Handle PDA Acknowledge
    			if (String.valueOf(MessageType.PDAACK).equalsIgnoreCase( header ))
    			{
    				logger.debug("JSONParser => messageType[" + header + "].");
    				
    				final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("messageType", "V1");
    				
    				InterfaceVO searchWoObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, PDAAcknowledgeVO.class, aliases);
		        	if (searchWoObj != null)
		        	{
		        		
		        	}
    			}

    			//Handle PDA not Acknowledge
    			if (String.valueOf(MessageType.PDANACK).equalsIgnoreCase( header ))
    			{
    				logger.debug("JSONParser => messageType[" + header + "].");
    				
    				final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("messageType", "V1");
    				
    				InterfaceVO searchWoObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, PDAAcknowledgeVO.class, aliases);
		        	if (searchWoObj != null)
		        	{
		        		
		        	}
    			}

	        	//Handle search
    			if (String.valueOf(MessageType.SEARCHREQUEST).equalsIgnoreCase( header ))
    			{
    				logger.debug("JSONParser => messageType[" + header + "].");

    				final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("worktype", "V1");
    				aliases.put("wonum", "V2");
    				aliases.put("eqnum", "V3");
    				aliases.put("rfid", "V4");

    				InterfaceVO searchWoObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, WorkorderVO.class, aliases);
		        	if (searchWoObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.SEARCHREQUEST, searchWoObj, null );
		        	}
    			}

    			//Handle WO detail message
    			if (String.valueOf(MessageType.WOREQUEST).equalsIgnoreCase( header ))
    			{
    				logger.debug("JSONParser => messageType[" + header + "].");

    				//Notes: Client will send wonum as wonum/taskid

    				final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("worktype", "V1");
    				aliases.put("wonum", "V2");

    				InterfaceVO searchWoObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, WorkorderVO.class, aliases);
		        	if (searchWoObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.WOREQUEST, searchWoObj, null );
		        	}
    			}

    			//Handle Filter Request
    			if (String.valueOf(MessageType.FILTERREQUEST).equalsIgnoreCase(header))
    			{
		        	logger.debug("JSONParser => messageType[" + header + "].");
		        	
		        	final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("requestedClass", "V1");
    				aliases.put("siteid", "V2");
    				aliases.put("failureClass", "V3");
    				aliases.put("problemCode", "V4");
    				aliases.put("causeCode", "V5");

    				InterfaceVO failureCodeObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, FailureListVO.class, aliases);
		        	if (failureCodeObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.FILTERREQUEST, failureCodeObj, null );
		        	}
    			}

    			//Handle CM WO Submit
    			if (String.valueOf(MessageType.CMWOSUBMIT).equalsIgnoreCase(header))
    			{
		        	logger.debug("JSONParser => messageType[" + header + "].");
		        	
		        	final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("woNum", "V1");
    				aliases.put("eqNum", "V2");
    				aliases.put("eqptrfid", "V3");
    				aliases.put("eqptType", "V4");
    				aliases.put("location", "V5");
    				aliases.put("siteId", "V6");
    				aliases.put("reptFailureCode", "V7");
    				aliases.put("reptProblemCode", "V8");
    				aliases.put("woPriority", "V9");
    				aliases.put("statusInt", "V10");
    				aliases.put("pdaInprgTm", "V11");
    				aliases.put("pdaInprgscdTm", "V12");
    				aliases.put("failureCode", "V13");
    				aliases.put("problemCode", "V14");
    				aliases.put("tskCausecode", "V15");
    				aliases.put("tskRemedycode", "V16");
    				aliases.put("weathers", "V17");
    				aliases.put("rmk", "V18");
    				aliases.put("pdaJobdoneTm", "V19");
    				aliases.put("pdaInprgSimnum", "V20");
    				aliases.put("pdaJobdonescdTm", "V21");
    				aliases.put("pdaInprgscdSimnum", "V22");
    				aliases.put("engineer", "V23");
    				aliases.put("mtVerifyName", "V24");
    				aliases.put("verDt", "V25");
    				aliases.put("pdaJobdoneSimnum", "V26");
					aliases.put("pdaJobdonescdSimnum", "V27");

		        	InterfaceVO pdaWoChangesObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, PDAWoChangesVO.class, aliases);
		        	if (pdaWoChangesObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.CMWOSUBMIT, pdaWoChangesObj, null );
		        	}
    			}

    			//Handle PM WO Submit
    			if (String.valueOf(MessageType.PMWOSUBMIT).equalsIgnoreCase(header))
    			{
		        	logger.debug("JSONParser => messageType[" + header + "].");
		        	
		        	final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");
    				aliases.put("parent", "V1");
    				aliases.put("woNum", "V2");
    				aliases.put("eqNum", "V3");
    				aliases.put("eqptrfid", "V4");
    				aliases.put("eqptType", "V5");
    				aliases.put("location", "V6");
    				aliases.put("siteId", "V7");
    				aliases.put("pdaInprgTm", "V8");
    				aliases.put("pdaJobdoneTm", "V9");
    				aliases.put("defectFound", "V10");
    				aliases.put("defectFoundRmk", "V11");
    				aliases.put("failureCode", "V12");
    				aliases.put("engineer", "V13");
    				//aliases.put("rmk", "V14");
    				//aliases.put("statusInt", "V15");

		        	InterfaceVO pdaWoChangesObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, PDAWoChangesVO.class, aliases);
		        	if (pdaWoChangesObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.PMWOSUBMIT, pdaWoChangesObj, null );
		        	}
    			}

	        	//Handle logout
    			if (String.valueOf(MessageType.LOGOUTREQUEST).equalsIgnoreCase(header))
    			{
		        	logger.debug("JSONParser => messageType[" + header + "].");

		        	final Map aliases = new HashMap(/*field name, alias name*/);
    				aliases.put("sessionId", "V0");

		        	InterfaceVO logoutObj = (InterfaceVO) jsonParser.parse(strMessage.toString(), null, PDASessionVO.class, aliases);
		        	if (logoutObj != null)
		        	{
		        		message = MessageFactory.createMessage(MessageType.LOGOUTREQUEST, logoutObj, null );
		        	}
    			}
    		}
        }

        return message;
    }

	/**
	 * Act like controller
	 * @return
	 */
	private String performAction(final Message message)
	{
		String result = "";

		if (message != null)
		{
			if (MessageType.LOGINREQUEST == message.getMessageType())
	        {
	        	result = handleLogin(message);
	        }
			else if (MessageType.LOGOUTREQUEST == message.getMessageType())
	        {
	        	result = handleLogout(message);
	        }
			else if (MessageType.SEARCHREQUEST == message.getMessageType())
	        {
	        	result = handleSearchWO(message);
	        }
			else if (MessageType.WOREQUEST == message.getMessageType())
	        {
	        	result = handleWORequest(message);
	        }
			else if (MessageType.FILTERREQUEST == message.getMessageType())
	        {
	        	result = handleFilterRequest(message);
	        }
			else if (MessageType.CMWOSUBMIT == message.getMessageType() ||
					MessageType.PMWOSUBMIT == message.getMessageType())
	        {
	        	result = handleCMOrPMWOSubmit(message);
	        }
			else if (MessageType.GENERIC == message.getMessageType() || 
					 MessageType.PDANACK == message.getMessageType() ||
					 MessageType.SERVERNACK == message.getMessageType() ||
					 MessageType.SERVERACK == message.getMessageType())
	        {
				result = message.toJSONString();
	        }
		}

        return result;
	}

	private String handleLogin(final Message message)
	{
		logger.debug("Entering handleLogin() - MessageType["+ message.getMessageType()+"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		try
		{
	        LoginDao loginDao = factory.getLoginDao();
	        SiteUserDao siteUserDao = factory.getSiteUserDao();
	        PDAParametersDao pdaParametersDao = factory.getPDAParametersDao();
	        PDASessionDao pdaSessionDao = factory.getPDASessionDao();
	
	        if (message instanceof LoginMessage)
	        {
	        	Session session = loginDao.getSession();
	        	Transaction transaction = session.beginTransaction();

	        	UserLoginVO user = (UserLoginVO) message.getMessageVO();

	        	DESEncryptorFactory descEncryptorFactory = DESEncryptorFactory.getInstance();
	    		DESEncrypt desEncrypt = descEncryptorFactory.create(DESEncryptorFactory.PKCS);

	    		String usernameDecrypted = desEncrypt.decrypt(user.getUsername(), SALT_KEY);
	    		String passwordDecrypted = desEncrypt.decrypt(user.getPassword(), SALT_KEY);

	    		//authenticate and create session
	        	PDASession pdaSession = loginDao.authenticate(usernameDecrypted, passwordDecrypted, new Date());

	        	//Get Maximo Session
	        	MXSession mxsession = null;
	        	try
	        	{
		        	mxsession = MXSession.getSession();

		        	String pass = "";
		        	String maximoLoginPassword = Configurator.getString("PTY_ENCMAXIMOLOGIN", "");
		        	if (maximoLoginPassword != null)
		        	{
		        		byte abyte0[] = Base64.decodeBase64(maximoLoginPassword.getBytes());
		        		pass = new String(abyte0, "UTF8");
		        	}

					mxsession.setHost(Configurator.getString("PTY_INT_HOST", ""));
			        mxsession.setUserName(Configurator.getString("PTY_INT_USERNAME", ""));
			        mxsession.setPassword(pass);
			        mxsession.connect();

			        //trim the user
			        usernameDecrypted = usernameDecrypted.trim();

			        SignatureServiceRemote signatureserviceremote = (SignatureServiceRemote)mxsession.lookup("SIGNATURE");
			        if(signatureserviceremote.hasPasswordExpired(usernameDecrypted, mxsession.getUserInfo()))
			        {
			        	 throw new PasswordExpiredException("Your password is expired. Please connect to UMH through a workstation in order to renew your password.");
			        }
			        
			        boolean isBlockedUser = signatureserviceremote.isBlocked(usernameDecrypted, mxsession.getUserInfo());
			        if (isBlockedUser)
			        {
			        	throw new BlockedUserException("You have been blocked from the system. Please contact your System Administrator.");
			        }

			        //Add login tracking
			        String[] keyValues = new String[7];
			        keyValues[6] = "PDA";

			        signatureserviceremote.addLoginTracking(usernameDecrypted, true, mxsession.getUserInfo(), null, null, null, keyValues);

			        mxsession.disconnect();
	        	} 
	        	catch (RemoteException e) 
	        	{
	        		String stacktrace = UMHUtil.getStackTrace(e);
	        		logger.error("Encountered RemoteException = " + stacktrace);
				} 
	        	catch (MXException e) 
	        	{
					String stacktrace = UMHUtil.getStackTrace(e);
		        	logger.error("Encountered MXException = " + stacktrace);
				} 
	        	catch (IOException e) 
	        	{
	        		String stacktrace = UMHUtil.getStackTrace(e);
	            	logger.error("Encountered IOException = " + stacktrace);
				}
	        	finally
	        	{
	        		if (mxsession != null)
	        		{
	        			mxsession.disconnect();
	        		}
	        	}

	        	//Find sites for the login user's
	        	StringBuffer sites = new StringBuffer();
	        	ResultList resultList = siteUserDao.findByUser(usernameDecrypted, null, null, 0, 0);
	        	if (resultList != null)
	        	{
	        		for(Iterator itr = resultList.getResults().iterator(); itr.hasNext(); )
	        		{
	        			SiteUserVO siteUserVO = (SiteUserVO) itr.next();
	        			
	        			if (sites.toString().length() > 0)
	        			{
	        				sites.append(",");
	        			}

	        			if (!StringUtils.isEmpty(siteUserVO.getSiteid()))
	        			{
	        				logger.debug("siteName = "+ siteUserVO.getSiteid());
	        				sites.append(siteUserVO.getSiteid());
	        			}
	        		}
	        	}
	        	logger.debug("Sites = "+ sites);
	        	
	        	PDASession pdaSessionSrch = (PDASession) pdaSessionDao.findById(pdaSession.getSessionId(), true);
	        	if (pdaSessionSrch != null)
	        	{
	        		//update sites
	        		pdaSessionSrch.setSites(sites.toString());
		        	pdaSessionDao.makePersistent(pdaSessionSrch);
	        	}

	        	//retrieve parameters
	        	Message paramsMessage = MessageFactory.createMessage(MessageType.GENERIC, null, null);

	        	PDAParameters pdaParametersSrch = new PDAParameters();
	        	List parameterList = pdaParametersDao.findAll(pdaParametersSrch);
	        	if (parameterList != null)
	        	{
	        		for(Iterator itr = parameterList.iterator(); itr.hasNext(); )
	        		{
	        			PDAParameters pdaParameters = (PDAParameters) itr.next();
	        			if (PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaParameters.getIsActive()))
	        			{
	        				if (PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaParameters.getText1Ind()) && pdaParameters.getText1Value()!= null)
	        				{
	        					String value =  pdaParameters.getText1Value().trim();
	        					paramsMessage.add(pdaParameters.getParamName(), value);
	        				}
	        				else if (PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaParameters.getNumber1Ind()) && pdaParameters.getNumber1Value() != null)
	        				{
	        					int value =  pdaParameters.getNumber1Value().intValue();
	        					paramsMessage.add(pdaParameters.getParamName(), new Integer(value));
	        				}
	        			}
	        		}
	        	}

	        	transaction.commit();

	        	String currentDate = "";
	        	try
	        	{
	        		currentDate = DateUtil.toString(Calendar.getInstance().getTime(), DateUtil.DATETIME_FORMAT);
	        	}
	        	catch(DateFormatException de)
	        	{
                }

	        	final Map aliases = new HashMap();
	        	aliases.put("sessId", "V1");
				aliases.put("currDateTime", "V2");
				aliases.put("LoggingLevel", "V3");
				aliases.put("SessionDuration", "V4");
				aliases.put("SendingLoopFreq", "V5");

	        	//login is success
	        	Message successMessage = MessageFactory.createMessage(MessageType.LOGINSUCCESS, null, aliases);
	        	successMessage.add("currDateTime", currentDate);
	        	successMessage.add("sessId", pdaSession.getSessionId());
	        	successMessage.addAll(paramsMessage);

	        	result = successMessage.toJSONString();
	        }
		}
		catch(PasswordExpiredException pe)
		{
			String stacktrace = UMHUtil.getStackTrace(pe);
        	logger.error("Encountered PasswordExpiredException = " + stacktrace);

        	//login failure
        	Message failureMessage = MessageFactory.createMessage(MessageType.LOGINFAIL, null, null);
        	failureMessage.add("V1", pe.getMessage());
        	result = failureMessage.toJSONString();
		}
		catch(BlockedUserException be)
		{
			String stacktrace = UMHUtil.getStackTrace(be);
        	logger.error("Encountered BlockedUserException = " + stacktrace);

        	//login failure
        	Message failureMessage = MessageFactory.createMessage(MessageType.LOGINFAIL, null, null);
        	failureMessage.add("V1", be.getMessage());
        	result = failureMessage.toJSONString();
		}
        catch(HibernateException hex)
        {
        	String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);

        	//login failure
        	Message failureMessage = MessageFactory.createMessage(MessageType.LOGINFAIL, null, null);
        	failureMessage.add("V1", "Invalid login, please check your username and password.");
        	result = failureMessage.toJSONString();
        }
        finally
        {
        	factory.closeSession();
        }

        return result;
	}

	/*private String handleLoginTest()
	{
		logger.debug("Entering handleLogin() - MessageType["+ message.getMessageType()+"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		try
		{
	
	        if (message instanceof LoginMessage)
	        {
	        	//just for testing
	        	String currentDate = "";
	        	try
	        	{
	        		currentDate = DateUtil.toString(Calendar.getInstance().getTime(), DateUtil.DATETIME_FORMAT);
	        	}
	        	catch(DateFormatException de)
	        	{
                }

	        	final Map aliases = new HashMap();
				aliases.put("currDateTime", "V1");
				aliases.put("LoggingLevel", "V2");
				aliases.put("SessionDuration", "V3");
				aliases.put("SendingLoopFreq", "V4");

	        	Message successMessage = MessageFactory.createMessage(MessageType.LOGINSUCCESS, null, aliases);
	        	successMessage.add("currDateTime", currentDate);
	        	successMessage.add("sessionId", "123213213232");
	        	successMessage.add("LoggingLevel", "0");
	        	successMessage.add("SessionDuration", "1");
	        	successMessage.add("SendingLoopFreq", "1");

	        	result = successMessage.toJSONString();
	        }
		}
        catch(HibernateException hex)
        {
        	String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);

        	//login failure
        	Message failureMessage = MessageFactory.createMessage(MessageType.LOGINFAIL, null, null);
        	failureMessage.add("V1", "Invalid login, please check your username and password!.");
        	result = failureMessage.toJSONString();
        }
        finally
        {
        	factory.closeSession();
        }

        return result;
	}*/

	private String handleLogout(final Message message)
	{
		logger.debug("Entering handleLogout() - MessageType["+ message.getMessageType()+"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		try
		{
	        LoginDao loginDao = factory.getLoginDao();

	        if (message instanceof LogoutMessage)
	        {
	        	Session session = loginDao.getSession();
	        	Transaction transaction = session.beginTransaction();

	        	PDASessionVO pdaSessionVO = (PDASessionVO) message.getMessageVO();

	        	logger.debug("sessionId = "+ pdaSessionVO.getSessionId());

	    		//authenticate and create session
	        	PDASession pdaSessionSrch = loginDao.findSessionById(pdaSessionVO.getSessionId(), false);
	        	if (pdaSessionSrch != null)
	        	{
	        		loginDao.makeTransient(pdaSessionSrch);
	        	}
	        	transaction.commit();

	        	//logout is success
	        	Message successMessage = MessageFactory.createMessage(MessageType.SERVERACK);
	        	successMessage.add("V1", new Integer(message.getMessageType()));
	        	successMessage.add("V2", "Logout Successfull.");

	        	result = successMessage.toJSONString();
	        }
		}
        catch(HibernateException hex)
        {
        	String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);
        	
        	Message successMessage = MessageFactory.createMessage(MessageType.SERVERACK);
        	successMessage.add("V1", new Integer(message.getMessageType()));
        	successMessage.add("V2", "Logout Successfull.");
        	result = successMessage.toJSONString();
        }
        finally
        {
        	factory.closeSession();

        	//force to close the socket
        	try {
    			actionProcessed.set(true);

        		if (socket != null)
        		{
        			socket.close();
        		}
    		} catch (IOException e) {
    			e.printStackTrace();
    		}
        }

        return result;
	}

	private String handleSearchWO(final Message message)
	{
		logger.debug("Entering handleSearchWO() - MessageType["+ message.getMessageType() +"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		String sessionId = null;
		String errorMessage = null;
		
		try
		{
	        WorkorderDao workorderDao = factory.getWorkorderDao();
	        PDASessionDao pdaSessionDao = factory.getPDASessionDao();

	        if (message instanceof SearchWOMessage)
	        {
	        	//Session session = workorderDao.getSession();
	        	//Transaction transaction = session.beginTransaction();

	        	WorkorderVO workorderVO = (WorkorderVO) message.getMessageVO();

	        	//check for session timeout
	        	sessionId = workorderVO.getSessionId();
	        	result = checkTimeOut(factory, sessionId);

	        	if (StringUtils.isEmpty(result))
	        	{
	        		logger.debug("Search workType = " + workorderVO.getWorktype());
	        		logger.debug("Search eqNum = " + workorderVO.getEqnum());
	        		logger.debug("Search wonum = " + workorderVO.getWonum());
	        		logger.debug("Search rfid = " + workorderVO.getRfid());

	        		boolean isTLS = false;
	        		PDASession pdaSession = (PDASession) pdaSessionDao.findById(sessionId, false);
	        		if (pdaSession != null && pdaSession.isSiteExist("TLS"))
	        		{
	        			isTLS = true;
	        		}
	        		logger.debug("isTLS = " + isTLS);

	        		//username always uppercase
	        		String username = !StringUtils.isEmpty(pdaSession.getUsername()) ? pdaSession.getUsername().toUpperCase() : "";
	        		String groupAdminName = Configurator.getString("grpadmin.name", "");
	        		
	        		String equipmentType = "";
	        		String equipmentNo = "";
	        		String location = "";
	        		String siteId = "";
	        		ResultList searchList = workorderDao.searchWOMessage(workorderVO.getWorktype(), workorderVO.getEqnum(), 
	        				                                             workorderVO.getWonum(), null, workorderVO.getRfid(), isTLS, username, groupAdminName,
	        				                                             null, null, null, 0, 0);

	        		JSONArray list = new JSONArray();
	        		if (searchList != null && searchList.getTotal() > 0)
	        		{
		        		logger.debug("searchWO Total = " + searchList.getTotal());

	        			for(Iterator itr = searchList.getResults().iterator(); itr.hasNext(); )
	        			{
	        				CMWorkorderVO wo = (CMWorkorderVO) itr.next();

	        				equipmentType = wo.getEqptTyp();
	        				equipmentNo = wo.getEqnum();
	        				location = wo.getLocation();
	        				siteId = wo.getSiteid();

	        				Map map = new HashMap();
	        				
	        				if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workorderVO.getWorktype()))
	        				{
	        					String taskId = wo.getTaskid() != null ? wo.getTaskid().toString() : "";

	        					map.put("dateTime", wo.getFaultDetectDtStr());
	        					map.put("wonum_taskid", wo.getWonum() /*+ "/" + taskId*/);
	        					map.put("pmTyp", !StringUtils.isEmpty(wo.getPmTyp()) ? wo.getPmTyp() : "");
	        				}
	        				else if (WorkType.PREVENTIVE_MAINTENANCE.equalsIgnoreCase(workorderVO.getWorktype()))
	        				{
	        					String parent = !StringUtils.isEmpty(wo.getParent()) ? wo.getParent().toString() : "";

	        					//EM/10/10025718
	        					map.put("dateTime", wo.getReportdateStr());
	        					map.put("wonum_taskid", wo.getWonum() /*+ "/" + parent*/);
	        					map.put("pmTyp", !StringUtils.isEmpty(wo.getPmTyp()) ? wo.getPmTyp() : "");
	        				}

	        				list.add(map);
	        			}
	        		}
	        		else
	        		{
	        			//if it's empty
	        			Map map = new HashMap();
	        			map.put("wonum_taskid", "");
	        			map.put("dateTime", "");
	        			map.put("pmTyp", "");
	        			list.add(map);
	        		}

	        		final Map aliases = new HashMap(/*field name, alias name*/);
	        		aliases.put("worktype", "V1");
					aliases.put("eqnum", "V2");
					aliases.put("eqptTyp", "V3");
					aliases.put("location", "V4");
					aliases.put("siteid", "V5");

					//for array
					aliases.put("wonum_taskid", "V1");
					aliases.put("dateTime", "V2");
					aliases.put("pmTyp", "V3");

					List excludeFields = new ArrayList();

	        		Message searchWOMessage = MessageFactory.createMessage(MessageType.SEARCHRESULT, null, aliases);
	        		searchWOMessage.add("worktype", workorderVO.getWorktype());
	        		searchWOMessage.add("eqnum", !StringUtils.isEmpty(equipmentNo) ? equipmentNo : "");
	        		searchWOMessage.add("eqptTyp", !StringUtils.isEmpty(equipmentType) ? equipmentType : "");
	        		searchWOMessage.add("location", !StringUtils.isEmpty(location) ? location : "");
	        		searchWOMessage.add("siteid", !StringUtils.isEmpty(siteId) ? siteId : "");
	        		searchWOMessage.add("list", searchWOMessage.filterFields(list, excludeFields));

		        	//transaction.commit();

		        	result = searchWOMessage.toJSONString();
	        	}
	        }
		}
        catch(HibernateException hex)
        {
			String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);
        	
        	errorMessage = hex.getMessage();
        }
        catch(Exception e)
        {
        	String stacktrace = UMHUtil.getStackTrace(e);
        	logger.error("Encountered exception = " + stacktrace);
        	
        	errorMessage = e.getMessage();
        }
        finally
        {
        	if (!StringUtils.isEmpty(errorMessage))
        	{
        		//hibernate failure
            	Message failureMessage = MessageFactory.createMessage(MessageType.SERVERNACK, null, null);
            	failureMessage.add("V1", new Integer(message.getMessageType()));
            	failureMessage.add("V2", errorMessage);
            	result = failureMessage.toJSONString();

            	logError(failureMessage);
        	}

        	factory.closeSession();
        }

        return result;
	}

	private String handleWORequest(final Message message)
	{
		logger.debug("Entering handleWORequest() - MessageType["+ message.getMessageType() +"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		String sessionId = null;
		String errorMessage = null;

		try
		{
	        WorkorderDao workorderDao = factory.getWorkorderDao();
	        WorkPriorityDao workPriorityDao = factory.getWorkPriorityDao();

	        if (message instanceof WODetailMessage)
	        {
	        	Session session = workorderDao.getSession();
	        	//Transaction transaction = session.beginTransaction();

	        	WorkorderVO workorder = (WorkorderVO) message.getMessageVO();

	        	//check for session timeout
	        	sessionId = workorder.getSessionId();
	        	result = checkTimeOut(factory, sessionId);

	        	if (StringUtils.isEmpty(result))
	        	{
	        		logger.debug("Search wonum/taskid = " + workorder.getWonum());
	        		logger.debug("Search worktype = " + workorder.getWorktype());

	        		String wonum = null;
	        		String taskid = null;

	        		String workorder_taskid = (workorder.getWonum() != null) ? workorder.getWonum() : "";

	        		RE r = new RE("([:alnum:]+/[:digit:]+/[:digit:]+)"); 
	        		boolean matched = r.match(workorder_taskid);

	        		//default we set to 14
	        		int lengthOfWonum = (matched) ? r.getParen(1).length() : 14;

        			wonum = workorder_taskid.substring(0, lengthOfWonum);
        			wonum = StringUtils.isEmpty(wonum) ? null : wonum;

        			if (workorder_taskid.length() > lengthOfWonum)
        			{
	        			taskid = workorder_taskid.substring(lengthOfWonum+1, workorder_taskid.length());
	        			taskid = StringUtils.isEmpty(taskid) ? null : taskid;
        			}

	        		InterfaceVO workorderResult = workorderDao.searchWODetail(wonum, taskid, workorder.getWorktype());

	        		Message searchWOMessage = null;
	        		if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workorder.getWorktype()))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
						aliases.put("wonum", "V1");
						aliases.put("eqnum", "V2");
						aliases.put("eqptrfid", "V3");
						aliases.put("eqptTyp", "V4");
						aliases.put("location", "V5");
						aliases.put("siteid", "V6");
						aliases.put("reptFailurecode", "V7");
						aliases.put("reptProblemcode", "V8");
						aliases.put("wopriorityDesc", "V9");
						aliases.put("status", "V10");
						aliases.put("manInprgTmStr", "V11");
						aliases.put("manFinalTmStr", "V12");
						aliases.put("failurecode", "V13");
						aliases.put("problemcode", "V14");
						aliases.put("tskCausecode", "V15");
						aliases.put("tskRemedycode", "V16");
						aliases.put("weathers", "V17");
						aliases.put("rmkCt", "V18");
						aliases.put("manJobdoneTmStr", "V19");
						aliases.put("pdaInprgSimnum", "V20");
						aliases.put("manJobdoneFnlTmStr", "V21");
						aliases.put("pdaInprgscdSimnum", "V22");
						aliases.put("engineer", "V23");
						aliases.put("mtVerifyName", "V24");
						aliases.put("verDtStr", "V25");
						aliases.put("pdaJobdoneSimnum", "V26");
						aliases.put("pdaJobdonescdSimnum", "V27");

						List excludeFields = new ArrayList();
						excludeFields.add("wopriority");
						excludeFields.add("rmkRemedy");
						excludeFields.add("weatherCondSunny");
						excludeFields.add("weatherCondDrizz");
						excludeFields.add("weatherCondRain");
						excludeFields.add("weatherCondHrain");
						excludeFields.add("weatherCondLight");
						excludeFields.add("weatherCondThund");
						excludeFields.add("envCond");
						excludeFields.add("rmk");
						excludeFields.add("manFinalTm");
						excludeFields.add("manJobdoneFnlTm");
						excludeFields.add("manInprgTm");
						excludeFields.add("manJobdoneTm");
						excludeFields.add("sessionId");
						excludeFields.add("verDt");

	        			CMWorkorderDetailVO cmWorkorderDetailVO = (CMWorkorderDetailVO) workorderResult;

	        			//search for workpriority description
	        			WorkPriorityPK workPriorityPK = new WorkPriorityPK(cmWorkorderDetailVO.getSiteid(), "LTA", cmWorkorderDetailVO.getWopriority());

	        			try
	        			{
		        			/*WorkPriorityVO workPriorityVO = workPriorityDao.findById(workPriorityPK);
		        			if (workPriorityVO != null)
		        			{
			        			logger.debug("Priority Desc = "+ workPriorityVO.getPrrtyDesc());
		        				cmWorkorderDetailVO.setWopriorityDesc(workPriorityVO.getPrrtyDesc());
		        			}*/

	        				//Remark field will be populated to CT Remark for J-Eyes, EMAS, PGS, EMAS Arterial, CTE and FCT. 
	        				//For TLS is Remedy Remark
	        				if ("TLS".equalsIgnoreCase(cmWorkorderDetailVO.getSiteid()))
	        				{
	        					cmWorkorderDetailVO.setRmkCt(cmWorkorderDetailVO.getRmkRemedy());
	        				}

	        				String priorityDesc = null;
	        				//Fixed 18-May-2011 - workorder priority can be null
	        				if (workPriorityPK.getPriority() != null)
	        				{
	        					priorityDesc = workPriorityDao.findPriorityDesc(workPriorityPK);
	        				}

	        				if (priorityDesc != null)
		        			{
			        			logger.debug("Priority Desc = "+ priorityDesc);
		        				cmWorkorderDetailVO.setWopriorityDesc(priorityDesc);
		        			}
	        			}
	        			catch(ObjectNotFoundException oe)
	        			{
	        				//not found
	        				cmWorkorderDetailVO.setWopriorityDesc("");
	        			}

	        			/*String remarks = !StringUtils.isEmpty(cmWorkorderDetailVO.getRmk()) ? cmWorkorderDetailVO.getRmk() : "";
	        			
	        			String pattern = "ITSC verification staff name:([:space:]*[:alnum:]*), ITSC verification Date/Time:([:space:]*[:alnum:]*), Other remarks:([:space:]*[:alnum:]*)";
	        			RE re = new RE(pattern);
	        			boolean matched = re.match(remarks);
	        			if (matched)
	        			{
	        				String itscStaffName = StringUtils.isEmpty(re.getParen(1)) ? "" : re.getParen(1).trim();
	        				String itscDateTime = StringUtils.isEmpty(re.getParen(2)) ? "" : re.getParen(2).trim();
	        				String otherRemarks = StringUtils.isEmpty(re.getParen(3)) ? "" : re.getParen(3).trim();

	        				cmWorkorderDetailVO.setItscVerificationStaffName(itscStaffName);
	        				cmWorkorderDetailVO.setItscVerificationDateTime(itscDateTime);
	        			}*/

	        			searchWOMessage = MessageFactory.createMessage(MessageType.CMWODETAILS, null, aliases);
		        		result = searchWOMessage.toFinalJSONString( searchWOMessage.filterFields(cmWorkorderDetailVO, excludeFields) );
	        		}
	        		else if (WorkType.PREVENTIVE_MAINTENANCE.equalsIgnoreCase(workorder.getWorktype()))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
						aliases.put("parent", "V1");
	        			aliases.put("wonum", "V2");
						aliases.put("eqnum", "V3");
						aliases.put("eqptrfid", "V4");
						aliases.put("eqptTyp", "V5");
						aliases.put("location", "V6");
						aliases.put("siteid", "V7");
						aliases.put("actStrtPmDtStr", "V8");
						aliases.put("actCompPmDtStr", "V9");
						aliases.put("defectFound", "V10");
						aliases.put("defectFoundRmk", "V11");
						aliases.put("failurecode", "V12");
						aliases.put("engineer", "V13");

						List excludeFields = new ArrayList();
						excludeFields.add("actStrtPmDt");
						excludeFields.add("actCompPmDt");
						excludeFields.add("sessionId");
						excludeFields.add("status");
						excludeFields.add("rmk");

	        			PMWorkorderDetailVO pmWorkorderDetailVO = (PMWorkorderDetailVO) workorderResult;

	        			searchWOMessage = MessageFactory.createMessage(MessageType.PMWODETAILS, null, aliases);
	        			result = searchWOMessage.toFinalJSONString(searchWOMessage.filterFields(pmWorkorderDetailVO, excludeFields));
	        		}

		        	//transaction.commit();

		        	logger.debug("JSON String = " + result);
	        	}
	        }
		}
        catch(HibernateException hex)
        {
			String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Error stackTrace = " + stacktrace);
        	
        	errorMessage = hex.getMessage();
        }
        catch(Exception e)
		{
			String stacktrace = UMHUtil.getStackTrace(e);
        	logger.error("Encountered Exception = " + stacktrace);
        	
        	errorMessage = e.getMessage();
		}
        finally
        {
        	if (!StringUtils.isEmpty(errorMessage))
        	{
        		//hibernate failure
            	Message failureMessage = MessageFactory.createMessage(MessageType.SERVERNACK, null, null);
            	failureMessage.add("V1", new Integer(message.getMessageType()));
            	failureMessage.add("V2", errorMessage);

            	logError(failureMessage);

            	result = failureMessage.toJSONString();
        	}

        	factory.closeSession();
        }

        return result;
	}

	/**
     * Handles CM or PM workorder submission from the client
     *  
	 * @param message  - the message retrieved from PDA client
	 * @return JSON object
	 */
	private String handleCMOrPMWOSubmit(final Message message)
	{
		logger.debug("Entering handleCMOrPMWOSubmit() - MessageType["+ message.getMessageType() +"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		Transaction transaction = null;
		String sessionId = null;
		String errorMessage = null;

		try
		{
			PDAWoChangesDao pdaWoChangesDao = factory.getPDAWoChangesDao();
			WorkorderXSDao workorderXSDao = factory.getWorkorderXSDao();

			if (message instanceof PDAWoChangesMessage)
	        {
	        	Session session = pdaWoChangesDao.getSession();
	        	transaction = session.beginTransaction();

	        	PDAWoChangesVO pdaWoChangesVO = (PDAWoChangesVO) message.getMessageVO();
	        	logger.debug("wonum = "+ pdaWoChangesVO.getWoNum());

	        	//check for session timeout
	        	sessionId = pdaWoChangesVO.getSessionId();
	        	result = checkTimeOut(factory, sessionId);

	        	if (StringUtils.isEmpty(result))
	        	{
	        		PDAWoChanges pdaWoChanges = new PDAWoChanges();

	        		try {
						BeanUtils.copyProperties(pdaWoChanges, pdaWoChangesVO);
						
						String remarks = !StringUtils.isEmpty(pdaWoChangesVO.getRmk())&& pdaWoChangesVO.getRmk().length()>250 ? 
								            pdaWoChangesVO.getRmk().substring(0, 250) : pdaWoChangesVO.getRmk();

						pdaWoChanges.setRmk(remarks);
						pdaWoChanges.setStatus(UMHUtil.convertStatusToString(pdaWoChangesVO.getStatusInt()));
					} catch (IllegalAccessException e) {
						e.printStackTrace();
					} catch (InvocationTargetException e) {
						e.printStackTrace();
					}

					if (pdaWoChanges != null)
					{
						logger.debug("pdaInprgTm = "+ pdaWoChanges.getPdaInprgTm());
						logger.debug("pdaJobdoneTm = "+ pdaWoChanges.getPdaJobdoneTm());

						WorkorderXS workorderXS = (WorkorderXS) workorderXSDao.findById(pdaWoChangesVO.getWoNum(), false);

						String worktype = (MessageType.CMWOSUBMIT == message.getMessageType()) ? WorkType.CORRECTIVE_MAINTENANCE : WorkType.PREVENTIVE_MAINTENANCE;

						//if status changed then set the status date
						if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(worktype) && 
							!StringUtils.isEmpty(workorderXS.getStatus()) && 
							!workorderXS.getStatus().equalsIgnoreCase(pdaWoChanges.getStatus()))
						{
			        		//perform validation checks
							if (!isMatchWorkflowStatus(pdaWoChanges.getSiteId(), workorderXS.getStatus(), pdaWoChanges.getStatus()))
							{
								throw new Exception("Workflow status is not match.");
							}

							pdaWoChanges.setStatusDate(new Date());
						}

						//construct weathers
						if (pdaWoChangesVO.getWeathers() != null)
						{
							//Sunny, Raining, Drizzling, Cloudy, HeavyRain, Thunder/Lighting
							pdaWoChanges.setWeatherCondSunny(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 0));
							pdaWoChanges.setWeatherCondRain(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 1));
							pdaWoChanges.setWeatherCondDrizz(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 2));
							pdaWoChanges.setWeatherCondCloudy(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 3));
							pdaWoChanges.setWeatherCondHRain(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 4));
							pdaWoChanges.setWeatherCondThund(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 5));
							pdaWoChanges.setWeatherCondLight(UMHUtil.getWeathers(pdaWoChangesVO.getWeathers(), 5));
						}
						//must not be null fields
						pdaWoChanges.setStatusDate(new Date());

						if ("true".equalsIgnoreCase(pdaWoChanges.getDefectFound()))
						{
							pdaWoChanges.setDefectFound("Y");
						}
						else
						{
							pdaWoChanges.setDefectFound("N");
						}

						if (workorderXS != null)
						{
							pdaWoChanges.setOrgId(workorderXS.getOrgid());
							//pdaWoChanges.setIsTask(workorder.getIstask());
							pdaWoChanges.setWorkType(worktype);
							pdaWoChanges.setChangeBy(workorderXS.getChangeby());
							pdaWoChanges.setChangeDate(workorderXS.getChangedate());
							pdaWoChanges.setPmNum(workorderXS.getPmnum());
							//pdaWoChanges.setNotifyDate(workorder.getNotifyDt());
						}

						pdaWoChangesDao.createPersistent(pdaWoChanges);
						
						String successMessage = "";

						if (MessageType.CMWOSUBMIT == message.getMessageType())
						{
							successMessage = "New CM workorder record has been created successfully.";
							logger.info(successMessage);
						}
						else if (MessageType.PMWOSUBMIT == message.getMessageType())
						{
							successMessage = "New PM workorder record has been created successfully.";
							logger.info(successMessage);
						}

						//send to client
						Message failureMessage = MessageFactory.createMessage(MessageType.SERVERACK, null, null);
		            	failureMessage.add("V1", new Integer(message.getMessageType()));
		            	failureMessage.add("V2", successMessage);
		            	result = failureMessage.toJSONString();
					}
	        	}

        		transaction.commit();
	        }
		}
		catch(HibernateException hex)
        {
			if (transaction != null)
			{
				transaction.rollback();
			}

			String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);

        	errorMessage = hex.getMessage();
        }
		catch(Exception e)
		{
			if (transaction != null)
			{
				transaction.rollback();
			}

			String stacktrace = UMHUtil.getStackTrace(e);
        	logger.error("Encountered Exception = " + stacktrace);
        	
        	errorMessage = e.getMessage();
		}
        finally
        {
        	if (!StringUtils.isEmpty(errorMessage))
        	{
        		//hibernate failure
            	Message failureMessage = MessageFactory.createMessage(MessageType.SERVERNACK, null, null);
            	failureMessage.add("V1", new Integer(message.getMessageType()));
            	failureMessage.add("V2", errorMessage);

            	logError(failureMessage);

            	result = failureMessage.toJSONString();
        	}

        	factory.closeSession();
        }

        return result;
	}

	private String handleFilterRequest(final Message message)
	{
		logger.debug("Entering handleFilterRequest() - MessageType["+ message.getMessageType() +"]");

		String result = "";

		DaoFactory factory =  DaoFactory.getInstance();
		String sessionId = null;
		String errorMessage = null;

		try
		{
	        FailureListDao failureListDao = factory.getFailureListDao();
	        EquipmentDao equipmentDao = factory.getEquipmentDao();

	        if (message instanceof FailureListMessage)
	        {
	        	Session session = failureListDao.getSession();
	        	//Transaction transaction = session.beginTransaction();

	        	FailureListVO failureListVO = (FailureListVO) message.getMessageVO();

	        	//check for session timeout
	        	sessionId = failureListVO.getSessionId();
	        	result = checkTimeOut(factory, sessionId);

	        	if (StringUtils.isEmpty(result))
	        	{
	        		logger.debug("Search requestedClass = " + failureListVO.getRequestedClass());
	        		logger.debug("Search siteid = " + failureListVO.getSiteid());
	        		logger.debug("Search failureClass = " + failureListVO.getFailureClass());
	        		logger.debug("Search failureCode = " + failureListVO.getFailurecode());
	        		logger.debug("Search problemCode = " + failureListVO.getProblemCode());
	        		logger.debug("Search causeCode = " + failureListVO.getCauseCode());

	        		/*List excludeFields = new ArrayList();
					excludeFields.add("sessionId");
					excludeFields.add("rowstamp");
					excludeFields.add("toItpt");
					excludeFields.add("failureClass");
					excludeFields.add("failurelist");
					excludeFields.add("type");
					excludeFields.add("orgid");
					excludeFields.add("siteid");
					excludeFields.add("eqptFault");
					excludeFields.add("modifiedBy");
					excludeFields.add("modifiedDt");
					excludeFields.add("isDisabled");
					excludeFields.add("fcToItpt");
					excludeFields.add("eqptFault");
					excludeFields.add("priority");
					excludeFields.add("parent");*/

	        		Message failureListMessage = null;
	        		String requestedClass = (failureListVO.getRequestedClass()!=null) ? failureListVO.getRequestedClass().toString() : "";
	        		if (FailureClassType.SITE_ID.equalsIgnoreCase(requestedClass))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
	        			aliases.put("returnedClass", "V1");
						aliases.put("array", "V2");

						List excludeEquipmentFields = new ArrayList();
						excludeEquipmentFields.add("sessionId");

						Field[] fields = Equipment.class.getDeclaredFields();
						for (int i = 0; i < fields.length; i++)
						{
							if (!aliases.containsKey(fields[i].getName()))
							{
								excludeEquipmentFields.add(fields[i].getName());
							}
						}

						EquipmentVO equipmentVOSrch = new EquipmentVO();
						equipmentVOSrch.setSiteid(failureListVO.getSiteid());

						List certainFields = new ArrayList();
						certainFields.add("failurecode");
	        			ResultList searchList = equipmentDao.findListByExample(equipmentVOSrch, certainFields, "failurecode", "ASC", 0, 0);

	        			JSONArray list = new JSONArray();
		        		if (searchList != null && searchList.getTotal() > 0)
		        		{
			        		logger.debug("searchFailureList Total = " + searchList.getTotal());

			        		for(Iterator itr = searchList.getResults().iterator(); itr.hasNext(); )
		        			{
			        			EquipmentVO equipmentVO = (EquipmentVO) itr.next();
			        			list.add(equipmentVO.getFailurecode());
		        			}
		        		}
		        		else
		        		{
		        			//if it's empty
		        			list.add("");
		        		}
		        		logger.debug("searchFailureList out");
		        		
		        		failureListMessage = MessageFactory.createMessage(MessageType.FILTERRESULT, null, aliases);
		        		//failureListMessage.add("returnedClass", FailureClassType.FAILURE_CLASS);
		        		failureListMessage.add("returnedClass", new Integer(requestedClass));
		        		failureListMessage.add("array", failureListMessage.filterFields(list, excludeEquipmentFields));

		        		//return failure class
		        		result = failureListMessage.toJSONString();
	        		} 
	        		else if (FailureClassType.FAILURE_CLASS.equalsIgnoreCase(requestedClass))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
	        			aliases.put("returnedClass", "V1");
						aliases.put("array", "V2");

						List excludeFields = new ArrayList();
						excludeFields.add("sessionId");

						Field[] fields = FailureList.class.getDeclaredFields();
						for (int i = 0; i < fields.length; i++)
						{
							if (!aliases.containsKey(fields[i].getName()))
							{
								excludeFields.add(fields[i].getName());
							}
						}

		        		ResultList failureList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), null, null, null, true, 
                                                                                        null, null, 0, 0);

						/*JSONArray list = new JSONArray();
		        		if (searchList != null && searchList.getTotal() > 0)
		        		{
			        		logger.debug("searchFailureList Total = " + searchList.getTotal());

		        			for(Iterator itr = searchList.getResults().iterator(); itr.hasNext(); )
		        			{
		        				FailureListVO failurelist = (FailureListVO) itr.next();

		        				logger.debug("Parent = " + failurelist.getFailurelist());

		        				ResultList problemList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), null, "PROBLEM", failurelist.getFailurelist(), true, 
                                                                                                 null, null, 0, 0);
		        				if (problemList != null && problemList.getTotal() > 0)
				        		{
		        					logger.debug("searchFailureList type='PROBLEM' parent='"+failurelist.getFailurelist()+"' Total = " + problemList.getTotal());

		        					for(Iterator itr1 = problemList.getResults().iterator(); itr1.hasNext(); )
				        			{
			        					FailureListVO problem = (FailureListVO) itr1.next();
			        					list.add(problem.getFailurecode());
				        			}
				        		}
		        			}
		        		}*/

		        		JSONArray list = new JSONArray();
		        		if (failureList != null && failureList.getTotal() > 0)
		        		{
		        			logger.debug("searchFailureList type='FAILURE' Total = " + failureList.getTotal());

		        			for(Iterator itr = failureList.getResults().iterator(); itr.hasNext(); )
		        			{
		        				FailureListVO failurelist = (FailureListVO) itr.next();
		        				list.add(failurelist.getFailurecode());
		        			}
		        		}
		        		else
		        		{
		        			//if it's empty
		        			list.add("");
		        		}

		        		failureListMessage = MessageFactory.createMessage(MessageType.FILTERRESULT, null, aliases);
		        		//failureListMessage.add("returnedClass", new Integer(FailureClassType.PROBLEM_CODE));
		        		failureListMessage.add("returnedClass", new Integer(requestedClass));
		        		failureListMessage.add("array", failureListMessage.filterFields(list, excludeFields));

		        		//return problem code
		        		result = failureListMessage.toJSONString();
	        		}
	        		else if (FailureClassType.PROBLEM_CODE.equalsIgnoreCase(requestedClass))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
	        			aliases.put("returnedClass", "V1");
						aliases.put("array", "V2");

						List excludeFields = new ArrayList();
						excludeFields.add("sessionId");
						excludeFields.add("failureClass");
						
						Field[] fields = FailureList.class.getDeclaredFields();
						for (int i = 0; i < fields.length; i++)
						{
							if (!aliases.containsKey(fields[i].getName()))
							{
								excludeFields.add(fields[i].getName());
							}
						}

						Long parent = null;
						ResultList failureClassList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getFailureClass(), null, null, true, 
                                                                                             null, null, 0, 1);
						if (failureClassList != null && failureClassList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) failureClassList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Problem parent " + parent);
						
						ResultList problemList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), null, "PROBLEM", parent, false, 
                                                                                       null, null, 0, 0);

						JSONArray list = new JSONArray();
		        		if (problemList != null && problemList.getTotal() > 0)
		        		{
		        			logger.debug("searchFailureList type='PROBLEM' Total = " + problemList.getTotal());

		        			for(Iterator itr = problemList.getResults().iterator(); itr.hasNext(); )
		        			{
		        				FailureListVO failurelist = (FailureListVO) itr.next();
		        				list.add(failurelist.getFailurecode());
		        			}
		        		}
		        		else
		        		{
		        			//if it's empty
		        			list.add("");
		        		}

		        		failureListMessage = MessageFactory.createMessage(MessageType.FILTERRESULT, null, aliases);
		        		//failureListMessage.add("returnedClass", FailureClassType.CAUSE_CODE);
		        		failureListMessage.add("returnedClass", new Integer(requestedClass));
		        		failureListMessage.add("array", failureListMessage.filterFields(list, excludeFields));

		        		//output: 1894a36d221{"LS":[{"V1":"1-CPU1-BAT-LO"},{"V1":"1-CPU2-BAT-LO"}]}
		        		result = failureListMessage.toJSONString();
	        		}
	        		else if (FailureClassType.CAUSE_CODE.equalsIgnoreCase(requestedClass))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
						aliases.put("returnedClass", "V1");
						aliases.put("array", "V2");

						List excludeFields = new ArrayList();
						excludeFields.add("sessionId");
						excludeFields.add("failureClass");

						Field[] fields = FailureList.class.getDeclaredFields();
						for (int i = 0; i < fields.length; i++)
						{
							if (!aliases.containsKey(fields[i].getName()))
							{
								excludeFields.add(fields[i].getName());
							}
						}

						Long parent = null;
						ResultList failureClassList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getFailureClass(), null, null, true, 
                                                                                             null, null, 0, 1);
						if (failureClassList != null && failureClassList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) failureClassList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Failure parent " + parent);

						ResultList problemList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getProblemCode(), "PROBLEM", parent, false, 
                                                                                             null, null, 0, 1);
						if (problemList != null && problemList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) problemList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Problem parent " + parent);

						ResultList causeList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), null, "CAUSE", parent, false, 
                                                                                       null, null, 0, 0);

						JSONArray list = new JSONArray();
		        		if (causeList != null && causeList.getTotal() > 0)
		        		{
		        			logger.debug("searchFailureList type='CAUSE' Total = " + causeList.getTotal());

		        			for(Iterator itr = causeList.getResults().iterator(); itr.hasNext(); )
		        			{
		        				FailureListVO failurelist = (FailureListVO) itr.next();
		        				list.add(failurelist.getFailurecode());
		        			}
		        		}
		        		else
		        		{
		        			//if it's empty
		        			list.add("");
		        		}

		        		failureListMessage = MessageFactory.createMessage(MessageType.FILTERRESULT, null, aliases);
		        		//failureListMessage.add("returnedClass", FailureClassType.REMEDY_CODE);
		        		failureListMessage.add("returnedClass", new Integer(requestedClass));
		        		failureListMessage.add("array", failureListMessage.filterFields(list, excludeFields));

		        		//output: 1894a36d221{"LS":[{"V1":"1-CPU1-BAT-LO"},{"V1":"1-CPU2-BAT-LO"}]}
		        		result = failureListMessage.toJSONString();
	        		}
	        		else if (FailureClassType.REMEDY_CODE.equalsIgnoreCase(requestedClass))
	        		{
	        			final Map aliases = new HashMap(/*field name, alias name*/);
						aliases.put("returnedClass", "V1");
						aliases.put("array", "V2");

						List excludeFields = new ArrayList();
						excludeFields.add("sessionId");
						excludeFields.add("failureClass");

						Field[] fields = FailureList.class.getDeclaredFields();
						for (int i = 0; i < fields.length; i++)
						{
							if (!aliases.containsKey(fields[i].getName()))
							{
								excludeFields.add(fields[i].getName());
							}
						}

						Long parent = null;
						ResultList failureClassList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getFailureClass(), null, null, true, 
                                                                                             null, null, 0, 1);
						if (failureClassList != null && failureClassList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) failureClassList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Failure parent " + parent);

						ResultList problemList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getProblemCode(), "PROBLEM", parent, false, 
                                                                                             null, null, 0, 1);
						if (problemList != null && problemList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) problemList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Problem parent " + parent);

						ResultList causeList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), failureListVO.getCauseCode(), "CAUSE", parent, false, 
                                                                                      null, null, 0, 0);
						if (causeList != null && causeList.getTotal() > 0)
						{
							FailureListVO failurelist = (FailureListVO) causeList.getResults().get(0);
							parent = (failurelist.getFailurelist() != null) ? failurelist.getFailurelist() : null;
						}
						logger.debug("Cause parent " + parent);

						ResultList remedyList = failureListDao.findFailureCodeByParent(failureListVO.getSiteid(), null, "REMEDY", parent, false, 
                                                                                       null, null, 0, 0);

						JSONArray list = new JSONArray();
		        		if (remedyList != null && remedyList.getTotal() > 0)
		        		{
		        			logger.debug("searchFailureList type='REMEDY' Total = " + remedyList.getTotal());

		        			for(Iterator itr = remedyList.getResults().iterator(); itr.hasNext(); )
		        			{
		        				FailureListVO failurelist = (FailureListVO) itr.next();
		        				list.add(failurelist.getFailurecode());
		        			}
		        		}
		        		else
		        		{
		        			//if it's empty
		        			list.add("");
		        		}

		        		failureListMessage = MessageFactory.createMessage(MessageType.FILTERRESULT, null, aliases);
		        		failureListMessage.add("returnedClass", new Integer(requestedClass));
		        		failureListMessage.add("array", failureListMessage.filterFields(list, excludeFields));

		        		result = failureListMessage.toJSONString();
	        		}
		        	//transaction.commit();

		        	logger.debug("JSON String = " + result);
	        	}
	        }
		}
        catch(HibernateException hex)
        {
			String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Error stackTrace = " + stacktrace);
        	
        	errorMessage = hex.getMessage();
        }
        catch(Exception e)
		{
			String stacktrace = UMHUtil.getStackTrace(e);
        	logger.error("Encountered Exception = " + stacktrace);
        	
        	errorMessage = e.getMessage();
		}
        finally
        {
        	if (!StringUtils.isEmpty(errorMessage))
        	{
        		//hibernate failure
            	Message failureMessage = MessageFactory.createMessage(MessageType.SERVERNACK, null, null);
            	failureMessage.add("V1", new Integer(message.getMessageType()));
            	failureMessage.add("V2", errorMessage);

            	logError(failureMessage);

            	result = failureMessage.toJSONString();
        	}

        	factory.closeSession();
        }

        return result;
	}

	private String checkTimeOut(DaoFactory factory, String sessionId)
	{
		String result = null;

		try
		{
			PDAParametersDao pdaParametersDao = factory.getPDAParametersDao();
			PDASessionDao pdaSessionDao = factory.getPDASessionDao();

			int sessionDuration = 0;
			PDAParameters pdaParameters = pdaParametersDao.findByParamName(PDAParametersDao.SESSION_DURATION_PARAM, false);
			if (pdaParameters != null && PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaParameters.getIsActive()))
			{
				sessionDuration = (PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaParameters.getNumber1Ind()) && 
						               pdaParameters.getNumber1Value() != null) ? pdaParameters.getNumber1Value().intValue() : 0;
			}

			PDASession pdaSession = pdaSessionDao.findBySessionId(sessionId, false);
			if (pdaSession != null)
			{
				Session session = pdaSessionDao.getSession();
	        	Transaction transaction = session.beginTransaction();

	        	_userid.set(pdaSession.getUsername());
	        	
				//session is_connected = 'N' or null
				//session logout time is not null
				//session current time < duration
	        	int minutes = 0;
	        	if (pdaSession.getAccessTime() != null)
	        	{
	        		minutes = (int) (((System.currentTimeMillis()- pdaSession.getAccessTime().getTime()) / 1000) / 60);
	        	}
	        	
				if (StringUtils.isEmpty(pdaSession.getIsConnected()) || 
					!PDAParametersDao.IS_ACTIVE.equalsIgnoreCase(pdaSession.getIsConnected()) ||
					pdaSession.getLogoutTime() != null ||
					pdaSession.getAccessTime() != null && minutes > sessionDuration )
		        {
					Message sesionExpiredMessage = MessageFactory.createMessage(MessageType.SESSIONTIMEOUT);
					sesionExpiredMessage.add("V1", "Session has expired or inactive, Please login again!.");
		        	result = sesionExpiredMessage.toJSONString();
		        }

				//session still active
				if (StringUtils.isEmpty(result))
				{
					//update the access time
					pdaSession.setAccessTime(new Date());
					pdaSessionDao.makePersistent(pdaSession);

					//delete old session
					pdaSessionDao.deleteSession(sessionDuration * 2);
				}
				transaction.commit();
			}
		}
		catch(ObjectNotFoundException oe)
		{
			String stacktrace = UMHUtil.getStackTrace(oe);
        	logger.error("Encountered ObjectNotFoundException = " + stacktrace);

			//session not found
			Message sesionExpiredMessage = MessageFactory.createMessage(MessageType.SESSIONTIMEOUT);
			sesionExpiredMessage.add("V1", "Session has expired or inactive, Please login again!.");
        	result = sesionExpiredMessage.toJSONString();
		}
		catch(HibernateException hex)
	    {
			String stacktrace = UMHUtil.getStackTrace(hex);
        	logger.error("Encountered HibernateException = " + stacktrace);
	    }
		finally
		{
			//factory.closeSession();
		}

	    return result;
	}

	/**
	 * Checks status change and match with the workflow status.
	 * 
	 * 1. APPR -> ACK -> INPRG -> JOBDONE or FAULTFOUND [for EMAS and TLS]
     * 2. APPR -> ACK -> JOBDONE or FAULTFOUND [for PGS, FCT, CTE, J-EYES]
     * 3. REJECT -> INPRG -> JOBDONE or FAULTFOUND [for EMAS and TLS]
     * 4. REJECT -> JOBDONE or FAULTFOUND [for PGS, FCT, CTE, J-EYES]
     * 5. EOT -> INPRG -> JOBDONE or FAULTFOUND [for EMAS and TLS]
     * 6. EOT -> JOBDONE or FAULTFOUND [for PGS, FCT, CTE, J-EYES]
     * 7. RJEOT -> INPRG -> JOBDONE or FAULTFOUND [for EMAS and TLS]
     * 8. RJEOT -> JOBDONE or FAULTFOUND [for PGS, FCT, CTE, J-EYES]
     * 
     * @param siteid         - the site id
	 * @param currentStatus  - the current workorder status
	 * @param updateStatus   - the updated status from current status
	 * @return true if match
	 */
	private boolean isMatchWorkflowStatus(String siteId, String currentStatus, String updateStatus)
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
								return true;
							}
						}
					}
				}
			}
		}

		return false;
	}

	private void logError(Message message)
	{
		//log SERVERNACK error to the log file
		if (MessageType.SERVERNACK == message.getMessageType())
		{
			String errorMessage = "";
			for(Iterator itr = message.getMessages().iterator(); itr.hasNext();)
			{
				MessageVO messageVO = (MessageVO) itr.next();
				if ("V2".equalsIgnoreCase(messageVO.getKey()))
				{
					errorMessage = (String) messageVO.getValue();
				}
			}

			StringBuffer sb = new StringBuffer();
			sb.append("MessageType["+message.getMessageType()+"]");
			if (!StringUtils.isEmpty((String)_userid.get()))
			{
				sb.append(" UID[" + ((String)_userid.get()) +"]");
			}
			sb.append(" => " + errorMessage);
			logger.error(sb.toString());
		}
	}
}
