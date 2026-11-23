/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSPackage;
import BESS_DSL.Inverter;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Inverter</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.impl.InverterImpl#getRatedPowerKW <em>Rated Power KW</em>}</li>
 *   <li>{@link BESS_DSL.impl.InverterImpl#getMinDCVoltage <em>Min DC Voltage</em>}</li>
 *   <li>{@link BESS_DSL.impl.InverterImpl#getMaxDCVoltage <em>Max DC Voltage</em>}</li>
 * </ul>
 *
 * @generated
 */
public class InverterImpl extends EquipmentImpl implements Inverter {
	/**
	 * The default value of the '{@link #getRatedPowerKW() <em>Rated Power KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRatedPowerKW()
	 * @generated
	 * @ordered
	 */
	protected static final double RATED_POWER_KW_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getRatedPowerKW() <em>Rated Power KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRatedPowerKW()
	 * @generated
	 * @ordered
	 */
	protected double ratedPowerKW = RATED_POWER_KW_EDEFAULT;

	/**
	 * The default value of the '{@link #getMinDCVoltage() <em>Min DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinDCVoltage()
	 * @generated
	 * @ordered
	 */
	protected static final double MIN_DC_VOLTAGE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMinDCVoltage() <em>Min DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinDCVoltage()
	 * @generated
	 * @ordered
	 */
	protected double minDCVoltage = MIN_DC_VOLTAGE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxDCVoltage() <em>Max DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxDCVoltage()
	 * @generated
	 * @ordered
	 */
	protected static final double MAX_DC_VOLTAGE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMaxDCVoltage() <em>Max DC Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxDCVoltage()
	 * @generated
	 * @ordered
	 */
	protected double maxDCVoltage = MAX_DC_VOLTAGE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected InverterImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BESSPackage.Literals.INVERTER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getRatedPowerKW() {
		return ratedPowerKW;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRatedPowerKW(double newRatedPowerKW) {
		double oldRatedPowerKW = ratedPowerKW;
		ratedPowerKW = newRatedPowerKW;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.INVERTER__RATED_POWER_KW, oldRatedPowerKW,
					ratedPowerKW));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMinDCVoltage() {
		return minDCVoltage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinDCVoltage(double newMinDCVoltage) {
		double oldMinDCVoltage = minDCVoltage;
		minDCVoltage = newMinDCVoltage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.INVERTER__MIN_DC_VOLTAGE, oldMinDCVoltage,
					minDCVoltage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaxDCVoltage() {
		return maxDCVoltage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxDCVoltage(double newMaxDCVoltage) {
		double oldMaxDCVoltage = maxDCVoltage;
		maxDCVoltage = newMaxDCVoltage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.INVERTER__MAX_DC_VOLTAGE, oldMaxDCVoltage,
					maxDCVoltage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case BESSPackage.INVERTER__RATED_POWER_KW:
			return getRatedPowerKW();
		case BESSPackage.INVERTER__MIN_DC_VOLTAGE:
			return getMinDCVoltage();
		case BESSPackage.INVERTER__MAX_DC_VOLTAGE:
			return getMaxDCVoltage();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case BESSPackage.INVERTER__RATED_POWER_KW:
			setRatedPowerKW((Double) newValue);
			return;
		case BESSPackage.INVERTER__MIN_DC_VOLTAGE:
			setMinDCVoltage((Double) newValue);
			return;
		case BESSPackage.INVERTER__MAX_DC_VOLTAGE:
			setMaxDCVoltage((Double) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case BESSPackage.INVERTER__RATED_POWER_KW:
			setRatedPowerKW(RATED_POWER_KW_EDEFAULT);
			return;
		case BESSPackage.INVERTER__MIN_DC_VOLTAGE:
			setMinDCVoltage(MIN_DC_VOLTAGE_EDEFAULT);
			return;
		case BESSPackage.INVERTER__MAX_DC_VOLTAGE:
			setMaxDCVoltage(MAX_DC_VOLTAGE_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case BESSPackage.INVERTER__RATED_POWER_KW:
			return ratedPowerKW != RATED_POWER_KW_EDEFAULT;
		case BESSPackage.INVERTER__MIN_DC_VOLTAGE:
			return minDCVoltage != MIN_DC_VOLTAGE_EDEFAULT;
		case BESSPackage.INVERTER__MAX_DC_VOLTAGE:
			return maxDCVoltage != MAX_DC_VOLTAGE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (ratedPowerKW: ");
		result.append(ratedPowerKW);
		result.append(", minDCVoltage: ");
		result.append(minDCVoltage);
		result.append(", maxDCVoltage: ");
		result.append(maxDCVoltage);
		result.append(')');
		return result.toString();
	}

} //InverterImpl
