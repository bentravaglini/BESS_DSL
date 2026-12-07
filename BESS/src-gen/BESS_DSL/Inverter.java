/**
 */
package BESS_DSL;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Inverter</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.Inverter#getRatedPowerKW <em>Rated Power KW</em>}</li>
 *   <li>{@link BESS_DSL.Inverter#getMinDCVoltage <em>Min DC Voltage</em>}</li>
 *   <li>{@link BESS_DSL.Inverter#getMaxDCVoltage <em>Max DC Voltage</em>}</li>
 *   <li>{@link BESS_DSL.Inverter#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getInverter()
 * @model
 * @generated
 */
public interface Inverter extends Equipment {
	/**
	 * Returns the value of the '<em><b>Rated Power KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rated Power KW</em>' attribute.
	 * @see #setRatedPowerKW(double)
	 * @see BESS_DSL.BESSPackage#getInverter_RatedPowerKW()
	 * @model
	 * @generated
	 */
	double getRatedPowerKW();

	/**
	 * Sets the value of the '{@link BESS_DSL.Inverter#getRatedPowerKW <em>Rated Power KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rated Power KW</em>' attribute.
	 * @see #getRatedPowerKW()
	 * @generated
	 */
	void setRatedPowerKW(double value);

	/**
	 * Returns the value of the '<em><b>Min DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min DC Voltage</em>' attribute.
	 * @see #setMinDCVoltage(double)
	 * @see BESS_DSL.BESSPackage#getInverter_MinDCVoltage()
	 * @model
	 * @generated
	 */
	double getMinDCVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.Inverter#getMinDCVoltage <em>Min DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min DC Voltage</em>' attribute.
	 * @see #getMinDCVoltage()
	 * @generated
	 */
	void setMinDCVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Max DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max DC Voltage</em>' attribute.
	 * @see #setMaxDCVoltage(double)
	 * @see BESS_DSL.BESSPackage#getInverter_MaxDCVoltage()
	 * @model
	 * @generated
	 */
	double getMaxDCVoltage();

	/**
	 * Sets the value of the '{@link BESS_DSL.Inverter#getMaxDCVoltage <em>Max DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max DC Voltage</em>' attribute.
	 * @see #getMaxDCVoltage()
	 * @generated
	 */
	void setMaxDCVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' reference.
	 * @see #setType(InverterType)
	 * @see BESS_DSL.BESSPackage#getInverter_Type()
	 * @model
	 * @generated
	 */
	InverterType getType();

	/**
	 * Sets the value of the '{@link BESS_DSL.Inverter#getType <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' reference.
	 * @see #getType()
	 * @generated
	 */
	void setType(InverterType value);

} // Inverter
