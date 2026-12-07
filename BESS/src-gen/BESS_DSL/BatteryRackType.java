/**
 */
package BESS_DSL;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Battery Rack Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.BatteryRackType#getCapacityKWh <em>Capacity KWh</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRackType#getMinVoltage <em>Min Voltage</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRackType#getMaxVoltage <em>Max Voltage</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRackType#getChemistry <em>Chemistry</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getBatteryRackType()
 * @model
 * @generated
 */
public interface BatteryRackType extends EquipmentType {
	/**
	 * Returns the value of the '<em><b>Capacity KWh</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capacity KWh</em>' attribute.
	 * @see #setCapacityKWh(double)
	 * @see BESS_DSL.BESSPackage#getBatteryRackType_CapacityKWh()
	 * @model required="true"
	 * @generated
	 */
	double getCapacityKWh();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRackType#getCapacityKWh <em>Capacity KWh</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Capacity KWh</em>' attribute.
	 * @see #getCapacityKWh()
	 * @generated
	 */
	void setCapacityKWh(double value);

	/**
	 * Returns the value of the '<em><b>Min Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min Voltage</em>' attribute.
	 * @see #setMinVoltage(double)
	 * @see BESS_DSL.BESSPackage#getBatteryRackType_MinVoltage()
	 * @model required="true"
	 * @generated
	 */
	double getMinVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRackType#getMinVoltage <em>Min Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Voltage</em>' attribute.
	 * @see #getMinVoltage()
	 * @generated
	 */
	void setMinVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Max Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Voltage</em>' attribute.
	 * @see #setMaxVoltage(double)
	 * @see BESS_DSL.BESSPackage#getBatteryRackType_MaxVoltage()
	 * @model required="true"
	 * @generated
	 */
	double getMaxVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRackType#getMaxVoltage <em>Max Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Voltage</em>' attribute.
	 * @see #getMaxVoltage()
	 * @generated
	 */
	void setMaxVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Chemistry</b></em>' attribute.
	 * The literals are from the enumeration {@link BESS_DSL.BatteryChemistry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Chemistry</em>' attribute.
	 * @see BESS_DSL.BatteryChemistry
	 * @see #setChemistry(BatteryChemistry)
	 * @see BESS_DSL.BESSPackage#getBatteryRackType_Chemistry()
	 * @model required="true"
	 * @generated
	 */
	BatteryChemistry getChemistry();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRackType#getChemistry <em>Chemistry</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Chemistry</em>' attribute.
	 * @see BESS_DSL.BatteryChemistry
	 * @see #getChemistry()
	 * @generated
	 */
	void setChemistry(BatteryChemistry value);

} // BatteryRackType
