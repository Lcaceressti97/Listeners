/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.model;

import java.io.Serializable;

import hn.com.tigo.component.datatransferresponse.v1.DataTransferDetail;

/**
 * Dto used to store the current icon and action of a data transfer detail
 * object.
 *
 * @author Gary González Zepeda
 * @version 1.0
 * @since 15/04/2016 15:41:50
 *
 */
public class DataTransferModel extends DataTransferDetail implements Serializable{

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
     * Attribute that determine the name of the button action depending of what
     * state does the record has.
     */
    private String actionButton;

    /**
     * Attribute that determine the name of the button icon depending of what
     * state does the record has.
     */
    private String icon;

    /**
     * Attribute that determine the tooltip key of the current button.
     */
    private String actionButtonTooltip;

    /**
     * Creates a new instance of DataTransferModel.
     */
    public DataTransferModel() {
    }

    /**
     * Gets the action button name of the model.
     *
     * @return the button name.
     */
    public String getActionButton() {
        return actionButton;
    }

    /**
     * Sets the button name of the model.
     *
     * @param actionButton defines the action of the button(Check, Pass,
     * RollBack).
     */
    public void setActionButton(final String actionButton) {
        this.actionButton = actionButton;
    }

    /**
     * Gets the icon name of the model.
     *
     * @return the button icon name.
     */
    public String getIcon() {
        return icon;
    }

    /**
     * Sets the button icon name of the model.
     *
     * @param icon defines the icon of the button depending of its type.
     */
    public void setIcon(final String icon) {
        this.icon = icon;
    }

    /**
     * Gets the tooltip key for the current button.
     *
     * @return the actionButtonTooltip
     */
    public String getActionButtonTooltip() {
        return actionButtonTooltip;
    }

    /**
     * Sets the tooltip key for the current button.
     *
     * @param actionButtonTooltip the actionButtonTooltip to set
     */
    public void setActionButtonTooltip(final String actionButtonTooltip) {
        this.actionButtonTooltip = actionButtonTooltip;
    }
}
