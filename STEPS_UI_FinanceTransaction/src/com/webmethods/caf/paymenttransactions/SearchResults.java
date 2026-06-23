package com.webmethods.caf.paymenttransactions;

public class SearchResults extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.paymenttransactions.PaymentTransaction> paymentTransactions = null;
	private static final String[][] PAYMENTTRANSACTIONS_PROPERTY_BINDINGS = new String[][] {};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getPaymentTransactions().clear();    
    }

	public java.util.ArrayList<PaymentTransaction> getPaymentTransactions()  {
		if (paymentTransactions == null) {
			paymentTransactions = new java.util.ArrayList<com.webmethods.caf.paymenttransactions.PaymentTransaction>();
		}
	
	    resolveDataBinding(PAYMENTTRANSACTIONS_PROPERTY_BINDINGS, paymentTransactions, "paymentTransactions", false, false);
		return paymentTransactions;
	}

	public void setPaymentTransactions(java.util.ArrayList<com.webmethods.caf.paymenttransactions.PaymentTransaction> paymentTransactions)  {
		this.paymentTransactions = paymentTransactions;
	};
}