/**
 */
package BESS_DSL.impl;

import BESS_DSL.BESSContainer;
import BESS_DSL.BESSFactory;
import BESS_DSL.BESSPackage;
import BESS_DSL.BMSType;
import BESS_DSL.BatteryChemistry;
import BESS_DSL.BatteryRack;
import BESS_DSL.BatteryRackType;
import BESS_DSL.Connection;
import BESS_DSL.ConnectionType;
import BESS_DSL.CoolingType;
import BESS_DSL.Equipment;
import BESS_DSL.EquipmentLibrary;
import BESS_DSL.EquipmentType;
import BESS_DSL.HVACType;
import BESS_DSL.Inverter;

import BESS_DSL.InverterType;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class BESSPackageImpl extends EPackageImpl implements BESSPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bessContainerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass equipmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass batteryRackEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bmsEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass inverterEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass hvacEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass connectionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass equipmentTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass batteryRackTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bmsTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass inverterTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass hvacTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass equipmentLibraryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum batteryChemistryEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum coolingTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum connectionTypeEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see BESS_DSL.BESSPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private BESSPackageImpl() {
		super(eNS_URI, BESSFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link BESSPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static BESSPackage init() {
		if (isInited)
			return (BESSPackage) EPackage.Registry.INSTANCE.getEPackage(BESSPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredBESSPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		BESSPackageImpl theBESSPackage = registeredBESSPackage instanceof BESSPackageImpl
				? (BESSPackageImpl) registeredBESSPackage
				: new BESSPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theBESSPackage.createPackageContents();

		// Initialize created meta-data
		theBESSPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theBESSPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(BESSPackage.eNS_URI, theBESSPackage);
		return theBESSPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBESSContainer() {
		return bessContainerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBESSContainer_Name() {
		return (EAttribute) bessContainerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getBESSContainer_Equipment() {
		return (EReference) bessContainerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getBESSContainer_Connections() {
		return (EReference) bessContainerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEquipment() {
		return equipmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_Id() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_Manufacturer() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_Model() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBatteryRack() {
		return batteryRackEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRack_CapacityKWh() {
		return (EAttribute) batteryRackEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRack_MinVoltage() {
		return (EAttribute) batteryRackEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRack_Chemistry() {
		return (EAttribute) batteryRackEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getBatteryRack_Bms() {
		return (EReference) batteryRackEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRack_MaxVoltage() {
		return (EAttribute) batteryRackEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getBatteryRack_Type() {
		return (EReference) batteryRackEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBMS() {
		return bmsEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBMS_Protocol() {
		return (EAttribute) bmsEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getBMS_Type() {
		return (EReference) bmsEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getInverter() {
		return inverterEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverter_RatedPowerKW() {
		return (EAttribute) inverterEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverter_MinDCVoltage() {
		return (EAttribute) inverterEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverter_MaxDCVoltage() {
		return (EAttribute) inverterEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getInverter_Type() {
		return (EReference) inverterEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHVAC() {
		return hvacEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVAC_CoolingCapacityKW() {
		return (EAttribute) hvacEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVAC_CoolingType() {
		return (EAttribute) hvacEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getHVAC_Type() {
		return (EReference) hvacEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getConnection() {
		return connectionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getConnection_Id() {
		return (EAttribute) connectionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConnection_Source() {
		return (EReference) connectionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getConnection_Target() {
		return (EReference) connectionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getConnection_ConnectionType() {
		return (EAttribute) connectionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEquipmentType() {
		return equipmentTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipmentType_Name() {
		return (EAttribute) equipmentTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipmentType_Manufacturer() {
		return (EAttribute) equipmentTypeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipmentType_Model() {
		return (EAttribute) equipmentTypeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBatteryRackType() {
		return batteryRackTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRackType_CapacityKWh() {
		return (EAttribute) batteryRackTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRackType_MinVoltage() {
		return (EAttribute) batteryRackTypeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRackType_MaxVoltage() {
		return (EAttribute) batteryRackTypeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBatteryRackType_Chemistry() {
		return (EAttribute) batteryRackTypeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBMSType() {
		return bmsTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getBMSType_Protocol() {
		return (EAttribute) bmsTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getInverterType() {
		return inverterTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverterType_RatedPowerKW() {
		return (EAttribute) inverterTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverterType_MinDCVoltage() {
		return (EAttribute) inverterTypeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getInverterType_MaxDCVoltage() {
		return (EAttribute) inverterTypeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHVACType() {
		return hvacTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVACType_CoolingCapacityKW() {
		return (EAttribute) hvacTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVACType_CoolingType() {
		return (EAttribute) hvacTypeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEquipmentLibrary() {
		return equipmentLibraryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipmentLibrary_Name() {
		return (EAttribute) equipmentLibraryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getEquipmentLibrary_Types() {
		return (EReference) equipmentLibraryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getBatteryChemistry() {
		return batteryChemistryEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getCoolingType() {
		return coolingTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getConnectionType() {
		return connectionTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BESSFactory getBESSFactory() {
		return (BESSFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		bessContainerEClass = createEClass(BESS_CONTAINER);
		createEAttribute(bessContainerEClass, BESS_CONTAINER__NAME);
		createEReference(bessContainerEClass, BESS_CONTAINER__EQUIPMENT);
		createEReference(bessContainerEClass, BESS_CONTAINER__CONNECTIONS);

		equipmentEClass = createEClass(EQUIPMENT);
		createEAttribute(equipmentEClass, EQUIPMENT__ID);
		createEAttribute(equipmentEClass, EQUIPMENT__MANUFACTURER);
		createEAttribute(equipmentEClass, EQUIPMENT__MODEL);

		batteryRackEClass = createEClass(BATTERY_RACK);
		createEAttribute(batteryRackEClass, BATTERY_RACK__CAPACITY_KWH);
		createEAttribute(batteryRackEClass, BATTERY_RACK__MIN_VOLTAGE);
		createEAttribute(batteryRackEClass, BATTERY_RACK__CHEMISTRY);
		createEReference(batteryRackEClass, BATTERY_RACK__BMS);
		createEAttribute(batteryRackEClass, BATTERY_RACK__MAX_VOLTAGE);
		createEReference(batteryRackEClass, BATTERY_RACK__TYPE);

		bmsEClass = createEClass(BMS);
		createEAttribute(bmsEClass, BMS__PROTOCOL);
		createEReference(bmsEClass, BMS__TYPE);

		inverterEClass = createEClass(INVERTER);
		createEAttribute(inverterEClass, INVERTER__RATED_POWER_KW);
		createEAttribute(inverterEClass, INVERTER__MIN_DC_VOLTAGE);
		createEAttribute(inverterEClass, INVERTER__MAX_DC_VOLTAGE);
		createEReference(inverterEClass, INVERTER__TYPE);

		hvacEClass = createEClass(HVAC);
		createEAttribute(hvacEClass, HVAC__COOLING_CAPACITY_KW);
		createEAttribute(hvacEClass, HVAC__COOLING_TYPE);
		createEReference(hvacEClass, HVAC__TYPE);

		connectionEClass = createEClass(CONNECTION);
		createEAttribute(connectionEClass, CONNECTION__ID);
		createEReference(connectionEClass, CONNECTION__SOURCE);
		createEReference(connectionEClass, CONNECTION__TARGET);
		createEAttribute(connectionEClass, CONNECTION__CONNECTION_TYPE);

		equipmentTypeEClass = createEClass(EQUIPMENT_TYPE);
		createEAttribute(equipmentTypeEClass, EQUIPMENT_TYPE__NAME);
		createEAttribute(equipmentTypeEClass, EQUIPMENT_TYPE__MANUFACTURER);
		createEAttribute(equipmentTypeEClass, EQUIPMENT_TYPE__MODEL);

		batteryRackTypeEClass = createEClass(BATTERY_RACK_TYPE);
		createEAttribute(batteryRackTypeEClass, BATTERY_RACK_TYPE__CAPACITY_KWH);
		createEAttribute(batteryRackTypeEClass, BATTERY_RACK_TYPE__MIN_VOLTAGE);
		createEAttribute(batteryRackTypeEClass, BATTERY_RACK_TYPE__MAX_VOLTAGE);
		createEAttribute(batteryRackTypeEClass, BATTERY_RACK_TYPE__CHEMISTRY);

		bmsTypeEClass = createEClass(BMS_TYPE);
		createEAttribute(bmsTypeEClass, BMS_TYPE__PROTOCOL);

		inverterTypeEClass = createEClass(INVERTER_TYPE);
		createEAttribute(inverterTypeEClass, INVERTER_TYPE__RATED_POWER_KW);
		createEAttribute(inverterTypeEClass, INVERTER_TYPE__MIN_DC_VOLTAGE);
		createEAttribute(inverterTypeEClass, INVERTER_TYPE__MAX_DC_VOLTAGE);

		hvacTypeEClass = createEClass(HVAC_TYPE);
		createEAttribute(hvacTypeEClass, HVAC_TYPE__COOLING_CAPACITY_KW);
		createEAttribute(hvacTypeEClass, HVAC_TYPE__COOLING_TYPE);

		equipmentLibraryEClass = createEClass(EQUIPMENT_LIBRARY);
		createEAttribute(equipmentLibraryEClass, EQUIPMENT_LIBRARY__NAME);
		createEReference(equipmentLibraryEClass, EQUIPMENT_LIBRARY__TYPES);

		// Create enums
		batteryChemistryEEnum = createEEnum(BATTERY_CHEMISTRY);
		coolingTypeEEnum = createEEnum(COOLING_TYPE);
		connectionTypeEEnum = createEEnum(CONNECTION_TYPE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		batteryRackEClass.getESuperTypes().add(this.getEquipment());
		bmsEClass.getESuperTypes().add(this.getEquipment());
		inverterEClass.getESuperTypes().add(this.getEquipment());
		hvacEClass.getESuperTypes().add(this.getEquipment());
		batteryRackTypeEClass.getESuperTypes().add(this.getEquipmentType());
		bmsTypeEClass.getESuperTypes().add(this.getEquipmentType());
		inverterTypeEClass.getESuperTypes().add(this.getEquipmentType());
		hvacTypeEClass.getESuperTypes().add(this.getEquipmentType());

		// Initialize classes, features, and operations; add parameters
		initEClass(bessContainerEClass, BESSContainer.class, "BESSContainer", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBESSContainer_Name(), ecorePackage.getEString(), "name", null, 1, 1, BESSContainer.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED,
				!IS_ORDERED);
		initEReference(getBESSContainer_Equipment(), this.getEquipment(), null, "equipment", null, 0, -1,
				BESSContainer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBESSContainer_Connections(), this.getConnection(), null, "connections", null, 0, -1,
				BESSContainer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(equipmentEClass, Equipment.class, "Equipment", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEquipment_Id(), ecorePackage.getEString(), "id", null, 1, 1, Equipment.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipment_Manufacturer(), ecorePackage.getEString(), "manufacturer", null, 0, 1,
				Equipment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipment_Model(), ecorePackage.getEString(), "model", null, 0, 1, Equipment.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(batteryRackEClass, BatteryRack.class, "BatteryRack", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBatteryRack_CapacityKWh(), ecorePackage.getEDouble(), "capacityKWh", null, 0, 1,
				BatteryRack.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getBatteryRack_MinVoltage(), ecorePackage.getEDouble(), "minVoltage", null, 0, 1,
				BatteryRack.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getBatteryRack_Chemistry(), this.getBatteryChemistry(), "chemistry", null, 0, 1,
				BatteryRack.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getBatteryRack_Bms(), this.getBMS(), null, "bms", null, 1, 1, BatteryRack.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEAttribute(getBatteryRack_MaxVoltage(), ecorePackage.getEDouble(), "maxVoltage", null, 0, 1,
				BatteryRack.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getBatteryRack_Type(), this.getBatteryRackType(), null, "type", null, 0, 1, BatteryRack.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(bmsEClass, BESS_DSL.BMS.class, "BMS", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBMS_Protocol(), ecorePackage.getEString(), "protocol", null, 0, 1, BESS_DSL.BMS.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBMS_Type(), this.getBMSType(), null, "type", null, 0, 1, BESS_DSL.BMS.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		initEClass(inverterEClass, Inverter.class, "Inverter", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getInverter_RatedPowerKW(), ecorePackage.getEDouble(), "ratedPowerKW", null, 0, 1,
				Inverter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getInverter_MinDCVoltage(), ecorePackage.getEDouble(), "minDCVoltage", null, 0, 1,
				Inverter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getInverter_MaxDCVoltage(), ecorePackage.getEDouble(), "maxDCVoltage", null, 0, 1,
				Inverter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getInverter_Type(), this.getInverterType(), null, "type", null, 0, 1, Inverter.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(hvacEClass, BESS_DSL.HVAC.class, "HVAC", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHVAC_CoolingCapacityKW(), ecorePackage.getEDouble(), "coolingCapacityKW", null, 0, 1,
				BESS_DSL.HVAC.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getHVAC_CoolingType(), this.getCoolingType(), "coolingType", null, 0, 1, BESS_DSL.HVAC.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getHVAC_Type(), this.getHVACType(), null, "type", null, 0, 1, BESS_DSL.HVAC.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		initEClass(connectionEClass, Connection.class, "Connection", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getConnection_Id(), ecorePackage.getEString(), "id", null, 1, 1, Connection.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConnection_Source(), this.getEquipment(), null, "source", null, 1, 1, Connection.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getConnection_Target(), this.getEquipment(), null, "target", null, 1, 1, Connection.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConnection_ConnectionType(), this.getConnectionType(), "connectionType", null, 1, 1,
				Connection.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(equipmentTypeEClass, EquipmentType.class, "EquipmentType", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEquipmentType_Name(), ecorePackage.getEString(), "name", null, 1, 1, EquipmentType.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipmentType_Manufacturer(), ecorePackage.getEString(), "manufacturer", null, 1, 1,
				EquipmentType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipmentType_Model(), ecorePackage.getEString(), "model", null, 1, 1, EquipmentType.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(batteryRackTypeEClass, BatteryRackType.class, "BatteryRackType", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBatteryRackType_CapacityKWh(), ecorePackage.getEDouble(), "capacityKWh", null, 1, 1,
				BatteryRackType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getBatteryRackType_MinVoltage(), ecorePackage.getEDouble(), "minVoltage", null, 1, 1,
				BatteryRackType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getBatteryRackType_MaxVoltage(), ecorePackage.getEDouble(), "maxVoltage", null, 1, 1,
				BatteryRackType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getBatteryRackType_Chemistry(), this.getBatteryChemistry(), "chemistry", null, 1, 1,
				BatteryRackType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(bmsTypeEClass, BMSType.class, "BMSType", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBMSType_Protocol(), ecorePackage.getEString(), "protocol", null, 1, 1, BMSType.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(inverterTypeEClass, InverterType.class, "InverterType", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getInverterType_RatedPowerKW(), ecorePackage.getEDouble(), "ratedPowerKW", null, 1, 1,
				InverterType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getInverterType_MinDCVoltage(), ecorePackage.getEDouble(), "minDCVoltage", null, 1, 1,
				InverterType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getInverterType_MaxDCVoltage(), ecorePackage.getEDouble(), "maxDCVoltage", null, 0, 1,
				InverterType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(hvacTypeEClass, HVACType.class, "HVACType", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHVACType_CoolingCapacityKW(), ecorePackage.getEDouble(), "coolingCapacityKW", null, 1, 1,
				HVACType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getHVACType_CoolingType(), this.getCoolingType(), "coolingType", null, 1, 1, HVACType.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(equipmentLibraryEClass, EquipmentLibrary.class, "EquipmentLibrary", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEquipmentLibrary_Name(), ecorePackage.getEString(), "name", null, 1, 1,
				EquipmentLibrary.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getEquipmentLibrary_Types(), this.getEquipmentType(), null, "types", null, 0, -1,
				EquipmentLibrary.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(batteryChemistryEEnum, BatteryChemistry.class, "BatteryChemistry");
		addEEnumLiteral(batteryChemistryEEnum, BatteryChemistry.LFP);
		addEEnumLiteral(batteryChemistryEEnum, BatteryChemistry.NMC);

		initEEnum(coolingTypeEEnum, CoolingType.class, "CoolingType");
		addEEnumLiteral(coolingTypeEEnum, CoolingType.AIR);
		addEEnumLiteral(coolingTypeEEnum, CoolingType.LIQUID);

		initEEnum(connectionTypeEEnum, ConnectionType.class, "ConnectionType");
		addEEnumLiteral(connectionTypeEEnum, ConnectionType.DC);
		addEEnumLiteral(connectionTypeEEnum, ConnectionType.AC);
		addEEnumLiteral(connectionTypeEEnum, ConnectionType.COMMUNICATION);
		addEEnumLiteral(connectionTypeEEnum, ConnectionType.CONTROL);

		// Create resource
		createResource(eNS_URI);
	}

} //BESSPackageImpl
