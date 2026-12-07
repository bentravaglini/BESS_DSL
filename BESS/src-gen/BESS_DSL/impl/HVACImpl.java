/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSPackage;
import BESS_DSL.CoolingType;
import BESS_DSL.HVAC;

import BESS_DSL.HVACType;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>HVAC</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.impl.HVACImpl#getCoolingCapacityKW <em>Cooling Capacity KW</em>}</li>
 *   <li>{@link BESS_DSL.impl.HVACImpl#getCoolingType <em>Cooling Type</em>}</li>
 *   <li>{@link BESS_DSL.impl.HVACImpl#getType <em>Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class HVACImpl extends EquipmentImpl implements HVAC {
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
	 * The cached value of the '{@link #getType() <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected HVACType type;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected HVACImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BESSPackage.Literals.HVAC;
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.HVAC__COOLING_CAPACITY_KW,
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.HVAC__COOLING_TYPE, oldCoolingType,
					coolingType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HVACType getType() {
		if (type != null && type.eIsProxy()) {
			InternalEObject oldType = (InternalEObject) type;
			type = (HVACType) eResolveProxy(oldType);
			if (type != oldType) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, BESSPackage.HVAC__TYPE, oldType, type));
			}
		}
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HVACType basicGetType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(HVACType newType) {
		HVACType oldType = type;
		type = newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.HVAC__TYPE, oldType, type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case BESSPackage.HVAC__COOLING_CAPACITY_KW:
			return getCoolingCapacityKW();
		case BESSPackage.HVAC__COOLING_TYPE:
			return getCoolingType();
		case BESSPackage.HVAC__TYPE:
			if (resolve)
				return getType();
			return basicGetType();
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
		case BESSPackage.HVAC__COOLING_CAPACITY_KW:
			setCoolingCapacityKW((Double) newValue);
			return;
		case BESSPackage.HVAC__COOLING_TYPE:
			setCoolingType((CoolingType) newValue);
			return;
		case BESSPackage.HVAC__TYPE:
			setType((HVACType) newValue);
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
		case BESSPackage.HVAC__COOLING_CAPACITY_KW:
			setCoolingCapacityKW(COOLING_CAPACITY_KW_EDEFAULT);
			return;
		case BESSPackage.HVAC__COOLING_TYPE:
			setCoolingType(COOLING_TYPE_EDEFAULT);
			return;
		case BESSPackage.HVAC__TYPE:
			setType((HVACType) null);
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
		case BESSPackage.HVAC__COOLING_CAPACITY_KW:
			return coolingCapacityKW != COOLING_CAPACITY_KW_EDEFAULT;
		case BESSPackage.HVAC__COOLING_TYPE:
			return coolingType != COOLING_TYPE_EDEFAULT;
		case BESSPackage.HVAC__TYPE:
			return type != null;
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

} //HVACImpl
