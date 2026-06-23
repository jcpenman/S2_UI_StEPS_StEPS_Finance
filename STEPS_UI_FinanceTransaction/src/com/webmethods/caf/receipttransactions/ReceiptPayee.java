package com.webmethods.caf.receipttransactions;

public class ReceiptPayee extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String payeeId;
	private java.lang.String payeeName;
	private java.lang.String payeeType;	
	
	public java.lang.String getPayeeId() {
		return payeeId;
	}

	public void setPayeeId(java.lang.String payeeId) {
		this.payeeId = payeeId;
	}

	public java.lang.String getPayeeName() {
		return payeeName;
	}

	public void setPayeeName(java.lang.String payeeName) {
		this.payeeName = payeeName;
	}

	public java.lang.String getPayeeType() {
		return payeeType;
	}

	public void setPayeeType(java.lang.String payeeType) {
		this.payeeType = payeeType;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setPayeeId("");
    	this.setPayeeName("");
    	this.setPayeeType("");
    };
}