package com.webmethods.caf.receiptbatching;

/**
 * Represents a payment returned to SAAS
 * @author John Wynne
 */
public class Payment implements Comparable<Payment>{
	
	private java.lang.String payer_payment_id;
	private java.lang.String payer;
	private java.lang.String payer_ref;
	private java.lang.String amount;
	private java.lang.String award_type;
	private java.lang.String award_type_value;
	private java.lang.String method;
	private java.lang.String method_value;
	private java.lang.String payer_type;
	private java.lang.String payer_value;
	private java.lang.String receipt_type;
	private java.lang.String receipt_type_value;
	private java.lang.String batch_reference;
	private java.lang.String receipt_no; // Used by batch receipts only	
	private java.util.Date payment_date;
	private java.util.Date batch_date;
	
	/**
	 * Overrides constructor
	 * Sets all values to empty strings or null dates 
	 */
	public Payment() {
		super();
		this.reset();		
	}
	
	/**
	 * Overrides constructor
	 * Accepts a Payment object as a parameter
	 * Sets all values to the same as payment 
	 * @param Payment - payment
	 */
	public Payment(Payment payment){
		super();
		payer_payment_id = payment.getPayer_payment_id();
		payer = payment.getPayer();
		payer_ref = payment.getPayer_ref();
		amount = payment.getAmount();
		award_type = payment.getAward_type();
		award_type_value = payment.getAward_type_value();
		method = payment.getMethod();
		method_value = payment.getMethod_value();
		payer_type = payment.getPayer_type();
		payer_value = payment.getPayer_value();
		receipt_type = payment.getReceipt_type();
		receipt_type_value = payment.getReceipt_type_value();
		batch_reference = payment.getBatch_reference();	
		receipt_no = payment.getReceipt_no();
		payment_date = payment.getPayment_date();
		batch_date = payment.getBatch_date();				
	}
	
	/**
	 * Resets all values
	 */
	public void reset(){
		payer_payment_id = "";
		payer = "";
		payer_ref = "";
		amount = "";
		award_type = "";
		award_type_value = "";
		method = "";
		method_value = "";
		payer_type = "";
		payer_value = "";
		receipt_type = "";
		receipt_type_value = "";
		batch_reference = "";	
		receipt_no = "";
		payment_date = null;
		batch_date = null;		
	}		
	
	/**
	 * Gets receipt number
	 * @return String - receipt number
	 */
	public java.lang.String getReceipt_no() {
		return receipt_no;
	}
	
	/**
	 * Sets receipt number
	 * @param String - receipt_no
	 */
	public void setReceipt_no(java.lang.String receipt_no) {
		this.receipt_no = receipt_no;
	}
	
	/**
	 * Gets award type
	 * @return String - award_type_value
	 */
	public java.lang.String getAward_type_value() {
		return award_type_value;
	}
	
	/**
	 * Sets award type
	 * @param String - award_type_value
	 */
	public void setAward_type_value(java.lang.String award_type_value) {
		this.award_type_value = award_type_value;
	}
	
	/**
	 * Get payer payment id
	 * @return String payer_payment_id
	 */
	public java.lang.String getPayer_payment_id() {
		return payer_payment_id;
	}
	
	/**
	 * Set payer payment id
	 * @param String - payer_payment_id
	 */
	public void setPayer_payment_id(java.lang.String payer_payment_id) {
		this.payer_payment_id = payer_payment_id;
	}
	
	/**
	 * Gets payer
	 * @return String - payer
	 */
	public java.lang.String getPayer() {
		return payer;
	}
	
	/**
	 * Sets payer
	 * @param String - payer
	 */
	public void setPayer(java.lang.String payer) {
		this.payer = payer;
	}
	
	/**
	 * Gets payer reference
	 * @return String - payer_ref
	 */
	public java.lang.String getPayer_ref() {
		return payer_ref;
	}
	
	/**
	 * Set payer reference
	 * @param String - payer_ref
	 */
	public void setPayer_ref(java.lang.String payer_ref) {
		this.payer_ref = payer_ref;
	}
	
