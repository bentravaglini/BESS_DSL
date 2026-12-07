/**
 */
package BESS_DSL.impl;

import BESS_DSL.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class BESSFactoryImpl extends EFactoryImpl implements BESSFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static BESSFactory init() {
		try {
			BESSFactory theBESSFactory = (BESSFactory) EPackage.Registry.INSTANCE.getEFactory(BESSPackage.eNS_URI);
			if (theBESSFactory != null) {
				return theBESSFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new BESSFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BESSFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case BESSPackage.BESS_CONTAINER:
			return createBESSContainer();
		case BESSPackage.BATTERY_RACK:
			return createBatteryRack();
		case BESSPackage.BMS:
			return createBMS();
		case BESSPackage.INVERTER:
			return createInverter();
		case BESSPackage.HVAC:
			return createHVAC();
		case BESSPackage.CONNECTION:
			return createConnection();
		case BESSPackage.BATTERY_RACK_TYPE:
			return createBatteryRackType();
		case BESSPackage.BMS_TYPE:
			return createBMSType();
		case BESSPackage.INVERTER_TYPE:
			return createInverterType();
		case BESSPackage.HVAC_TYPE:
			return createHVACType();
		case BESSPackage.EQUIPMENT_LIBRARY:
			return createEquipmentLibrary();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
		case BESSPackage.BATTERY_CHEMISTRY:
			return createBatteryChemistryFromString(eDataType, initialValue);
		case BESSPackage.COOLING_TYPE:
			return createCoolingTypeFromString(eDataType, initialValue);
		case BESSPackage.CONNECTION_TYPE:
			return createConnectionTypeFromString(eDataType, initialValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
		case BESSPackage.BATTERY_CHEMISTRY:
			return convertBatteryChemistryToString(eDataType, instanceValue);
		case BESSPackage.COOLING_TYPE:
			return convertCoolingTypeToString(eDataType, instanceValue);
		case BESSPackage.CONNECTION_TYPE:
			return convertConnectionTypeToString(eDataType, instanceValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BESSContainer createBESSContainer() {
		BESSContainerImpl bessContainer = new BESSContainerImpl();
		return bessContainer;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BatteryRack createBatteryRack() {
		BatteryRackImpl batteryRack = new BatteryRackImpl();
		return batteryRack;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BMS createBMS() {
		BMSImpl bms = new BMSImpl();
		return bms;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Inverter createInverter() {
		InverterImpl inverter = new InverterImpl();
		return inverter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HVAC createHVAC() {
		HVACImpl hvac = new HVACImpl();
		return hvac;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Connection createConnection() {
		ConnectionImpl connection = new ConnectionImpl();
		return connection;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BatteryRackType createBatteryRackType() {
		BatteryRackTypeImpl batteryRackType = new BatteryRackTypeImpl();
		return batteryRackType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BMSType createBMSType() {
		BMSTypeImpl bmsType = new BMSTypeImpl();
		return bmsType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public InverterType createInverterType() {
		InverterTypeImpl inverterType = new InverterTypeImpl();
		return inverterType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HVACType createHVACType() {
		HVACTypeImpl hvacType = new HVACTypeImpl();
		return hvacType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EquipmentLibrary createEquipmentLibrary() {
		EquipmentLibraryImpl equipmentLibrary = new EquipmentLibraryImpl();
		return equipmentLibrary;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BatteryChemistry createBatteryChemistryFromString(EDataType eDataType, String initialValue) {
		BatteryChemistry result = BatteryChemistry.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertBatteryChemistryToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CoolingType createCoolingTypeFromString(EDataType eDataType, String initialValue) {
		CoolingType result = CoolingType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCoolingTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ConnectionType createConnectionTypeFromString(EDataType eDataType, String initialValue) {
		ConnectionType result = ConnectionType.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertConnectionTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BESSPackage getBESSPackage() {
		return (BESSPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static BESSPackage getPackage() {
		return BESSPackage.eINSTANCE;
	}

} //BESSFactoryImpl
