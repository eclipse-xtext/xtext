/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.serializer.assignmentFinderTest;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.serializer.assignmentFinderTest.AssignmentFinderTestPackage
 * @generated
 */
public interface AssignmentFinderTestFactory extends EFactory
{
  /**
   * The singleton instance of the factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  AssignmentFinderTestFactory eINSTANCE = org.eclipse.xtext.serializer.assignmentFinderTest.impl.AssignmentFinderTestFactoryImpl.init();

  /**
   * Returns a new object of class '<em>Model</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Model</em>'.
   * @generated
   */
  Model createModel();

  /**
   * Returns a new object of class '<em>Keyword Val</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Keyword Val</em>'.
   * @generated
   */
  KeywordVal createKeywordVal();

  /**
   * Returns a new object of class '<em>Terminal Val</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Terminal Val</em>'.
   * @generated
   */
  TerminalVal createTerminalVal();

  /**
   * Returns a new object of class '<em>Enum Val</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Enum Val</em>'.
   * @generated
   */
  EnumVal createEnumVal();

  /**
   * Returns a new object of class '<em>Keyword Bool</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Keyword Bool</em>'.
   * @generated
   */
  KeywordBool createKeywordBool();

  /**
   * Returns a new object of class '<em>Terminal Bool</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Terminal Bool</em>'.
   * @generated
   */
  TerminalBool createTerminalBool();

  /**
   * Returns a new object of class '<em>Enum Bool</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Enum Bool</em>'.
   * @generated
   */
  EnumBool createEnumBool();

  /**
   * Returns a new object of class '<em>Mixed Bool</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Mixed Bool</em>'.
   * @generated
   */
  MixedBool createMixedBool();

  /**
   * Returns a new object of class '<em>Mixed Value</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Mixed Value</em>'.
   * @generated
   */
  MixedValue createMixedValue();

  /**
   * Returns a new object of class '<em>Containment Ref</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Containment Ref</em>'.
   * @generated
   */
  ContainmentRef createContainmentRef();

  /**
   * Returns a new object of class '<em>Containment Ref N</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Containment Ref N</em>'.
   * @generated
   */
  ContainmentRefN createContainmentRefN();

  /**
   * Returns a new object of class '<em>Cross Ref</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Cross Ref</em>'.
   * @generated
   */
  CrossRef createCrossRef();

  /**
   * Returns the package supported by this factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the package supported by this factory.
   * @generated
   */
  AssignmentFinderTestPackage getAssignmentFinderTestPackage();

} //AssignmentFinderTestFactory
