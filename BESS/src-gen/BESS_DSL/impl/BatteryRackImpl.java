/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSPackage;
import BESS_DSL.BMS;
import BESS_DSL.BatteryChemistry;
import BESS_DSL.BatteryRack;

import BESS_DSL.BatteryRackType;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Battery Rack</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getCapacityKWh <em>Capacity KWh</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getMinVoltage <em>Min Voltage</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getChemistry <em>Chemistry</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getBms <em>Bms</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getMaxVoltage <em>Max Voltage</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackImpl#getType <em>Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BatteryRackImpl extends EquipmentImpl implements BatteryRack {
	/**
	 * The default value of the '{@link #getCapacityKWh() <em>Capacity KWh</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacityKWh()
	 * @generated
	 * @ordered
	 */
	protected static final double CAPACITY_KWH_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getCapacityKWh() <em>Capacity KWh</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacityKWh()
	 * @generated
	 * @ordered
	 */
	protected double capacityKWh = CAPACITY_KWH_EDEFAULT;

	/**
	 * The default value of the '{@link #getMinVoltage() <em>Min Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinVoltage()
	 * @generated
	 * @ordered
	 */
	protected static final double MIN_VOLTAGE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMinVoltage() <em>Min Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinVoltage()
	 * @generated
	 * @ordered
	 */
	protected double minVoltage = MIN_VOLTAGE_EDEFAULT;

	/**
	 * The default value of the '{@link #getChemistry() <em>Chemistry</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getChemistry()
	 * @generated
	 * @ordered
	 */
	protected static final BatteryChemistry CHEMISTRY_EDEFAULT = BatteryChemistry.LFP;

	/**
	 * The cached value of the '{@link #getChemistry() <em>Chemistry</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getChemistry()
	 * @generated
	 * @ordered
	 */
	protected BatteryChemistry chemistry = CHEMISTRY_EDEFAULT;

	/**
	 * The cached value of the '{@link #getBms() <em>Bms</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBms()
	 * @generated
	 * @ordered
	 */
	protected BMS bms;

	/**
	 * The default value of the '{@link #getMaxVoltage() <em>Max Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxVoltage()
	 * @generated
	 * @ordered
	 */
	protected static final double MAX_VOLTAGE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMaxVoltage() <em>Max Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxVoltage()
	 * @generated
	 * @ordered
	 */
	protected double maxVoltage = MAX_VOLTAGE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected BatteryRackType type;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BatteryRackImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BESSPackage.Literals.BATTERY_RACK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCapacityKWh() {
		return capacityKWh;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCapacityKWh(double newCapacityKWh) {
		double oldCapacityKWh = capacityKWh;
		capacityKWh = newCapacityKWh;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__CAPACITY_KWH,
					oldCapacityKWh, capacityKWh));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMinVoltage() {
		return minVoltage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinVoltage(double newMinVoltage) {
		double oldMinVoltage = minVoltage;
		minVoltage = newMinVoltage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__MIN_VOLTAGE, oldMinVoltage,
					minVoltage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BatteryChemistry getChemistry() {
		return chemistry;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setChemistry(BatteryChemistry newChemistry) {
		BatteryChemistry oldChemistry = chemistry;
		chemistry = newChemistry == null ? CHEMISTRY_EDEFAULT : newChemistry;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__CHEMISTRY, oldChemistry,
					chemistry));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BMS getBms() {
		if (bms != null && bms.eIsProxy()) {
			InternalEObject oldBms = (InternalEObject) bms;
			bms = (BMS) eResolveProxy(oldBms);
			if (bms != oldBms) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, BESSPackage.BATTERY_RACK__BMS, oldBms,
							bms));
			}
		}
		return bms;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BMS basicGetBms() {
		return bms;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBms(BMS newBms) {
		BMS oldBms = bms;
		bms = newBms;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__BMS, oldBms, bms));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaxVoltage() {
		return maxVoltage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxVoltage(double newMaxVoltage) {
		double oldMaxVoltage = maxVoltage;
		maxVoltage = newMaxVoltage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__MAX_VOLTAGE, oldMaxVoltage,
					maxVoltage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BatteryRackType getType() {
		if (type != null && type.eIsProxy()) {
			InternalEObject oldType = (InternalEObject) type;
			type = (BatteryRackType) eResolveProxy(oldType);
			if (type != oldType) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, BESSPackage.BATTERY_RACK__TYPE, oldType,
							type));
			}
		}
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BatteryRackType basicGetType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(BatteryRackType newType) {
		BatteryRackType oldType = type;
		type = newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK__TYPE, oldType, type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case BESSPackage.BATTERY_RACK__CAPACITY_KWH:
			return getCapacityKWh();
		case BESSPackage.BATTERY_RACK__MIN_VOLTAGE:
			return getMinVoltage();
		case BESSPackage.BATTERY_RACK__CHEMISTRY:
			return getChemistry();
		case BESSPackage.BATTERY_RACK__BMS:
			if (resolve)
				return getBms();
			return basicGetBms();
		case BESSPackage.BATTERY_RACK__MAX_VOLTAGE:
			return getMaxVoltage();
		case BESSPackage.BATTERY_RACK__TYPE:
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
		case BESSPackage.BATTERY_RACK__CAPACITY_KWH:
			setCapacityKWh((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK__MIN_VOLTAGE:
			setMinVoltage((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK__CHEMISTRY:
			setChemistry((BatteryChemistry) newValue);
			return;
		case BESSPackage.BATTERY_RACK__BMS:
			setBms((BMS) newValue);
			return;
		case BESSPackage.BATTERY_RACK__MAX_VOLTAGE:
			setMaxVoltage((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK__TYPE:
			setType((BatteryRackType) newValue);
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
		case BESSPackage.BATTERY_RACK__CAPACITY_KWH:
			setCapacityKWh(CAPACITY_KWH_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK__MIN_VOLTAGE:
			setMinVoltage(MIN_VOLTAGE_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK__CHEMISTRY:
			setChemistry(CHEMISTRY_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK__BMS:
			setBms((BMS) null);
			return;
		case BESSPackage.BATTERY_RACK__MAX_VOLTAGE:
			setMaxVoltage(MAX_VOLTAGE_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK__TYPE:
			setType((BatteryRackType) null);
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
		case BESSPackage.BATTERY_RACK__CAPACITY_KWH:
			return capacityKWh != CAPACITY_KWH_EDEFAULT;
		case BESSPackage.BATTERY_RACK__MIN_VOLTAGE:
			return minVoltage != MIN_VOLTAGE_EDEFAULT;
		case BESSPackage.BATTERY_RACK__CHEMISTRY:
			return chemistry != CHEMISTRY_EDEFAULT;
		case BESSPackage.BATTERY_RACK__BMS:
			return bms != null;
		case BESSPackage.BATTERY_RACK__MAX_VOLTAGE:
			return maxVoltage != MAX_VOLTAGE_EDEFAULT;
		case BESSPackage.BATTERY_RACK__TYPE:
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
		result.append(" (capacityKWh: ");
		result.append(capacityKWh);
		result.append(", minVoltage: ");
		result.append(minVoltage);
		result.append(", chemistry: ");
		result.append(chemistry);
		result.append(", maxVoltage: ");
		result.append(maxVoltage);
		result.append(')');
		return result.toString();
	}

} //BatteryRackImpl
