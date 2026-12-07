/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSPackage;
import BESS_DSL.CoolingType;
import BESS_DSL.HVACType;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>HVAC Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.impl.HVACTypeImpl#getCoolingCapacityKW <em>Cooling Capacity KW</em>}</li>
 *   <li>{@link BESS_DSL.impl.HVACTypeImpl#getCoolingType <em>Cooling Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class HVACTypeImpl extends EquipmentTypeImpl implements HVACType {
	/**
	 * The default value of the '{@link #getCoolingCapacityKW() <em>Cooling Capacity KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoolingCapacityKW()
	 * @generated
	 * @ordered
	 */
	protected static final double COOLING_CAPACITY_KW_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getCoolingCapacityKW() <em>Cooling Capacity KW</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoolingCapacityKW()
	 * @generated
	 * @ordered
	 */
	protected double coolingCapacityKW = COOLING_CAPACITY_KW_EDEFAULT;

	/**
	 * The default value of the '{@link #getCoolingType() <em>Cooling Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoolingType()
	 * @generated
	 * @ordered
	 */
	protected static final CoolingType COOLING_TYPE_EDEFAULT = CoolingType.AIR;

	/**
	 * The cached value of the '{@link #getCoolingType() <em>Cooling Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoolingType()
	 * @generated
	 * @ordered
	 */
	protected CoolingType coolingType = COOLING_TYPE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected HVACTypeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BESSPackage.Literals.HVAC_TYPE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCoolingCapacityKW() {
		return coolingCapacityKW;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCoolingCapacityKW(double newCoolingCapacityKW) {
		double oldCoolingCapacityKW = coolingCapacityKW;
		coolingCapacityKW = newCoolingCapacityKW;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.HVAC_TYPE__COOLING_CAPACITY_KW,
					oldCoolingCapacityKW, coolingCapacityKW));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CoolingType getCoolingType() {
		return coolingType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCoolingType(CoolingType newCoolingType) {
		CoolingType oldCoolingType = coolingType;
		coolingType = newCoolingType == null ? COOLING_TYPE_EDEFAULT : newCoolingType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.HVAC_TYPE__COOLING_TYPE, oldCoolingType,
					coolingType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case BESSPackage.HVAC_TYPE__COOLING_CAPACITY_KW:
			return getCoolingCapacityKW();
		case BESSPackage.HVAC_TYPE__COOLING_TYPE:
			return getCoolingType();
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
		case BESSPackage.HVAC_TYPE__COOLING_CAPACITY_KW:
			setCoolingCapacityKW((Double) newValue);
			return;
		case BESSPackage.HVAC_TYPE__COOLING_TYPE:
			setCoolingType((CoolingType) newValue);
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
		case BESSPackage.HVAC_TYPE__COOLING_CAPACITY_KW:
			setCoolingCapacityKW(COOLING_CAPACITY_KW_EDEFAULT);
			return;
		case BESSPackage.HVAC_TYPE__COOLING_TYPE:
			setCoolingType(COOLING_TYPE_EDEFAULT);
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
		case BESSPackage.HVAC_TYPE__COOLING_CAPACITY_KW:
			return coolingCapacityKW != COOLING_CAPACITY_KW_EDEFAULT;
		case BESSPackage.HVAC_TYPE__COOLING_TYPE:
			return coolingType != COOLING_TYPE_EDEFAULT;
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
		result.append(" (coolingCapacityKW: ");
		result.append(coolingCapacityKW);
		result.append(", coolingType: ");
		result.append(coolingType);
		result.append(')');
		return result.toString();
	}

} //HVACTypeImpl
