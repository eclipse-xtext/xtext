/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.ui.tests.editor.contentassist.bug287941TestLanguage;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.ui.tests.editor.contentassist.bug287941TestLanguage.Bug287941TestLanguagePackage
 * @generated
 */
public interface Bug287941TestLanguageFactory extends EFactory
{
  /**
   * The singleton instance of the factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  Bug287941TestLanguageFactory eINSTANCE = org.eclipse.xtext.ui.tests.editor.contentassist.bug287941TestLanguage.impl.Bug287941TestLanguageFactoryImpl.init();

  /**
   * Returns a new object of class '<em>Model</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Model</em>'.
   * @generated
   */
  Model createModel();

  /**
   * Returns a new object of class '<em>Import</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Import</em>'.
   * @generated
   */
  Import createImport();

  /**
   * Returns a new object of class '<em>MQ Lquery</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>MQ Lquery</em>'.
   * @generated
   */
  MQLquery createMQLquery();

  /**
   * Returns a new object of class '<em>Select Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Select Entry</em>'.
   * @generated
   */
  SelectEntry createSelectEntry();

  /**
   * Returns a new object of class '<em>From Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>From Entry</em>'.
   * @generated
   */
  FromEntry createFromEntry();

  /**
   * Returns a new object of class '<em>Scope Clause</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Scope Clause</em>'.
   * @generated
   */
  ScopeClause createScopeClause();

  /**
   * Returns a new object of class '<em>Scope</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Scope</em>'.
   * @generated
   */
  Scope createScope();

  /**
   * Returns a new object of class '<em>Resource Scope</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Resource Scope</em>'.
   * @generated
   */
  ResourceScope createResourceScope();

  /**
   * Returns a new object of class '<em>Element Scope</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Element Scope</em>'.
   * @generated
   */
  ElementScope createElementScope();

  /**
   * Returns a new object of class '<em>Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Where Entry</em>'.
   * @generated
   */
  WhereEntry createWhereEntry();

  /**
   * Returns a new object of class '<em>Attribute Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Attribute Where Entry</em>'.
   * @generated
   */
  AttributeWhereEntry createAttributeWhereEntry();

  /**
   * Returns a new object of class '<em>Numeric Attribute Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Numeric Attribute Where Entry</em>'.
   * @generated
   */
  NumericAttributeWhereEntry createNumericAttributeWhereEntry();

  /**
   * Returns a new object of class '<em>Double Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Double Where Entry</em>'.
   * @generated
   */
  DoubleWhereEntry createDoubleWhereEntry();

  /**
   * Returns a new object of class '<em>Long Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Long Where Entry</em>'.
   * @generated
   */
  LongWhereEntry createLongWhereEntry();

  /**
   * Returns a new object of class '<em>Variable Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Variable Where Entry</em>'.
   * @generated
   */
  VariableWhereEntry createVariableWhereEntry();

  /**
   * Returns a new object of class '<em>String Attribute Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>String Attribute Where Entry</em>'.
   * @generated
   */
  StringAttributeWhereEntry createStringAttributeWhereEntry();

  /**
   * Returns a new object of class '<em>Boolean Attribute Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Boolean Attribute Where Entry</em>'.
   * @generated
   */
  BooleanAttributeWhereEntry createBooleanAttributeWhereEntry();

  /**
   * Returns a new object of class '<em>Null Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Null Where Entry</em>'.
   * @generated
   */
  NullWhereEntry createNullWhereEntry();

  /**
   * Returns a new object of class '<em>Reference Alias Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Reference Alias Where Entry</em>'.
   * @generated
   */
  ReferenceAliasWhereEntry createReferenceAliasWhereEntry();

  /**
   * Returns a new object of class '<em>Subselect Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Subselect Where Entry</em>'.
   * @generated
   */
  SubselectWhereEntry createSubselectWhereEntry();

  /**
   * Returns a new object of class '<em>Alias Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Alias Where Entry</em>'.
   * @generated
   */
  AliasWhereEntry createAliasWhereEntry();

  /**
   * Returns a new object of class '<em>Or Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Or Where Entry</em>'.
   * @generated
   */
  OrWhereEntry createOrWhereEntry();

  /**
   * Returns a new object of class '<em>And Where Entry</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>And Where Entry</em>'.
   * @generated
   */
  AndWhereEntry createAndWhereEntry();

  /**
   * Returns the package supported by this factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the package supported by this factory.
   * @generated
   */
  Bug287941TestLanguagePackage getBug287941TestLanguagePackage();

} //Bug287941TestLanguageFactory
