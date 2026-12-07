/**
 */
package BESS_DSL.util;

import BESS_DSL.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see BESS_DSL.BESSPackage
 * @generated
 */
public class BESSAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static BESSPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BESSAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = BESSPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BESSSwitch<Adapter> modelSwitch = new BESSSwitch<Adapter>() {
		@Override
		public Adapter caseBESSContainer(BESSContainer object) {
			return createBESSContainerAdapter();
		}

		@Override
		public Adapter caseEquipment(Equipment object) {
			return createEquipmentAdapter();
		}

		@Override
		public Adapter caseBatteryRack(BatteryRack object) {
			return createBatteryRackAdapter();
		}

		@Override
		public Adapter caseBMS(BMS object) {
			return createBMSAdapter();
		}

		@Override
		public Adapter caseInverter(Inverter object) {
			return createInverterAdapter();
		}

		@Override
		public Adapter caseHVAC(HVAC object) {
			return createHVACAdapter();
		}

		@Override
		public Adapter caseConnection(Connection object) {
			return createConnectionAdapter();
		}

		@Override
		public Adapter caseEquipmentType(EquipmentType object) {
			return createEquipmentTypeAdapter();
		}

		@Override
		public Adapter caseBatteryRackType(BatteryRackType object) {
			return createBatteryRackTypeAdapter();
		}

		@Override
		public Adapter caseBMSType(BMSType object) {
			return createBMSTypeAdapter();
		}

		@Override
		public Adapter caseInverterType(InverterType object) {
			return createInverterTypeAdapter();
		}

		@Override
		public Adapter caseHVACType(HVACType object) {
			return createHVACTypeAdapter();
		}

		@Override
		public Adapter caseEquipmentLibrary(EquipmentLibrary object) {
			return createEquipmentLibraryAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.BESSContainer <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.BESSContainer
	 * @generated
	 */
	public Adapter createBESSContainerAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.Equipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.Equipment
	 * @generated
	 */
	public Adapter createEquipmentAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.BatteryRack <em>Battery Rack</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.BatteryRack
	 * @generated
	 */
	public Adapter createBatteryRackAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.BMS <em>BMS</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.BMS
	 * @generated
	 */
	public Adapter createBMSAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.Inverter <em>Inverter</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.Inverter
	 * @generated
	 */
	public Adapter createInverterAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.HVAC <em>HVAC</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.HVAC
	 * @generated
	 */
	public Adapter createHVACAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.Connection <em>Connection</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.Connection
	 * @generated
	 */
	public Adapter createConnectionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.EquipmentType <em>Equipment Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.EquipmentType
	 * @generated
	 */
	public Adapter createEquipmentTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.BatteryRackType <em>Battery Rack Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.BatteryRackType
	 * @generated
	 */
	public Adapter createBatteryRackTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.BMSType <em>BMS Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.BMSType
	 * @generated
	 */
	public Adapter createBMSTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.InverterType <em>Inverter Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.InverterType
	 * @generated
	 */
	public Adapter createInverterTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.HVACType <em>HVAC Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.HVACType
	 * @generated
	 */
	public Adapter createHVACTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link BESS_DSL.EquipmentLibrary <em>Equipment Library</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see BESS_DSL.EquipmentLibrary
	 * @generated
	 */
	public Adapter createEquipmentLibraryAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //BESSAdapterFactory
