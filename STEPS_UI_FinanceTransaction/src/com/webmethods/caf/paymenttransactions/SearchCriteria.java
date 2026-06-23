package com.webmethods.caf.paymenttransactions;

public class SearchCriteria extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.paymenttransactions.Payee payee = null;
	private static final String[][] PAYEE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.paymenttransactions.Payment payment = null;
	private static final String[][] PAYMENT_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.paymenttransactions.Batch batch = null;
	private static final String[][] BATCH_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String maxNoOfResults;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getBatch().release();
    	this.getPayee().release();
    	this.getPayment().release();    
    }

	public com.webmethods.caf.paymenttransactions.Payee getPayee()  {
		if (payee == null) {
		    payee = (com.webmethods.caf.paymenttransactions.Payee)resolveExpression("#{Payee}");
		}
	
	    resolveDataBinding(PAYEE_PROPERTY_BINDINGS, payee, "payee", false, false);
		return payee;
	}

	public com.webmethods.caf.paymenttransactions.Payment getPayment()  {
		if (payment == null) {
		    payment = (com.webmethods.caf.paymenttransactions.Payment)resolveExpression("#{Payment}");
		}
	
	    resolveDataBinding(PAYMENT_PROPERTY_BINDINGS, payment, "payment", false, false);
		return payment;
	}

	public com.webmethods.caf.paymenttransactions.Batch getBatch()  {
		if (batch == null) {
		    batch = (com.webmethods.caf.paymenttransactions.Batch)resolveExpression("#{Batch}");
		}
	
	    resolveDataBinding(BATCH_PROPERTY_BINDINGS, batch, "batch", false, false);
		return batch;
	}

	public java.lang.String getMaxNoOfResults()  {
		
		return maxNoOfResults;
	}

	public void setMaxNoOfResults(java.lang.String maxNoOfResults)  {
		this.maxNoOfResults = maxNoOfResults;
	};
}