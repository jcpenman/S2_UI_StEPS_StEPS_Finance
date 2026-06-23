package com.webmethods.caf.receipttransactions;

public class ReceiptSearchCriteria extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.receipttransactions.Receipt receipt = null;
	private static final String[][] RECEIPT_PROPERTY_BINDINGS = new String[][] {};

	private com.webmethods.caf.receipttransactions.ReceiptBatch receiptBatch = null;
	private static final String[][] RECEIPTBATCH_PROPERTY_BINDINGS = new String[][] {};
	
	private com.webmethods.caf.receipttransactions.ReceiptPayee receiptPayee = null;
	private static final String[][] RECEIPTPAYEE_PROPERTY_BINDINGS = new String[][] {};
	private java.lang.String maximumNoOfRecords;	
	
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getReceiptBatch().release();
    	this.getReceiptPayee().release();
    	this.getReceipt().release();
    }

	public com.webmethods.caf.receipttransactions.ReceiptBatch getReceiptBatch() {
		if (receiptBatch == null) {
			receiptBatch = new com.webmethods.caf.receipttransactions.ReceiptBatch();
		}
	
	    resolveDataBinding(RECEIPTBATCH_PROPERTY_BINDINGS, receiptBatch, "receiptBatch", false, false);						
		return receiptBatch;
	}

	public com.webmethods.caf.receipttransactions.ReceiptPayee getReceiptPayee() {
		if (receiptPayee == null) {
			receiptPayee = new com.webmethods.caf.receipttransactions.ReceiptPayee();
		}
	
	    resolveDataBinding(RECEIPTPAYEE_PROPERTY_BINDINGS, receiptPayee, "receiptPayee", false, false);								
		return receiptPayee;
	}

	public com.webmethods.caf.receipttransactions.Receipt getReceipt()  {
		if (receipt == null) {
			receipt = new com.webmethods.caf.receipttransactions.Receipt();
		}
	
	    resolveDataBinding(RECEIPT_PROPERTY_BINDINGS, receipt, "receipt", false, false);
		return receipt;
	}

	public java.lang.String getMaximumNoOfRecords()  {
		
		return maximumNoOfRecords;
	}

	public void setMaximumNoOfRecords(java.lang.String maximumNoOfRecords)  {
		this.maximumNoOfRecords = maximumNoOfRecords;
	};
}