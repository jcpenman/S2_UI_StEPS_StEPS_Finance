package com.webmethods.caf.receiptbatching;

/**
 * Defines the variables used to search payee_payment table
 * Defines the maximum number of results that can be returned by the search  
 * @author John Wynne
 */
public class SearchCriteria extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String payerRefId = "";
	private java.lang.String payerPaymentId = "";
	private java.lang.String amount = "";
	private java.lang.String method = "";
	private final java.lang.String MAXNOOFRECORDS = "300"; // defines the maximum number of records that can be returned
	private java.util.Date paymentDate;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	payerRefId = "";
    	payerPaymentId = "";
    	amount = "";
    	method = "";
    	paymentDate = null;    
    }

    /**
     * Get payer reference id
     * @return String - payerRefId
     */
	public java.lang.String getPayerRefId()  {		
		return payerRefId;
	}

	/**
	 * Set payer reference id
	 * @param String - payerRefId
	 */
	public void setPayerRefId(java.lang.String payerRefId)  {
		this.payerRefId = payerRefId;
	}

	/**
	 * Get payer payment id
	 * @return String - payerPaymentId
	 */
	public java.lang.String getPayerPaymentId()  {		
		return payerPaymentId;
	}

	/**
	 * Set payer payment id
	 * @param String - payerPaymentId
	 */
	public void setPayerPaymentId(java.lang.String payerPaymentId)  {
		this.payerPaymentId = payerPaymentId;
	}

	/**
	 * Get amount
	 * @return String - amount 
	 */
	public java.lang.String getAmount()  {
		
		return amount;
	}

	/**
	 * Set amount
	 * @param String - amount
	 */
	public void setAmount(java.lang.String amount)  {
		this.amount = amount;
	}

	/**
	 * Get method
	 * @return String method
	 */
	public java.lang.String getMethod()  {		
		return method;
	}

	/**
	 * Set method
	 * @param String - method
	 */
	public void setMethod(java.lang.String method)  {
		this.method = method;
	}

	/**
	 * Get maximum number of records allowed to be returned 
	 * @return String - MAXNOOFRECORDS
	 */
	public java.lang.String getMaxNoOfRecords()  {
		
		return MAXNOOFRECORDS;
	}

	/**
	 * Get payment date 
	 * @return Date - paymentDate
	 */
	public java.util.Date getPaymentDate()  {
		
		return paymentDate;
	}

	/**
	 * Set payment date 
	 * @param Date - paymentDate
	 */
	public void setPaymentDate(java.util.Date paymentDate)  {
		this.paymentDate = paymentDate;
	};
}