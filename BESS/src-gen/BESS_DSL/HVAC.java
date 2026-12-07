/**
 */
package BESS_DSL;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>HVAC</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.HVAC#getCoolingCapacityKW <em>Cooling Capacity KW</em>}</li>
 *   <li>{@link BESS_DSL.HVAC#getCoolingType <em>Cooling Type</em>}</li>
 *   <li>{@link BESS_DSL.HVAC#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getHVAC()
 * @model
 * @generated
 */
public interface HVAC extends Equipment {
	/**
	 * Returns the value of the '<em><b>Cooling Capacity KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cooling Capacity KW</em>' attribute.
	 * @see #setCoolingCapacityKW(double)
	 * @see BESS_DSL.BESSPackage#getHVAC_CoolingCapacityKW()
	 * @model
	 * @generated
	 */
	double getCoolingCapacityKW();

	/**
	 * Sets the value of the '{@link BESS_DSL.HVAC#getCoolingCapacityKW <em>Cooling Capacity KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cooling Capacity KW</em>' attribute.
	 * @see #getCoolingCapacityKW()
	 * @generated
	 */
	void setCoolingCapacityKW(double value);

	/**
	 * Returns the value of the '<em><b>Cooling Type</b></em>' attribute.
	 * The literals are from the enumeration {@link BESS_DSL.CoolingType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cooling Type</em>' attribute.
	 * @see BESS_DSL.CoolingType
	 * @see #setCoolingType(CoolingType)
	 * @see BESS_DSL.BESSPackage#getHVAC_CoolingType()
	 * @model
	 * @generated
	 */
	CoolingType getCoolingType();

	/**
	 * Sets the value of the '{@link BESS_DSL.HVAC#getCoolingType <em>Cooling Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cooling Type</em>' attribute.
	 * @see BESS_DSL.CoolingType
	 * @see #getCoolingType()
	 * @generated
	 */
	void setCoolingType(CoolingType value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' reference.
	 * @see #setType(HVACType)
	 * @see BESS_DSL.BESSPackage#getHVAC_Type()
	 * @model
	 * @generated
	 */
	HVACType getType();

	/**
	 * Sets the value of the '{@link BESS_DSL.HVAC#getType <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' reference.
	 * @see #getType()
	 * @generated
	 */
	void setType(HVACType value);

} // HVAC
