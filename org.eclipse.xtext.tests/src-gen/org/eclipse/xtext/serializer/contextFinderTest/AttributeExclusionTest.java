/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.serializer.contextFinderTest;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Attribute Exclusion Test</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.xtext.serializer.contextFinderTest.AttributeExclusionTest#getAttr1 <em>Attr1</em>}</li>
 *   <li>{@link org.eclipse.xtext.serializer.contextFinderTest.AttributeExclusionTest#getAttr2 <em>Attr2</em>}</li>
 * </ul>
 *
 * @see org.eclipse.xtext.serializer.contextFinderTest.ContextFinderTestPackage#getAttributeExclusionTest()
 * @model
 * @generated
 */
public interface AttributeExclusionTest extends EObject
{
  /**
   * Returns the value of the '<em><b>Attr1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the value of the '<em>Attr1</em>' attribute.
   * @see #setAttr1(String)
   * @see org.eclipse.xtext.serializer.contextFinderTest.ContextFinderTestPackage#getAttributeExclusionTest_Attr1()
   * @model
   * @generated
   */
  String getAttr1();

  /**
   * Sets the value of the '{@link org.eclipse.xtext.serializer.contextFinderTest.AttributeExclusionTest#getAttr1 <em>Attr1</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @param value the new value of the '<em>Attr1</em>' attribute.
   * @see #getAttr1()
   * @generated
   */
  void setAttr1(String value);

  /**
   * Returns the value of the '<em><b>Attr2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the value of the '<em>Attr2</em>' attribute.
   * @see #setAttr2(String)
   * @see org.eclipse.xtext.serializer.contextFinderTest.ContextFinderTestPackage#getAttributeExclusionTest_Attr2()
   * @model
   * @generated
   */
  String getAttr2();

  /**
   * Sets the value of the '{@link org.eclipse.xtext.serializer.contextFinderTest.AttributeExclusionTest#getAttr2 <em>Attr2</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @param value the new value of the '<em>Attr2</em>' attribute.
   * @see #getAttr2()
   * @generated
   */
  void setAttr2(String value);

} // AttributeExclusionTest