	/**
	 * Get amount
	 * @return String - amount
	 */
	public java.lang.String getAmount() {
		return amount;
	}
	
	/**
	 * Set amount
	 * @param String - amount
	 */
	public void setAmount(java.lang.String amount) {
		this.amount = amount;
	}
	
	/**
	 * Get award type
	 * @return String - award_type
	 */
	public java.lang.String getAward_type() {
		return award_type;
	}
	
	/**
	 * Set award type
	 * @param award_type
	 */
	public void setAward_type(java.lang.String award_type) {
		this.award_type = award_type;
	}
	
	/**
	 * Gets method
	 * @return String - method
	 */
	public java.lang.String getMethod() {
		return method;
	}
	
	/**
	 * Set the method
	 * @param String -  method
	 */
	public void setMethod(java.lang.String method) {
		this.method = method;
	}
	
	/**
	 * Get the method value
	 * @return String - method_value
	 */
	public java.lang.String getMethod_value() {
		return method_value;
	}
	
	/**
	 * Set the method value
	 * @param String - method_value
	 */
	public void setMethod_value(java.lang.String method_value) {
		this.method_value = method_value;
	}
	
	/**
	 * Get payer type
	 * @return String - payer_type
	 */
	public java.lang.String getPayer_type() {
		return payer_type;
	}
	
	/**
	 * Set the the payer type
	 * @param String - payer_type
	 */
	public void setPayer_type(java.lang.String payer_type) {
		this.payer_type = payer_type;
	}
	
	/**
	 * Get payer value
	 * @return String - payer_value
	 */
	public java.lang.String getPayer_value() {
		return payer_value;
	}
	
	/**
	 * Set payer value
	 * @param String - payer_value
	 */
	public void setPayer_value(java.lang.String payer_value) {
		this.payer_value = payer_value;
	}
	
	/**
	 * Get receipt type
	 * @return String - receipt_type
	 */
	public java.lang.String getReceipt_type() {
		return receipt_type;
	}
	
	/**
	 * Set receipt type
	 * @param String - receipt_type
	 */
	public void setReceipt_type(java.lang.String receipt_type) {
		this.receipt_type = receipt_type;
	}
	
	/**
	 * Get receipt type value
	 * @return String - receipt_type_value
	 */
	public java.lang.String getReceipt_type_value() {
		return receipt_type_value;
	}
	
	/**
	 * Set receipt type value
	 * @param String - receipt_type_value
	 */
	public void setReceipt_type_value(java.lang.String receipt_type_value) {
		this.receipt_type_value = receipt_type_value;
	}
	
	/**
	 * Get batch reference
	 * @return String - batch_reference
	 */
	public java.lang.String getBatch_reference() {
		return batch_reference;
	}
	
	/**
	 * Set batch reference
	 * @param String - batch_reference
	 */
	public void setBatch_reference(java.lang.String batch_reference) {
		this.batch_reference = batch_reference;
	}
	
	/**
	 * Get payment date
	 * @return Date - payment_date
	 */
	public java.util.Date getPayment_date() {
		return payment_date;
	}
	
	/**
	 * Set payment date
	 * @param Date - payment_date
	 */
	public void setPayment_date(java.util.Date payment_date) {		
		this.payment_date = payment_date;
	}
	
	/**
	 * Get batch date
	 * @return Date - batch_date
	 */
	public java.util.Date getBatch_date() {
		return batch_date;
	}
	
	/**
	 * Set batch date 
	 * @param Date - batch_date
	 */
	public void setBatch_date(java.util.Date batch_date) {
		this.batch_date = batch_date;
	}
	
	/**
	 * Compares the payment object
	 * Required to implement the comparable interface
	 */
	public int compareTo(Payment obj) {
		
		if (obj.getPayment_date() == null){
			return 0;
		} else {			
			if (this.getPayment_date() == null){
				return 0;
			} else {								
				return this.getPayment_date().compareTo(obj.getPayment_date());				
			}						
		}			
	
	}
}
