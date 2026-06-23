package com.webmethods.caf.paymenttransactions;

public class PaymentTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

    private String payeePaymentId;
	private String payeeReference;
	private String payeeName;
	private String payeeType;
	private String amount;
	private String method;
	private String paidDate;
	private String dateReturned;
	private String status;
	private String batchReference;
	private String processDate;	
		
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setAmount("");
    	this.setBatchReference("");
    	this.setDateReturned("");
    	this.setMethod("");
    	this.setPaidDate("");
    	this.setPayeeName("");
    	this.setPayeePaymentId("");
    	this.setPayeeReference("");
    	this.setPayeeType("");
    	this.setProcessDate("");
    	this.setStatus("");
    };
    
	/**
	 * @return the payeePaymentId
	 */
	public String getPayeePaymentId() {
		return payeePaymentId;
	}
	/**
	 * @param payeePaymentId the payeePaymentId to set
	 */
	public void setPayeePaymentId(String payeePaymentId) {
		this.payeePaymentId = payeePaymentId;
	}
	/**
	 * @return the payeeReference
	 */
	public String getPayeeReference() {
		return payeeReference;
	}
	/**
	 * @param payeeReference the payeeReference to set
	 */
	public void setPayeeReference(String payeeReference) {
		this.payeeReference = payeeReference;
	}
	/**
	 * @return the payeeName
	 */
	public String getPayeeName() {
		return payeeName;
	}
	/**
	 * @param payeeName the payeeName to set
	 */
	public void setPayeeName(String payeeName) {
		this.payeeName = payeeName;
	}
	/**
	 * @return the payeeType
	 */
	public String getPayeeType() {
		return payeeType;
	}
	/**
	 * @param payeeType the payeeType to set
	 */
	public void setPayeeType(String payeeType) {
		this.payeeType = payeeType;
	}
	/**
	 * @return the amount
	 */
	public String getAmount() {
		return amount;
	}
	/**
	 * @param amount the amount to set
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}
	/**
	 * @return the method
	 */
	public String getMethod() {
		return method;
	}
	/**
	 * @param method the method to set
	 */
	public void setMethod(String method) {
		this.method = method;
	}
	/**
	 * @return the paidDate
	 */
	public String getPaidDate() {
		return paidDate;
	}
	/**
	 * @param paidDate the paidDate to set
	 */
	public void setPaidDate(String paidDate) {
		this.paidDate = paidDate;
	}
	/**
	 * @return the dateReturned
	 */
	public String getDateReturned() {
		return dateReturned;
	}
	/**
	 * @param dateReturned the dateReturned to set
	 */
	public void setDateReturned(String dateReturned) {
		this.dateReturned = dateReturned;
	}
	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	/**
	 * @return the batchReference
	 */
	public String getBatchReference() {
		return batchReference;
	}
	/**
	 * @param batchReference the batchReference to set
	 */
	public void setBatchReference(String batchReference) {
		this.batchReference = batchReference;
	}
	/**
	 * @return the processDate
	 */
	public String getProcessDate() {
		return processDate;
	}
	/**
	 * @param processDate the processDate to set
	 */
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}
}