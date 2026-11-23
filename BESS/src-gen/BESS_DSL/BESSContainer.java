/**
 */
package BESS_DSL;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Container</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.BESSContainer#getName <em>Name</em>}</li>
 *   <li>{@link BESS_DSL.BESSContainer#getEquipment <em>Equipment</em>}</li>
 *   <li>{@link BESS_DSL.BESSContainer#getConnections <em>Connections</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getBESSContainer()
 * @model
 * @generated
 */
public interface BESSContainer extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see BESS_DSL.BESSPackage#getBESSContainer_Name()
	 * @model required="true" ordered="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link BESS_DSL.BESSContainer#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Equipment</b></em>' containment reference list.
	 * The list contents are of type {@link BESS_DSL.Equipment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Equipment</em>' containment reference list.
	 * @see BESS_DSL.BESSPackage#getBESSContainer_Equipment()
	 * @model containment="true"
	 * @generated
	 */
	EList<Equipment> getEquipment();

	/**
	 * Returns the value of the '<em><b>Connections</b></em>' containment reference list.
	 * The list contents are of type {@link BESS_DSL.Connection}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Connections</em>' containment reference list.
	 * @see BESS_DSL.BESSPackage#getBESSContainer_Connections()
	 * @model containment="true"
	 * @generated
	 */
	EList<Connection> getConnections();

} // BESSContainer
