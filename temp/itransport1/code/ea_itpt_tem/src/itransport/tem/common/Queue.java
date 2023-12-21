package itransport.tem.common;

import java.util.Vector;

public class Queue {

	private Vector qVtr;
	
	public Queue() {
		qVtr = new Vector();
	}

	public void add(Object obj) {
		synchronized (qVtr) {
			qVtr.add(obj);
		}
	}

	public Object get() {
		Object obj2;
		synchronized (qVtr) {
			if (qVtr.isEmpty()) {
				Object obj1 = null;
				return obj1;
			}
			Object obj = qVtr.get(0);
			qVtr.remove(0);
			obj2 = obj;
		}
		return obj2;
	}

	public int getSize() {
		int theSize;
		synchronized (qVtr) {
			theSize = qVtr.size();
		}
		return theSize;
	}

	public void clear() {
		synchronized (qVtr) {
			qVtr.clear();
		}
	}

	public Vector getVector() {
		return qVtr;
	}

}