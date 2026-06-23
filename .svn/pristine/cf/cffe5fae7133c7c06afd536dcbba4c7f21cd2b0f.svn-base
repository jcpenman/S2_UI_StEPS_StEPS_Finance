package com.webmethods.caf.receipttransactions;

import java.util.ArrayList;

public class ReceiptSearchResults extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ArrayList<com.webmethods.caf.receipttransactions.ReceiptTransaction> receiptTransactions = null;
	private static final String[][] RECEIPTTRANSACTION_PROPERTY_BINDINGS = new String[][] {};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getReceiptTransactions().clear();
    }

	public ArrayList<com.webmethods.caf.receipttransactions.ReceiptTransaction> getReceiptTransactions()  {
		if (receiptTransactions == null) {
			receiptTransactions = new java.util.ArrayList<com.webmethods.caf.receipttransactions.ReceiptTransaction>();
		}
	
	    resolveDataBinding(RECEIPTTRANSACTION_PROPERTY_BINDINGS, receiptTransactions, "receiptTransactions", false, false);
		return receiptTransactions;
	}	
	
	public void setReceiptTransactions(java.util.ArrayList<com.webmethods.caf.receipttransactions.ReceiptTransaction> paymentTransactions)  {
		this.receiptTransactions = paymentTransactions;
	};
}