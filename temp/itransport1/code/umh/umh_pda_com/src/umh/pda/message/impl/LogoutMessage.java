package umh.pda.message.impl;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang.WordUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.dao.vo.InterfaceVO;
import umh.dao.vo.PDASessionVO;
import umh.parser.JSONMessage;
import umh.parser.JSONMessageFactory;
import umh.pda.message.MessageFormat;
import umh.pda.message.MessageVO;

/**
 * This class is used to handle logout request from the PDA client
 * 
 * @author suharman.djaja
 *
 */
public class LogoutMessage extends MessageFormat 
{
	private static Log logger = LogFactory.getLog(LogoutMessage.class);

	public LogoutMessage(int messageType, InterfaceVO messageVO, Map aliases)
	{
		super(messageType, messageVO, aliases);
	}

	public String toJSONString()
	{
		return toJSONString(null);
	}

	public String toJSONString(Map aliases)
	{
		JSONMessage jsonMessage = JSONMessageFactory.getInstance().create();
		jsonMessage.clearArray();
		
		if (getMessageVO() != null)
		{
			try
			{
				PDASessionVO pdaSession = (PDASessionVO) getMessageVO();

				Method[] method = PDASessionVO.class.getMethods();
				for(int i = 0; i < method.length; i++)
				{
					if(method[i].getName().startsWith("get") && !method[i].getName().equalsIgnoreCase("getClass")) 
					{
						Field privateStringField = PDASessionVO.class.getDeclaredField(WordUtils.uncapitalize(method[i].getName().substring(3)));
						jsonMessage.createMapObject(privateStringField.getName(), method[i].invoke(pdaSession, null));
					}
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}

		for(Iterator itr = getMessages().iterator(); itr.hasNext(); )
		{
			MessageVO messageVO = (MessageVO) itr.next();
			jsonMessage.createMapObject(messageVO.getKey(), messageVO.getValue());
		}

		return toFinalJSONString(jsonMessage);
	}

}
