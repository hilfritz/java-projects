import java.util.Vector;


public abstract class Node 
{
	protected Vector nodes = new Vector();
	
	protected Node addNode(Node node)
	{
		nodes.add(node);
		return this;
	}

	protected Node getFirstNode()
	{
		return (Node) nodes.firstElement();
	}

	protected Node getLastNode()
	{
		return (Node) nodes.lastElement();
	}

	protected Node getLatest(int x)
	{
		int i = 0;
		Node n = getLastNode();
		while (n != null && !n.getNodes().isEmpty() && i < x)
		{
			n = n.getLastNode();
			i++;
		}
		
		return n;
	}

	protected Vector getNodes()
	{
		return this.nodes;
	}
}
