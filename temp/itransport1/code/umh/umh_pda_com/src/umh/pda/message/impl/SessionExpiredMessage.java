package umh.pda.message.impl;

import java.util.Iterator;

import umh.parser.JSONMessage;
import umh.parser.JSONMessageFactory;
import umh.pda.message.MessageFormat;
import umh.pda.message.MessageVO;

public class SessionExpiredMessage extends MessageFormat 
{
	public SessionExpiredMessage()
	{
		super();
	}

	public SessionExpiredMessage(int messageType)
	{
		super(messageType);
	}

	public String toJSONString()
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
