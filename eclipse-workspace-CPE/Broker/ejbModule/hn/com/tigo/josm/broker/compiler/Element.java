package hn.com.tigo.josm.broker.compiler;

import java.util.LinkedList;

import javax.xml.bind.JAXBElement;

import hn.com.tigo.josm.common.bpmn.semantic.TFlowElement;

/**
 * The class Element contains the <Usage of this class> for Broker project.
 *
 * @author Igor Zeleaya
 * @version 1.0.0
 * @since Jul 6, 2017
 */
public class Element {

	/** The childs. */
	private LinkedList<Element> _childs;

	/** The weight. */
	private int _weight;

	/** The flow element. */
	private JAXBElement<? extends TFlowElement> _flowElement;

	/** The visited. */
	private boolean visited;

	/**
	 * Instantiates a new element.
	 */
	public Element() {
		_childs = new LinkedList<Element>();
		_weight = 1;
	}

	/**
	 * Adds the child.
	 *
	 * @param childElement
	 *            the child element
	 */
	public void addChild(Element childElement) {
		_childs.add(childElement);
		_weight += childElement.getWeight();
	}

	/**
	 * Removes the child.
	 *
	 * @return the element
	 */
	public Element removeChild() {
		Element child = null;
		if (!_childs.isEmpty()) {
			child = _childs.remove();
		}
		return child;
	}

	/**
	 * Gets the total childs.
	 *
	 * @return the total childs
	 */
	public int getTotalChilds() {
		return _childs.size();
	}

	/**
	 * Gets the weight.
	 *
	 * @return the weight
	 */
	public int getWeight() {
		return _weight;
	}

	/**
	 * Sets the weight.
	 *
	 * @param weight
	 *            the new weight
	 */
	public void setWeight(int weight) {
		this._weight = weight;
	}

	/**
	 * Gets the flow element.
	 *
	 * @return the flow element
	 */
	public JAXBElement<? extends TFlowElement> getFlowElement() {
		return _flowElement;
	}

	/**
	 * Sets the flow element.
	 *
	 * @param _flowElement
	 *            the new flow element
	 */
	public void setFlowElement(JAXBElement<? extends TFlowElement> _flowElement) {
		this._flowElement = _flowElement;
	}

	/**
	 * Checks if is visited.
	 *
	 * @return true, if is visited
	 */
	public boolean isVisited() {
		return visited;
	}

	/**
	 * Sets the visited.
	 *
	 * @param visited
	 *            the new visited
	 */
	public void setVisited(final boolean visited) {
		this.visited = visited;
	}

}
