package com.webmethods.caf.receipttransactions;

public class ReceiptTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

    private String receiptId;
	private String payeeReference;
    private String payeeName;
	private String payeeType;	
    private String amount;
	private String method;
	private String dateReceived;
	private String batchDate;
	private String receiptType;		
	private String status;
	private String batchReference;	
	private String lastUpdatedBy;
	private String lastUpdatedOn;

	public String getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(String receiptId) {
		this.receiptId = receiptId;
	}

	public String getPayeeReference() {
		return payeeReference;
	}

	public void setPayeeReference(String payeeReference) {
		this.payeeReference = payeeReference;
	}

	public String getPayeeName() {
		return payeeName;
	}

	public void setPayeeName(String payeeName) {
		this.payeeName = payeeName;
	}

	public String getPayeeType() {
		return payeeType;
	}

	public void setPayeeType(String payeeType) {
		this.payeeType = payeeType;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getDateReceived() {
		return dateReceived;
	}

	public void setDateReceived(String dateReceived) {
		this.dateReceived = dateReceived;
	}

	public String getBatchDate() {
		return batchDate;
	}

	public void setBatchDate(String batchDate) {
		this.batchDate = batchDate;
	}

	public String getReceiptType() {
		return receiptType;
	}

	public void setReceiptType(String receiptType) {
		this.receiptType = receiptType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBatchReference() {
		return batchReference;
	}

	public void setBatchReference(String batchReference) {
		this.batchReference = batchReference;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public String getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(String lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setAmount("");
    	this.setDateReceived("");
    	this.setMethod("");
    	this.setReceiptId("");
    	this.setStatus("");    
    	this.setPayeeName("");
    	this.setPayeeType("");
    	this.setBatchDate("");
    	this.setBatchReference("");
    }

}