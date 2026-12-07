/**
 */
package BESS_DSL;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Battery Rack</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.BatteryRack#getCapacityKWh <em>Capacity KWh</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRack#getMinVoltage <em>Min Voltage</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRack#getChemistry <em>Chemistry</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRack#getBms <em>Bms</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRack#getMaxVoltage <em>Max Voltage</em>}</li>
 *   <li>{@link BESS_DSL.BatteryRack#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getBatteryRack()
 * @model
 * @generated
 */
public interface BatteryRack extends Equipment {
	/**
	 * Returns the value of the '<em><b>Capacity KWh</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capacity KWh</em>' attribute.
	 * @see #setCapacityKWh(double)
	 * @see BESS_DSL.BESSPackage#getBatteryRack_CapacityKWh()
	 * @model
	 * @generated
	 */
	double getCapacityKWh();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getCapacityKWh <em>Capacity KWh</em>}' attribute.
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
	 * @see BESS_DSL.BESSPackage#getBatteryRack_MinVoltage()
	 * @model
	 * @generated
	 */
	double getMinVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getMinVoltage <em>Min Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Voltage</em>' attribute.
	 * @see #getMinVoltage()
	 * @generated
	 */
	void setMinVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Chemistry</b></em>' attribute.
	 * The literals are from the enumeration {@link BESS_DSL.BatteryChemistry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Chemistry</em>' attribute.
	 * @see BESS_DSL.BatteryChemistry
	 * @see #setChemistry(BatteryChemistry)
	 * @see BESS_DSL.BESSPackage#getBatteryRack_Chemistry()
	 * @model
	 * @generated
	 */
	BatteryChemistry getChemistry();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getChemistry <em>Chemistry</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Chemistry</em>' attribute.
	 * @see BESS_DSL.BatteryChemistry
	 * @see #getChemistry()
	 * @generated
	 */
	void setChemistry(BatteryChemistry value);

	/**
	 * Returns the value of the '<em><b>Bms</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bms</em>' reference.
	 * @see #setBms(BMS)
	 * @see BESS_DSL.BESSPackage#getBatteryRack_Bms()
	 * @model required="true"
	 * @generated
	 */
	BMS getBms();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getBms <em>Bms</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bms</em>' reference.
	 * @see #getBms()
	 * @generated
	 */
	void setBms(BMS value);

	/**
	 * Returns the value of the '<em><b>Max Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Voltage</em>' attribute.
	 * @see #setMaxVoltage(double)
	 * @see BESS_DSL.BESSPackage#getBatteryRack_MaxVoltage()
	 * @model
	 * @generated
	 */
	double getMaxVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getMaxVoltage <em>Max Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Voltage</em>' attribute.
	 * @see #getMaxVoltage()
	 * @generated
	 */
	void setMaxVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' reference.
	 * @see #setType(BatteryRackType)
	 * @see BESS_DSL.BESSPackage#getBatteryRack_Type()
	 * @model
	 * @generated
	 */
	BatteryRackType getType();

	/**
	 * Sets the value of the '{@link BESS_DSL.BatteryRack#getType <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' reference.
	 * @see #getType()
	 * @generated
	 */
	void setType(BatteryRackType value);

} // BatteryRack
