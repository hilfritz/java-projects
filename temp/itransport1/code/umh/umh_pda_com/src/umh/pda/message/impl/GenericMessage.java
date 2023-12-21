package umh.pda.message.impl;

import java.util.Iterator;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.parser.JSONMessage;
import umh.parser.JSONMessageFactory;
import umh.pda.message.MessageFormat;
import umh.pda.message.MessageVO;

public class GenericMessage extends MessageFormat 
{
	private static Log logger = LogFactory.getLog(GenericMessage.class);

	public GenericMessage()
	{
		super();
	}

	public GenericMessage(int messageType)
	{
		super(messageType);
	}

	public String toJSONString() 
	{
		return toJSONString(null);
	}

	public String toJSONString(Map aliases)
	{
		JSONMessage jsonMessage = JSONMessageFactory.getInstance().create();

		for(Iterator itr = getMessages().iterator(); itr.hasNext(); )
		{
			MessageVO messageVO = (MessageVO) itr.next();
			jsonMessage.createMapObject(messageVO.getKey(), messageVO.getValue());
		}

		return toFinalJSONString(jsonMessage);
	}
}
