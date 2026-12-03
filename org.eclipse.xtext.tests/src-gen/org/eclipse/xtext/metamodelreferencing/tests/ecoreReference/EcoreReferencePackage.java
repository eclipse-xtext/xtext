/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.metamodelreferencing.tests.ecoreReference;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.xtext.metamodelreferencing.tests.ecorePerNsURI.EcorePerNsURIPackage;

import org.eclipse.xtext.metamodelreferencing.tests.ecorePerPlatformPlugin.EcorePerPlatformPluginPackage;

import org.eclipse.xtext.metamodelreferencing.tests.ecorePerPlatformResource.EcorePerPlatformResourcePackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.EcoreReferenceFactory
 * @model kind="package"
 * @generated
 */
public interface EcoreReferencePackage extends EPackage
{
  /**
   * The package name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNAME = "ecoreReference";

  /**
   * The package namespace URI.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_URI = "http://www.eclipse.org/2011/tmf/xtext/ecoreReference";

  /**
   * The package namespace name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_PREFIX = "ecoreReference";

  /**
   * The singleton instance of the package.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  EcoreReferencePackage eINSTANCE = org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl.init();

  /**
   * The meta object id for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.ModelImpl <em>Model</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.ModelImpl
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getModel()
   * @generated
   */
  int MODEL = 0;

  /**
   * The feature id for the '<em><b>Extends</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__EXTENDS = 0;

  /**
   * The number of structural features of the '<em>Model</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_01Impl <em>My Named Element 01</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_01Impl
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_01()
   * @generated
   */
  int MY_NAMED_ELEMENT_01 = 1;

  /**
   * The feature id for the '<em><b>Name</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__NAME = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__NAME;

  /**
   * The feature id for the '<em><b>EObject Reference1</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EOBJECT_REFERENCE1 = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EOBJECT_REFERENCE1;

  /**
   * The feature id for the '<em><b>EAttribute Reference</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EATTRIBUTE_REFERENCE = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EATTRIBUTE_REFERENCE;

  /**
   * The feature id for the '<em><b>EObject Reference2</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EOBJECT_REFERENCE2 = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EOBJECT_REFERENCE2;

  /**
   * The feature id for the '<em><b>EObject Reference3</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EOBJECT_REFERENCE3 = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EOBJECT_REFERENCE3;

  /**
   * The feature id for the '<em><b>EObject Reference4</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EOBJECT_REFERENCE4 = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EOBJECT_REFERENCE4;

  /**
   * The feature id for the '<em><b>EObject Containment</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01__EOBJECT_CONTAINMENT = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT__EOBJECT_CONTAINMENT;

  /**
   * The number of structural features of the '<em>My Named Element 01</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_01_FEATURE_COUNT = EcorePerNsURIPackage.EXTENDS_NS_URIE_OBJECT_FEATURE_COUNT + 0;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_02Impl <em>My Named Element 02</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_02Impl
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_02()
   * @generated
   */
  int MY_NAMED_ELEMENT_02 = 2;

  /**
   * The feature id for the '<em><b>Name</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__NAME = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__NAME;

  /**
   * The feature id for the '<em><b>EObject Reference1</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__EOBJECT_REFERENCE1 = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__EOBJECT_REFERENCE1;

  /**
   * The feature id for the '<em><b>EObject Reference2</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__EOBJECT_REFERENCE2 = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__EOBJECT_REFERENCE2;

  /**
   * The feature id for the '<em><b>EObject Reference3</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__EOBJECT_REFERENCE3 = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__EOBJECT_REFERENCE3;

  /**
   * The feature id for the '<em><b>EObject Reference4</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__EOBJECT_REFERENCE4 = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__EOBJECT_REFERENCE4;

  /**
   * The feature id for the '<em><b>EObject Containment</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02__EOBJECT_CONTAINMENT = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT__EOBJECT_CONTAINMENT;

  /**
   * The number of structural features of the '<em>My Named Element 02</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_02_FEATURE_COUNT = EcorePerPlatformResourcePackage.EXTENDS_RESOURCE_EOBJECT_FEATURE_COUNT + 0;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_03Impl <em>My Named Element 03</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_03Impl
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_03()
   * @generated
   */
  int MY_NAMED_ELEMENT_03 = 3;

