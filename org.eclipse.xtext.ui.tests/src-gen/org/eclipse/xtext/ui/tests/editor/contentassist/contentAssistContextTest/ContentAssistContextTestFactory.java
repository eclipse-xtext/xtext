/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.ui.tests.editor.contentassist.contentAssistContextTest;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.ui.tests.editor.contentassist.contentAssistContextTest.ContentAssistContextTestPackage
 * @generated
 */
public interface ContentAssistContextTestFactory extends EFactory
{
  /**
   * The singleton instance of the factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  ContentAssistContextTestFactory eINSTANCE = org.eclipse.xtext.ui.tests.editor.contentassist.contentAssistContextTest.impl.ContentAssistContextTestFactoryImpl.init();

  /**
   * Returns a new object of class '<em>First Level</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>First Level</em>'.
   * @generated
   */
  FirstLevel createFirstLevel();

  /**
   * Returns a new object of class '<em>Second Level A</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Second Level A</em>'.
   * @generated
   */
  SecondLevelA createSecondLevelA();

  /**
   * Returns a new object of class '<em>Second Level B</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Second Level B</em>'.
   * @generated
   */
  SecondLevelB createSecondLevelB();

  /**
   * Returns a new object of class '<em>Third Level A1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Third Level A1</em>'.
   * @generated
   */
  ThirdLevelA1 createThirdLevelA1();

  /**
   * Returns a new object of class '<em>Third Level A2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Third Level A2</em>'.
   * @generated
   */
  ThirdLevelA2 createThirdLevelA2();

  /**
   * Returns a new object of class '<em>Third Level B1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Third Level B1</em>'.
   * @generated
   */
  ThirdLevelB1 createThirdLevelB1();

  /**
   * Returns a new object of class '<em>Third Level B2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Third Level B2</em>'.
   * @generated
   */
  ThirdLevelB2 createThirdLevelB2();

  /**
   * Returns the package supported by this factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the package supported by this factory.
   * @generated
   */
  ContentAssistContextTestPackage getContentAssistContextTestPackage();

} //ContentAssistContextTestFactory
