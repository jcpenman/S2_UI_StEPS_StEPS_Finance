package com.webmethods.caf.receiptbatching;

/**
 * Holds the Payment object that represents an individual payment returned.  
 * Relates the the add receipt panel on the port-let 
 * @author John Wynne
 *
 */
public class AddReceipt extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private Payment payment = new Payment();
	
	/**
	 * Returns Payment object
	 * @return Payment
	 */
	public Payment getPayment() {
		return payment;
	}

	/**
	 * Sets a Payment object 
	 * @param payment
	 */
	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {    
    	payment.reset();
    };	

}