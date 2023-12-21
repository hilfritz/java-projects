package umh.pda.message.impl;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang.WordUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.dao.vo.FailureCodeVO;
import umh.dao.vo.InterfaceVO;
import umh.parser.JSONMessage;
import umh.parser.JSONMessageFactory;
import umh.pda.message.MessageFormat;
import umh.pda.message.MessageVO;

public class FailureCodeMessage extends MessageFormat 
{
	private static Log logger = LogFactory.getLog(FailureCodeMessage.class);

	public FailureCodeMessage(int messageType, InterfaceVO messageClass, Map aliases)
	{
		super(messageType, messageClass, aliases);
	}

	public String toJSONString() 
	{
		JSONMessage jsonMessage = JSONMessageFactory.getInstance().create();

		if (getMessageVO() != null)
		{
			try
			{
				FailureCodeVO userLogin = (FailureCodeVO) getMessageVO();

				Method[] method = FailureCodeVO.class.getMethods();
				for(int i = 0; i < method.length; i++)
				{
					if(method[i].getName().startsWith("get") && !method[i].getName().equalsIgnoreCase("getClass")) 
					{
						Field privateStringField = FailureCodeVO.class.getDeclaredField(WordUtils.uncapitalize(method[i].getName().substring(3)));
						jsonMessage.createMapObject(privateStringField.getName(), method[i].invoke(userLogin, null));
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
