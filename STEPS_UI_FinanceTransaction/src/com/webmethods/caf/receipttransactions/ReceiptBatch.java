package com.webmethods.caf.receipttransactions;

public class ReceiptBatch extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String batchReference;
 	private java.util.Date batchDate;	
	
	public java.lang.String getBatchReference() {
		return batchReference;
	}

	public void setBatchReference(java.lang.String batchReference) {
		this.batchReference = batchReference;
	}

	public java.util.Date getBatchDate() {
		return batchDate;
	}

	public void setBatchDate(java.util.Date batchDate) {
		this.batchDate = batchDate;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBatchDate(null);
    	this.setBatchReference("");    
    };
}