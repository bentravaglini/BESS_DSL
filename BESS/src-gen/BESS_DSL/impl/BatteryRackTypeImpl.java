/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSPackage;
import BESS_DSL.BatteryChemistry;
import BESS_DSL.BatteryRackType;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Battery Rack Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.impl.BatteryRackTypeImpl#getCapacityKWh <em>Capacity KWh</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackTypeImpl#getMinVoltage <em>Min Voltage</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackTypeImpl#getMaxVoltage <em>Max Voltage</em>}</li>
 *   <li>{@link BESS_DSL.impl.BatteryRackTypeImpl#getChemistry <em>Chemistry</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BatteryRackTypeImpl extends EquipmentTypeImpl implements BatteryRackType {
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BatteryRackTypeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BESSPackage.Literals.BATTERY_RACK_TYPE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK_TYPE__CAPACITY_KWH,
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK_TYPE__MIN_VOLTAGE,
					oldMinVoltage, minVoltage));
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK_TYPE__MAX_VOLTAGE,
					oldMaxVoltage, maxVoltage));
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
			eNotify(new ENotificationImpl(this, Notification.SET, BESSPackage.BATTERY_RACK_TYPE__CHEMISTRY,
					oldChemistry, chemistry));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case BESSPackage.BATTERY_RACK_TYPE__CAPACITY_KWH:
			return getCapacityKWh();
		case BESSPackage.BATTERY_RACK_TYPE__MIN_VOLTAGE:
			return getMinVoltage();
		case BESSPackage.BATTERY_RACK_TYPE__MAX_VOLTAGE:
			return getMaxVoltage();
		case BESSPackage.BATTERY_RACK_TYPE__CHEMISTRY:
			return getChemistry();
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
		case BESSPackage.BATTERY_RACK_TYPE__CAPACITY_KWH:
			setCapacityKWh((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__MIN_VOLTAGE:
			setMinVoltage((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__MAX_VOLTAGE:
			setMaxVoltage((Double) newValue);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__CHEMISTRY:
			setChemistry((BatteryChemistry) newValue);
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
		case BESSPackage.BATTERY_RACK_TYPE__CAPACITY_KWH:
			setCapacityKWh(CAPACITY_KWH_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__MIN_VOLTAGE:
			setMinVoltage(MIN_VOLTAGE_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__MAX_VOLTAGE:
			setMaxVoltage(MAX_VOLTAGE_EDEFAULT);
			return;
		case BESSPackage.BATTERY_RACK_TYPE__CHEMISTRY:
			setChemistry(CHEMISTRY_EDEFAULT);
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
		case BESSPackage.BATTERY_RACK_TYPE__CAPACITY_KWH:
			return capacityKWh != CAPACITY_KWH_EDEFAULT;
		case BESSPackage.BATTERY_RACK_TYPE__MIN_VOLTAGE:
			return minVoltage != MIN_VOLTAGE_EDEFAULT;
		case BESSPackage.BATTERY_RACK_TYPE__MAX_VOLTAGE:
			return maxVoltage != MAX_VOLTAGE_EDEFAULT;
		case BESSPackage.BATTERY_RACK_TYPE__CHEMISTRY:
			return chemistry != CHEMISTRY_EDEFAULT;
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
		result.append(", maxVoltage: ");
		result.append(maxVoltage);
		result.append(", chemistry: ");
		result.append(chemistry);
		result.append(')');
		return result.toString();
	}

} //BatteryRackTypeImpl
