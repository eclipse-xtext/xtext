/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.ui.tests.editor.contentassist.bug347012TestLanguage;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.ui.tests.editor.contentassist.bug347012TestLanguage.Bug347012TestLanguagePackage
 * @generated
 */
public interface Bug347012TestLanguageFactory extends EFactory
{
  /**
   * The singleton instance of the factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  Bug347012TestLanguageFactory eINSTANCE = org.eclipse.xtext.ui.tests.editor.contentassist.bug347012TestLanguage.impl.Bug347012TestLanguageFactoryImpl.init();

  /**
   * Returns a new object of class '<em>My Program</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Program</em>'.
   * @generated
   */
  MyProgram createMyProgram();

  /**
   * Returns a new object of class '<em>Identifier</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Identifier</em>'.
   * @generated
   */
  Identifier createIdentifier();

  /**
   * Returns a new object of class '<em>Literal</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Literal</em>'.
   * @generated
   */
  Literal createLiteral();

  /**
   * Returns a new object of class '<em>My Primary</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Primary</em>'.
   * @generated
   */
  MyPrimary createMyPrimary();

  /**
   * Returns a new object of class '<em>My Package</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Package</em>'.
   * @generated
   */
  MyPackage createMyPackage();

  /**
   * Returns a new object of class '<em>My Class</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Class</em>'.
   * @generated
   */
  MyClass createMyClass();

  /**
   * Returns a new object of class '<em>My Attribute</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Attribute</em>'.
   * @generated
   */
  MyAttribute createMyAttribute();

  /**
   * Returns a new object of class '<em>My Attributes</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Attributes</em>'.
   * @generated
   */
  MyAttributes createMyAttributes();

  /**
   * Returns a new object of class '<em>My Field</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Field</em>'.
   * @generated
   */
  MyField createMyField();

  /**
   * Returns a new object of class '<em>My Binding</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>My Binding</em>'.
   * @generated
   */
  MyBinding createMyBinding();

  /**
   * Returns the package supported by this factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the package supported by this factory.
   * @generated
   */
  Bug347012TestLanguagePackage getBug347012TestLanguagePackage();

} //Bug347012TestLanguageFactory
