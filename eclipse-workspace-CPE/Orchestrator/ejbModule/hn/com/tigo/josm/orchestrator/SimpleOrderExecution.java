package hn.com.tigo.josm.orchestrator;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.order.OrderRequestDetail;

/**
 * SimpleOrderExecution.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 5/03/2015 09:20:58 AM 2015
 */
public class SimpleOrderExecution {

	/** Attribute that determine the _main block field. */
	private AbstractElement _mainBlock;
	
	/** Attribute that determine the _order detail field. */
	private OrderRequestDetail _orderDetail;
	
	/**
	 * Instantiates a new simple order execution.
	 */
	public SimpleOrderExecution(){
		
	}
	
	/**
	 * Instantiates a new simple order execution.
	 *
	 * @param mainBlock the main block
	 * @param orderDetail the order detail
	 */
	public SimpleOrderExecution(final AbstractElement mainBlock, final OrderRequestDetail orderDetail) {
		super();
		this._mainBlock = mainBlock;
		this._orderDetail = orderDetail;
	}



	/**
	 * Gets the main block.
	 *
	 * @return the main block
	 */
	public AbstractElement getMainBlock() {
		return _mainBlock;
	}

	/**
	 * Sets the main block.
	 *
	 * @param mainBlock the new main block
	 */
	public void setMainBlock(final AbstractElement mainBlock) {
		this._mainBlock = mainBlock;
	}

	/**
	 * Gets the order detail.
	 *
	 * @return the order detail
	 */
	public OrderRequestDetail getOrderDetail() {
		return _orderDetail;
	}

	/**
	 * Sets the order detail.
	 *
	 * @param orderDetail the new order detail
	 */
	public void setOrderDetail(final OrderRequestDetail orderDetail) {
		this._orderDetail = orderDetail;
	}

}