  /**
   * The feature id for the '<em><b>Name</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__NAME = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__NAME;

  /**
   * The feature id for the '<em><b>EObject Reference1</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__EOBJECT_REFERENCE1 = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__EOBJECT_REFERENCE1;

  /**
   * The feature id for the '<em><b>EObject Reference2</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__EOBJECT_REFERENCE2 = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__EOBJECT_REFERENCE2;

  /**
   * The feature id for the '<em><b>EObject Reference3</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__EOBJECT_REFERENCE3 = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__EOBJECT_REFERENCE3;

  /**
   * The feature id for the '<em><b>EObject Reference4</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__EOBJECT_REFERENCE4 = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__EOBJECT_REFERENCE4;

  /**
   * The feature id for the '<em><b>EObject Containment</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03__EOBJECT_CONTAINMENT = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT__EOBJECT_CONTAINMENT;

  /**
   * The number of structural features of the '<em>My Named Element 03</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MY_NAMED_ELEMENT_03_FEATURE_COUNT = EcorePerPlatformPluginPackage.EXTENDS_PLUGIN_EOBJECT_FEATURE_COUNT + 0;


  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.Model <em>Model</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Model</em>'.
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.Model
   * @generated
   */
  EClass getModel();

  /**
   * Returns the meta object for the containment reference list '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.Model#getExtends <em>Extends</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference list '<em>Extends</em>'.
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.Model#getExtends()
   * @see #getModel()
   * @generated
   */
  EReference getModel_Extends();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_01 <em>My Named Element 01</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>My Named Element 01</em>'.
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_01
   * @generated
   */
  EClass getMyNamedElement_01();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_02 <em>My Named Element 02</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>My Named Element 02</em>'.
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_02
   * @generated
   */
  EClass getMyNamedElement_02();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_03 <em>My Named Element 03</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>My Named Element 03</em>'.
   * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.MyNamedElement_03
   * @generated
   */
  EClass getMyNamedElement_03();

  /**
   * Returns the factory that creates the instances of the model.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the factory that creates the instances of the model.
   * @generated
   */
  EcoreReferenceFactory getEcoreReferenceFactory();

  /**
   * <!-- begin-user-doc -->
   * Defines literals for the meta objects that represent
   * <ul>
   *   <li>each class,</li>
   *   <li>each feature of each class,</li>
   *   <li>each enum,</li>
   *   <li>and each data type</li>
   * </ul>
   * <!-- end-user-doc -->
   * @generated
   */
  interface Literals
  {
    /**
     * The meta object literal for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.ModelImpl <em>Model</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.ModelImpl
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getModel()
     * @generated
     */
    EClass MODEL = eINSTANCE.getModel();

    /**
     * The meta object literal for the '<em><b>Extends</b></em>' containment reference list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__EXTENDS = eINSTANCE.getModel_Extends();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_01Impl <em>My Named Element 01</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_01Impl
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_01()
     * @generated
     */
    EClass MY_NAMED_ELEMENT_01 = eINSTANCE.getMyNamedElement_01();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_02Impl <em>My Named Element 02</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_02Impl
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_02()
     * @generated
     */
    EClass MY_NAMED_ELEMENT_02 = eINSTANCE.getMyNamedElement_02();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_03Impl <em>My Named Element 03</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.MyNamedElement_03Impl
     * @see org.eclipse.xtext.metamodelreferencing.tests.ecoreReference.impl.EcoreReferencePackageImpl#getMyNamedElement_03()
     * @generated
     */
    EClass MY_NAMED_ELEMENT_03 = eINSTANCE.getMyNamedElement_03();

  }

} //EcoreReferencePackage
