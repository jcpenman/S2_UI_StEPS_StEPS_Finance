package com.webmethods.caf.receipttransactions;

public class Receipt extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String receiptId;
	private java.lang.String amount;
	private java.lang.String method;
 	private java.util.Date dateReceived;
 	private java.lang.String type;	
	private java.lang.String status;	
	
	public java.lang.String getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(java.lang.String receiptId) {		
		this.receiptId = receiptId;
	}

	public java.lang.String getAmount() {
		return amount;
	}

	public void setAmount(java.lang.String amount) {
		this.amount = amount;
	}

	public java.lang.String getMethod() {
		return method;
	}

	public void setMethod(java.lang.String method) {
		this.method = method;
	}

	public java.util.Date getDateReceived() {
		return dateReceived;
	}

	public void setDateReceived(java.util.Date dateReceived) {
		this.dateReceived = dateReceived;
	}

	public java.lang.String getType() {
		return type;
	}

	public void setType(java.lang.String type) {
		this.type = type;
	}

	public java.lang.String getStatus() {
		return status;
	}

	public void setStatus(java.lang.String status) {
		this.status = status;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setAmount("");
    	this.setDateReceived(null);
    	this.setMethod("");
    	this.setReceiptId("");
    	this.setStatus("");
    	this.setType("");    
    };
}