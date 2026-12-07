/**
 */
package BESS_DSL;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>HVAC Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.HVACType#getCoolingCapacityKW <em>Cooling Capacity KW</em>}</li>
 *   <li>{@link BESS_DSL.HVACType#getCoolingType <em>Cooling Type</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getHVACType()
 * @model
 * @generated
 */
public interface HVACType extends EquipmentType {
	/**
	 * Returns the value of the '<em><b>Cooling Capacity KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cooling Capacity KW</em>' attribute.
	 * @see #setCoolingCapacityKW(double)
	 * @see BESS_DSL.BESSPackage#getHVACType_CoolingCapacityKW()
	 * @model required="true"
	 * @generated
	 */
	double getCoolingCapacityKW();

	/**
	 * Sets the value of the '{@link BESS_DSL.HVACType#getCoolingCapacityKW <em>Cooling Capacity KW</em>}' attribute.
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
	 * @see BESS_DSL.BESSPackage#getHVACType_CoolingType()
	 * @model required="true"
	 * @generated
	 */
	CoolingType getCoolingType();

	/**
	 * Sets the value of the '{@link BESS_DSL.HVACType#getCoolingType <em>Cooling Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cooling Type</em>' attribute.
	 * @see BESS_DSL.CoolingType
	 * @see #getCoolingType()
	 * @generated
	 */
	void setCoolingType(CoolingType value);

} // HVACType
