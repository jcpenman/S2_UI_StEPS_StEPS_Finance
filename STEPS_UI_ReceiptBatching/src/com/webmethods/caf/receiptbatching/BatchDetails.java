package com.webmethods.caf.receiptbatching;

/**
 * Holds details of the batch reference, date, total and receipt type. 
 * Relates the the batch details panel on the port-let 
 * @author John Wynne
 *
 */
public class BatchDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String batchReference;
	private java.lang.String batchTotal;
	private java.lang.String receiptType;
	private java.util.Date batchDate;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	batchReference = "";
    	batchTotal = "";
    	receiptType = "";
    	batchDate = null;
    } 

    /**
     * Get batch reference
     * @return String - Batch Reference
     */
	public java.lang.String getBatchReference()  {
		
		return batchReference;
	}

	/**
	 * Sets the batch reference
	 * @param String - batchReference
	 */
	public void setBatchReference(java.lang.String batchReference)  {
		this.batchReference = batchReference;
	}

	/**
	 * Get the batch total
	 * @return String - batchTotal
	 */
	public java.lang.String getBatchTotal()  {
		
		return batchTotal;
	}

	/**
	 * Set the batch total
	 * @param String - batchTotal
	 */
	public void setBatchTotal(java.lang.String batchTotal)  {
		this.batchTotal = batchTotal;
	}

	/**
	 * Gets the receipt type
	 * @return String - receiptType
	 */
	public java.lang.String getReceiptType()  {
		
		return receiptType;
	}

	/**
	 * Sets the receipt type
	 * @param receiptType
	 */
	public void setReceiptType(java.lang.String receiptType)  {
		this.receiptType = receiptType;
	}

	/**
	 * Gets the batch date
	 * @return String - batchDate
	 */
	public java.util.Date getBatchDate()  {
		
		return batchDate;
	}

	/**
	 * Set the batch date
	 * @param String - batchDate
	 */
	public void setBatchDate(java.util.Date batchDate)  {
		this.batchDate = batchDate;
	};
}