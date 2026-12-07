/**
 */
package BESS_DSL;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Equipment Library</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link BESS_DSL.EquipmentLibrary#getName <em>Name</em>}</li>
 *   <li>{@link BESS_DSL.EquipmentLibrary#getTypes <em>Types</em>}</li>
 * </ul>
 *
 * @see BESS_DSL.BESSPackage#getEquipmentLibrary()
 * @model
 * @generated
 */
public interface EquipmentLibrary extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see BESS_DSL.BESSPackage#getEquipmentLibrary_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link BESS_DSL.EquipmentLibrary#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Types</b></em>' containment reference list.
	 * The list contents are of type {@link BESS_DSL.EquipmentType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Types</em>' containment reference list.
	 * @see BESS_DSL.BESSPackage#getEquipmentLibrary_Types()
	 * @model containment="true"
	 * @generated
	 */
	EList<EquipmentType> getTypes();

} // EquipmentLibrary
