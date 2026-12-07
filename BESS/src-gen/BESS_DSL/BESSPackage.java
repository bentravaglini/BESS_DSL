/**
 */
package BESS_DSL;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see BESS_DSL.BESSFactory
 * @model kind="package"
 * @generated
 */
public interface BESSPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "BESS_DSL";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/bESS";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "bESS";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	BESSPackage eINSTANCE = BESS_DSL.impl.BESSPackageImpl.init();

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.BESSContainerImpl <em>Container</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.BESSContainerImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getBESSContainer()
	 * @generated
	 */
	int BESS_CONTAINER = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BESS_CONTAINER__NAME = 0;

	/**
	 * The feature id for the '<em><b>Equipment</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BESS_CONTAINER__EQUIPMENT = 1;

	/**
	 * The feature id for the '<em><b>Connections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BESS_CONTAINER__CONNECTIONS = 2;

	/**
	 * The number of structural features of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BESS_CONTAINER_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BESS_CONTAINER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.EquipmentImpl <em>Equipment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.EquipmentImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getEquipment()
	 * @generated
	 */
	int EQUIPMENT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__ID = 0;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__MANUFACTURER = 1;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__MODEL = 2;

	/**
	 * The number of structural features of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.BatteryRackImpl <em>Battery Rack</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.BatteryRackImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryRack()
	 * @generated
	 */
	int BATTERY_RACK = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__MANUFACTURER = EQUIPMENT__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__MODEL = EQUIPMENT__MODEL;

	/**
	 * The feature id for the '<em><b>Capacity KWh</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__CAPACITY_KWH = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Min Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__MIN_VOLTAGE = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Chemistry</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__CHEMISTRY = EQUIPMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Bms</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__BMS = EQUIPMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Max Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__MAX_VOLTAGE = EQUIPMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK__TYPE = EQUIPMENT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Battery Rack</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Battery Rack</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.BMSImpl <em>BMS</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.BMSImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getBMS()
	 * @generated
	 */
	int BMS = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS__MANUFACTURER = EQUIPMENT__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS__MODEL = EQUIPMENT__MODEL;

	/**
	 * The feature id for the '<em><b>Protocol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS__PROTOCOL = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS__TYPE = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>BMS</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>BMS</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.InverterImpl <em>Inverter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.InverterImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getInverter()
	 * @generated
	 */
	int INVERTER = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__MANUFACTURER = EQUIPMENT__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__MODEL = EQUIPMENT__MODEL;

	/**
	 * The feature id for the '<em><b>Rated Power KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__RATED_POWER_KW = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Min DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__MIN_DC_VOLTAGE = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__MAX_DC_VOLTAGE = EQUIPMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER__TYPE = EQUIPMENT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Inverter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Inverter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.HVACImpl <em>HVAC</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.HVACImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getHVAC()
	 * @generated
	 */
	int HVAC = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__MANUFACTURER = EQUIPMENT__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__MODEL = EQUIPMENT__MODEL;

	/**
	 * The feature id for the '<em><b>Cooling Capacity KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__COOLING_CAPACITY_KW = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cooling Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__COOLING_TYPE = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__TYPE = EQUIPMENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.ConnectionImpl <em>Connection</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.ConnectionImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getConnection()
	 * @generated
	 */
	int CONNECTION = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION__ID = 0;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION__SOURCE = 1;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION__TARGET = 2;

	/**
	 * The feature id for the '<em><b>Connection Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION__CONNECTION_TYPE = 3;

	/**
	 * The number of structural features of the '<em>Connection</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Connection</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.EquipmentTypeImpl <em>Equipment Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.EquipmentTypeImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getEquipmentType()
	 * @generated
	 */
	int EQUIPMENT_TYPE = 7;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_TYPE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_TYPE__MANUFACTURER = 1;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_TYPE__MODEL = 2;

	/**
	 * The number of structural features of the '<em>Equipment Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_TYPE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Equipment Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_TYPE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.BatteryRackTypeImpl <em>Battery Rack Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.BatteryRackTypeImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryRackType()
	 * @generated
	 */
	int BATTERY_RACK_TYPE = 8;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__NAME = EQUIPMENT_TYPE__NAME;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__MANUFACTURER = EQUIPMENT_TYPE__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__MODEL = EQUIPMENT_TYPE__MODEL;

	/**
	 * The feature id for the '<em><b>Capacity KWh</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__CAPACITY_KWH = EQUIPMENT_TYPE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Min Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__MIN_VOLTAGE = EQUIPMENT_TYPE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__MAX_VOLTAGE = EQUIPMENT_TYPE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Chemistry</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE__CHEMISTRY = EQUIPMENT_TYPE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Battery Rack Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE_FEATURE_COUNT = EQUIPMENT_TYPE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Battery Rack Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BATTERY_RACK_TYPE_OPERATION_COUNT = EQUIPMENT_TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.BMSTypeImpl <em>BMS Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.BMSTypeImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getBMSType()
	 * @generated
	 */
	int BMS_TYPE = 9;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE__NAME = EQUIPMENT_TYPE__NAME;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE__MANUFACTURER = EQUIPMENT_TYPE__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE__MODEL = EQUIPMENT_TYPE__MODEL;

	/**
	 * The feature id for the '<em><b>Protocol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE__PROTOCOL = EQUIPMENT_TYPE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>BMS Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE_FEATURE_COUNT = EQUIPMENT_TYPE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>BMS Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BMS_TYPE_OPERATION_COUNT = EQUIPMENT_TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.InverterTypeImpl <em>Inverter Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.InverterTypeImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getInverterType()
	 * @generated
	 */
	int INVERTER_TYPE = 10;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__NAME = EQUIPMENT_TYPE__NAME;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__MANUFACTURER = EQUIPMENT_TYPE__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__MODEL = EQUIPMENT_TYPE__MODEL;

	/**
	 * The feature id for the '<em><b>Rated Power KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__RATED_POWER_KW = EQUIPMENT_TYPE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Min DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__MIN_DC_VOLTAGE = EQUIPMENT_TYPE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max DC Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE__MAX_DC_VOLTAGE = EQUIPMENT_TYPE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Inverter Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE_FEATURE_COUNT = EQUIPMENT_TYPE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Inverter Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERTER_TYPE_OPERATION_COUNT = EQUIPMENT_TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.HVACTypeImpl <em>HVAC Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.HVACTypeImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getHVACType()
	 * @generated
	 */
	int HVAC_TYPE = 11;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE__NAME = EQUIPMENT_TYPE__NAME;

	/**
	 * The feature id for the '<em><b>Manufacturer</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE__MANUFACTURER = EQUIPMENT_TYPE__MANUFACTURER;

	/**
	 * The feature id for the '<em><b>Model</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE__MODEL = EQUIPMENT_TYPE__MODEL;

	/**
	 * The feature id for the '<em><b>Cooling Capacity KW</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE__COOLING_CAPACITY_KW = EQUIPMENT_TYPE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cooling Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE__COOLING_TYPE = EQUIPMENT_TYPE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>HVAC Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE_FEATURE_COUNT = EQUIPMENT_TYPE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>HVAC Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_TYPE_OPERATION_COUNT = EQUIPMENT_TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.impl.EquipmentLibraryImpl <em>Equipment Library</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.impl.EquipmentLibraryImpl
	 * @see BESS_DSL.impl.BESSPackageImpl#getEquipmentLibrary()
	 * @generated
	 */
	int EQUIPMENT_LIBRARY = 12;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_LIBRARY__NAME = 0;

	/**
	 * The feature id for the '<em><b>Types</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_LIBRARY__TYPES = 1;

	/**
	 * The number of structural features of the '<em>Equipment Library</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_LIBRARY_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Equipment Library</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_LIBRARY_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link BESS_DSL.BatteryChemistry <em>Battery Chemistry</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.BatteryChemistry
	 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryChemistry()
	 * @generated
	 */
	int BATTERY_CHEMISTRY = 13;

	/**
	 * The meta object id for the '{@link BESS_DSL.CoolingType <em>Cooling Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.CoolingType
	 * @see BESS_DSL.impl.BESSPackageImpl#getCoolingType()
	 * @generated
	 */
	int COOLING_TYPE = 14;

	/**
	 * The meta object id for the '{@link BESS_DSL.ConnectionType <em>Connection Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see BESS_DSL.ConnectionType
	 * @see BESS_DSL.impl.BESSPackageImpl#getConnectionType()
	 * @generated
	 */
	int CONNECTION_TYPE = 15;

	/**
	 * Returns the meta object for class '{@link BESS_DSL.BESSContainer <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Container</em>'.
	 * @see BESS_DSL.BESSContainer
	 * @generated
	 */
	EClass getBESSContainer();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BESSContainer#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see BESS_DSL.BESSContainer#getName()
	 * @see #getBESSContainer()
	 * @generated
	 */
	EAttribute getBESSContainer_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link BESS_DSL.BESSContainer#getEquipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Equipment</em>'.
	 * @see BESS_DSL.BESSContainer#getEquipment()
	 * @see #getBESSContainer()
	 * @generated
	 */
	EReference getBESSContainer_Equipment();

	/**
	 * Returns the meta object for the containment reference list '{@link BESS_DSL.BESSContainer#getConnections <em>Connections</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Connections</em>'.
	 * @see BESS_DSL.BESSContainer#getConnections()
	 * @see #getBESSContainer()
	 * @generated
	 */
	EReference getBESSContainer_Connections();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.Equipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equipment</em>'.
	 * @see BESS_DSL.Equipment
	 * @generated
	 */
	EClass getEquipment();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Equipment#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see BESS_DSL.Equipment#getId()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_Id();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Equipment#getManufacturer <em>Manufacturer</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Manufacturer</em>'.
	 * @see BESS_DSL.Equipment#getManufacturer()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_Manufacturer();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Equipment#getModel <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Model</em>'.
	 * @see BESS_DSL.Equipment#getModel()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_Model();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.BatteryRack <em>Battery Rack</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Battery Rack</em>'.
	 * @see BESS_DSL.BatteryRack
	 * @generated
	 */
	EClass getBatteryRack();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRack#getCapacityKWh <em>Capacity KWh</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacity KWh</em>'.
	 * @see BESS_DSL.BatteryRack#getCapacityKWh()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EAttribute getBatteryRack_CapacityKWh();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRack#getMinVoltage <em>Min Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Voltage</em>'.
	 * @see BESS_DSL.BatteryRack#getMinVoltage()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EAttribute getBatteryRack_MinVoltage();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRack#getChemistry <em>Chemistry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Chemistry</em>'.
	 * @see BESS_DSL.BatteryRack#getChemistry()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EAttribute getBatteryRack_Chemistry();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.BatteryRack#getBms <em>Bms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Bms</em>'.
	 * @see BESS_DSL.BatteryRack#getBms()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EReference getBatteryRack_Bms();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRack#getMaxVoltage <em>Max Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Voltage</em>'.
	 * @see BESS_DSL.BatteryRack#getMaxVoltage()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EAttribute getBatteryRack_MaxVoltage();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.BatteryRack#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Type</em>'.
	 * @see BESS_DSL.BatteryRack#getType()
	 * @see #getBatteryRack()
	 * @generated
	 */
	EReference getBatteryRack_Type();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.BMS <em>BMS</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>BMS</em>'.
	 * @see BESS_DSL.BMS
	 * @generated
	 */
	EClass getBMS();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BMS#getProtocol <em>Protocol</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protocol</em>'.
	 * @see BESS_DSL.BMS#getProtocol()
	 * @see #getBMS()
	 * @generated
	 */
	EAttribute getBMS_Protocol();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.BMS#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Type</em>'.
	 * @see BESS_DSL.BMS#getType()
	 * @see #getBMS()
	 * @generated
	 */
	EReference getBMS_Type();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.Inverter <em>Inverter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inverter</em>'.
	 * @see BESS_DSL.Inverter
	 * @generated
	 */
	EClass getInverter();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Inverter#getRatedPowerKW <em>Rated Power KW</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rated Power KW</em>'.
	 * @see BESS_DSL.Inverter#getRatedPowerKW()
	 * @see #getInverter()
	 * @generated
	 */
	EAttribute getInverter_RatedPowerKW();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Inverter#getMinDCVoltage <em>Min DC Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min DC Voltage</em>'.
	 * @see BESS_DSL.Inverter#getMinDCVoltage()
	 * @see #getInverter()
	 * @generated
	 */
	EAttribute getInverter_MinDCVoltage();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Inverter#getMaxDCVoltage <em>Max DC Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max DC Voltage</em>'.
	 * @see BESS_DSL.Inverter#getMaxDCVoltage()
	 * @see #getInverter()
	 * @generated
	 */
	EAttribute getInverter_MaxDCVoltage();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.Inverter#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Type</em>'.
	 * @see BESS_DSL.Inverter#getType()
	 * @see #getInverter()
	 * @generated
	 */
	EReference getInverter_Type();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.HVAC <em>HVAC</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>HVAC</em>'.
	 * @see BESS_DSL.HVAC
	 * @generated
	 */
	EClass getHVAC();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.HVAC#getCoolingCapacityKW <em>Cooling Capacity KW</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cooling Capacity KW</em>'.
	 * @see BESS_DSL.HVAC#getCoolingCapacityKW()
	 * @see #getHVAC()
	 * @generated
	 */
	EAttribute getHVAC_CoolingCapacityKW();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.HVAC#getCoolingType <em>Cooling Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cooling Type</em>'.
	 * @see BESS_DSL.HVAC#getCoolingType()
	 * @see #getHVAC()
	 * @generated
	 */
	EAttribute getHVAC_CoolingType();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.HVAC#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Type</em>'.
	 * @see BESS_DSL.HVAC#getType()
	 * @see #getHVAC()
	 * @generated
	 */
	EReference getHVAC_Type();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.Connection <em>Connection</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Connection</em>'.
	 * @see BESS_DSL.Connection
	 * @generated
	 */
	EClass getConnection();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Connection#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see BESS_DSL.Connection#getId()
	 * @see #getConnection()
	 * @generated
	 */
	EAttribute getConnection_Id();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.Connection#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Source</em>'.
	 * @see BESS_DSL.Connection#getSource()
	 * @see #getConnection()
	 * @generated
	 */
	EReference getConnection_Source();

	/**
	 * Returns the meta object for the reference '{@link BESS_DSL.Connection#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see BESS_DSL.Connection#getTarget()
	 * @see #getConnection()
	 * @generated
	 */
	EReference getConnection_Target();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.Connection#getConnectionType <em>Connection Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Connection Type</em>'.
	 * @see BESS_DSL.Connection#getConnectionType()
	 * @see #getConnection()
	 * @generated
	 */
	EAttribute getConnection_ConnectionType();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.EquipmentType <em>Equipment Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equipment Type</em>'.
	 * @see BESS_DSL.EquipmentType
	 * @generated
	 */
	EClass getEquipmentType();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.EquipmentType#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see BESS_DSL.EquipmentType#getName()
	 * @see #getEquipmentType()
	 * @generated
	 */
	EAttribute getEquipmentType_Name();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.EquipmentType#getManufacturer <em>Manufacturer</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Manufacturer</em>'.
	 * @see BESS_DSL.EquipmentType#getManufacturer()
	 * @see #getEquipmentType()
	 * @generated
	 */
	EAttribute getEquipmentType_Manufacturer();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.EquipmentType#getModel <em>Model</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Model</em>'.
	 * @see BESS_DSL.EquipmentType#getModel()
	 * @see #getEquipmentType()
	 * @generated
	 */
	EAttribute getEquipmentType_Model();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.BatteryRackType <em>Battery Rack Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Battery Rack Type</em>'.
	 * @see BESS_DSL.BatteryRackType
	 * @generated
	 */
	EClass getBatteryRackType();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRackType#getCapacityKWh <em>Capacity KWh</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacity KWh</em>'.
	 * @see BESS_DSL.BatteryRackType#getCapacityKWh()
	 * @see #getBatteryRackType()
	 * @generated
	 */
	EAttribute getBatteryRackType_CapacityKWh();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRackType#getMinVoltage <em>Min Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Voltage</em>'.
	 * @see BESS_DSL.BatteryRackType#getMinVoltage()
	 * @see #getBatteryRackType()
	 * @generated
	 */
	EAttribute getBatteryRackType_MinVoltage();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRackType#getMaxVoltage <em>Max Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Voltage</em>'.
	 * @see BESS_DSL.BatteryRackType#getMaxVoltage()
	 * @see #getBatteryRackType()
	 * @generated
	 */
	EAttribute getBatteryRackType_MaxVoltage();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BatteryRackType#getChemistry <em>Chemistry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Chemistry</em>'.
	 * @see BESS_DSL.BatteryRackType#getChemistry()
	 * @see #getBatteryRackType()
	 * @generated
	 */
	EAttribute getBatteryRackType_Chemistry();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.BMSType <em>BMS Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>BMS Type</em>'.
	 * @see BESS_DSL.BMSType
	 * @generated
	 */
	EClass getBMSType();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.BMSType#getProtocol <em>Protocol</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protocol</em>'.
	 * @see BESS_DSL.BMSType#getProtocol()
	 * @see #getBMSType()
	 * @generated
	 */
	EAttribute getBMSType_Protocol();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.InverterType <em>Inverter Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inverter Type</em>'.
	 * @see BESS_DSL.InverterType
	 * @generated
	 */
	EClass getInverterType();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.InverterType#getRatedPowerKW <em>Rated Power KW</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rated Power KW</em>'.
	 * @see BESS_DSL.InverterType#getRatedPowerKW()
	 * @see #getInverterType()
	 * @generated
	 */
	EAttribute getInverterType_RatedPowerKW();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.InverterType#getMinDCVoltage <em>Min DC Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min DC Voltage</em>'.
	 * @see BESS_DSL.InverterType#getMinDCVoltage()
	 * @see #getInverterType()
	 * @generated
	 */
	EAttribute getInverterType_MinDCVoltage();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.InverterType#getMaxDCVoltage <em>Max DC Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max DC Voltage</em>'.
	 * @see BESS_DSL.InverterType#getMaxDCVoltage()
	 * @see #getInverterType()
	 * @generated
	 */
	EAttribute getInverterType_MaxDCVoltage();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.HVACType <em>HVAC Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>HVAC Type</em>'.
	 * @see BESS_DSL.HVACType
	 * @generated
	 */
	EClass getHVACType();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.HVACType#getCoolingCapacityKW <em>Cooling Capacity KW</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cooling Capacity KW</em>'.
	 * @see BESS_DSL.HVACType#getCoolingCapacityKW()
	 * @see #getHVACType()
	 * @generated
	 */
	EAttribute getHVACType_CoolingCapacityKW();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.HVACType#getCoolingType <em>Cooling Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cooling Type</em>'.
	 * @see BESS_DSL.HVACType#getCoolingType()
	 * @see #getHVACType()
	 * @generated
	 */
	EAttribute getHVACType_CoolingType();

	/**
	 * Returns the meta object for class '{@link BESS_DSL.EquipmentLibrary <em>Equipment Library</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equipment Library</em>'.
	 * @see BESS_DSL.EquipmentLibrary
	 * @generated
	 */
	EClass getEquipmentLibrary();

	/**
	 * Returns the meta object for the attribute '{@link BESS_DSL.EquipmentLibrary#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see BESS_DSL.EquipmentLibrary#getName()
	 * @see #getEquipmentLibrary()
	 * @generated
	 */
	EAttribute getEquipmentLibrary_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link BESS_DSL.EquipmentLibrary#getTypes <em>Types</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Types</em>'.
	 * @see BESS_DSL.EquipmentLibrary#getTypes()
	 * @see #getEquipmentLibrary()
	 * @generated
	 */
	EReference getEquipmentLibrary_Types();

	/**
	 * Returns the meta object for enum '{@link BESS_DSL.BatteryChemistry <em>Battery Chemistry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Battery Chemistry</em>'.
	 * @see BESS_DSL.BatteryChemistry
	 * @generated
	 */
	EEnum getBatteryChemistry();

	/**
	 * Returns the meta object for enum '{@link BESS_DSL.CoolingType <em>Cooling Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Cooling Type</em>'.
	 * @see BESS_DSL.CoolingType
	 * @generated
	 */
	EEnum getCoolingType();

	/**
	 * Returns the meta object for enum '{@link BESS_DSL.ConnectionType <em>Connection Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Connection Type</em>'.
	 * @see BESS_DSL.ConnectionType
	 * @generated
	 */
	EEnum getConnectionType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	BESSFactory getBESSFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.BESSContainerImpl <em>Container</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.BESSContainerImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getBESSContainer()
		 * @generated
		 */
		EClass BESS_CONTAINER = eINSTANCE.getBESSContainer();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BESS_CONTAINER__NAME = eINSTANCE.getBESSContainer_Name();

		/**
		 * The meta object literal for the '<em><b>Equipment</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BESS_CONTAINER__EQUIPMENT = eINSTANCE.getBESSContainer_Equipment();

		/**
		 * The meta object literal for the '<em><b>Connections</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BESS_CONTAINER__CONNECTIONS = eINSTANCE.getBESSContainer_Connections();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.EquipmentImpl <em>Equipment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.EquipmentImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getEquipment()
		 * @generated
		 */
		EClass EQUIPMENT = eINSTANCE.getEquipment();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__ID = eINSTANCE.getEquipment_Id();

		/**
		 * The meta object literal for the '<em><b>Manufacturer</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__MANUFACTURER = eINSTANCE.getEquipment_Manufacturer();

		/**
		 * The meta object literal for the '<em><b>Model</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__MODEL = eINSTANCE.getEquipment_Model();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.BatteryRackImpl <em>Battery Rack</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.BatteryRackImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryRack()
		 * @generated
		 */
		EClass BATTERY_RACK = eINSTANCE.getBatteryRack();

		/**
		 * The meta object literal for the '<em><b>Capacity KWh</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK__CAPACITY_KWH = eINSTANCE.getBatteryRack_CapacityKWh();

		/**
		 * The meta object literal for the '<em><b>Min Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK__MIN_VOLTAGE = eINSTANCE.getBatteryRack_MinVoltage();

		/**
		 * The meta object literal for the '<em><b>Chemistry</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK__CHEMISTRY = eINSTANCE.getBatteryRack_Chemistry();

		/**
		 * The meta object literal for the '<em><b>Bms</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BATTERY_RACK__BMS = eINSTANCE.getBatteryRack_Bms();

		/**
		 * The meta object literal for the '<em><b>Max Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK__MAX_VOLTAGE = eINSTANCE.getBatteryRack_MaxVoltage();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BATTERY_RACK__TYPE = eINSTANCE.getBatteryRack_Type();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.BMSImpl <em>BMS</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.BMSImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getBMS()
		 * @generated
		 */
		EClass BMS = eINSTANCE.getBMS();

		/**
		 * The meta object literal for the '<em><b>Protocol</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BMS__PROTOCOL = eINSTANCE.getBMS_Protocol();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BMS__TYPE = eINSTANCE.getBMS_Type();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.InverterImpl <em>Inverter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.InverterImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getInverter()
		 * @generated
		 */
		EClass INVERTER = eINSTANCE.getInverter();

		/**
		 * The meta object literal for the '<em><b>Rated Power KW</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER__RATED_POWER_KW = eINSTANCE.getInverter_RatedPowerKW();

		/**
		 * The meta object literal for the '<em><b>Min DC Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER__MIN_DC_VOLTAGE = eINSTANCE.getInverter_MinDCVoltage();

		/**
		 * The meta object literal for the '<em><b>Max DC Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER__MAX_DC_VOLTAGE = eINSTANCE.getInverter_MaxDCVoltage();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INVERTER__TYPE = eINSTANCE.getInverter_Type();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.HVACImpl <em>HVAC</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.HVACImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getHVAC()
		 * @generated
		 */
		EClass HVAC = eINSTANCE.getHVAC();

		/**
		 * The meta object literal for the '<em><b>Cooling Capacity KW</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC__COOLING_CAPACITY_KW = eINSTANCE.getHVAC_CoolingCapacityKW();

		/**
		 * The meta object literal for the '<em><b>Cooling Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC__COOLING_TYPE = eINSTANCE.getHVAC_CoolingType();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HVAC__TYPE = eINSTANCE.getHVAC_Type();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.ConnectionImpl <em>Connection</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.ConnectionImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getConnection()
		 * @generated
		 */
		EClass CONNECTION = eINSTANCE.getConnection();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONNECTION__ID = eINSTANCE.getConnection_Id();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONNECTION__SOURCE = eINSTANCE.getConnection_Source();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONNECTION__TARGET = eINSTANCE.getConnection_Target();

		/**
		 * The meta object literal for the '<em><b>Connection Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONNECTION__CONNECTION_TYPE = eINSTANCE.getConnection_ConnectionType();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.EquipmentTypeImpl <em>Equipment Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.EquipmentTypeImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getEquipmentType()
		 * @generated
		 */
		EClass EQUIPMENT_TYPE = eINSTANCE.getEquipmentType();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT_TYPE__NAME = eINSTANCE.getEquipmentType_Name();

		/**
		 * The meta object literal for the '<em><b>Manufacturer</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT_TYPE__MANUFACTURER = eINSTANCE.getEquipmentType_Manufacturer();

		/**
		 * The meta object literal for the '<em><b>Model</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT_TYPE__MODEL = eINSTANCE.getEquipmentType_Model();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.BatteryRackTypeImpl <em>Battery Rack Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.BatteryRackTypeImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryRackType()
		 * @generated
		 */
		EClass BATTERY_RACK_TYPE = eINSTANCE.getBatteryRackType();

		/**
		 * The meta object literal for the '<em><b>Capacity KWh</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK_TYPE__CAPACITY_KWH = eINSTANCE.getBatteryRackType_CapacityKWh();

		/**
		 * The meta object literal for the '<em><b>Min Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK_TYPE__MIN_VOLTAGE = eINSTANCE.getBatteryRackType_MinVoltage();

		/**
		 * The meta object literal for the '<em><b>Max Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK_TYPE__MAX_VOLTAGE = eINSTANCE.getBatteryRackType_MaxVoltage();

		/**
		 * The meta object literal for the '<em><b>Chemistry</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BATTERY_RACK_TYPE__CHEMISTRY = eINSTANCE.getBatteryRackType_Chemistry();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.BMSTypeImpl <em>BMS Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.BMSTypeImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getBMSType()
		 * @generated
		 */
		EClass BMS_TYPE = eINSTANCE.getBMSType();

		/**
		 * The meta object literal for the '<em><b>Protocol</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BMS_TYPE__PROTOCOL = eINSTANCE.getBMSType_Protocol();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.InverterTypeImpl <em>Inverter Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.InverterTypeImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getInverterType()
		 * @generated
		 */
		EClass INVERTER_TYPE = eINSTANCE.getInverterType();

		/**
		 * The meta object literal for the '<em><b>Rated Power KW</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER_TYPE__RATED_POWER_KW = eINSTANCE.getInverterType_RatedPowerKW();

		/**
		 * The meta object literal for the '<em><b>Min DC Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER_TYPE__MIN_DC_VOLTAGE = eINSTANCE.getInverterType_MinDCVoltage();

		/**
		 * The meta object literal for the '<em><b>Max DC Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INVERTER_TYPE__MAX_DC_VOLTAGE = eINSTANCE.getInverterType_MaxDCVoltage();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.HVACTypeImpl <em>HVAC Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.HVACTypeImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getHVACType()
		 * @generated
		 */
		EClass HVAC_TYPE = eINSTANCE.getHVACType();

		/**
		 * The meta object literal for the '<em><b>Cooling Capacity KW</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC_TYPE__COOLING_CAPACITY_KW = eINSTANCE.getHVACType_CoolingCapacityKW();

		/**
		 * The meta object literal for the '<em><b>Cooling Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC_TYPE__COOLING_TYPE = eINSTANCE.getHVACType_CoolingType();

		/**
		 * The meta object literal for the '{@link BESS_DSL.impl.EquipmentLibraryImpl <em>Equipment Library</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.impl.EquipmentLibraryImpl
		 * @see BESS_DSL.impl.BESSPackageImpl#getEquipmentLibrary()
		 * @generated
		 */
		EClass EQUIPMENT_LIBRARY = eINSTANCE.getEquipmentLibrary();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT_LIBRARY__NAME = eINSTANCE.getEquipmentLibrary_Name();

		/**
		 * The meta object literal for the '<em><b>Types</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EQUIPMENT_LIBRARY__TYPES = eINSTANCE.getEquipmentLibrary_Types();

		/**
		 * The meta object literal for the '{@link BESS_DSL.BatteryChemistry <em>Battery Chemistry</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.BatteryChemistry
		 * @see BESS_DSL.impl.BESSPackageImpl#getBatteryChemistry()
		 * @generated
		 */
		EEnum BATTERY_CHEMISTRY = eINSTANCE.getBatteryChemistry();

		/**
		 * The meta object literal for the '{@link BESS_DSL.CoolingType <em>Cooling Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.CoolingType
		 * @see BESS_DSL.impl.BESSPackageImpl#getCoolingType()
		 * @generated
		 */
		EEnum COOLING_TYPE = eINSTANCE.getCoolingType();

		/**
		 * The meta object literal for the '{@link BESS_DSL.ConnectionType <em>Connection Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see BESS_DSL.ConnectionType
		 * @see BESS_DSL.impl.BESSPackageImpl#getConnectionType()
		 * @generated
		 */
		EEnum CONNECTION_TYPE = eINSTANCE.getConnectionType();

	}

} //BESSPackage
