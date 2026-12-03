/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;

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
 * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.TerminalRulesTestLanguageFactory
 * @model kind="package"
 * @generated
 */
public interface TerminalRulesTestLanguagePackage extends EPackage
{
  /**
   * The package name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNAME = "terminalRulesTestLanguage";

  /**
   * The package namespace URI.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_URI = "http://www.eclipse.org/2008/tmf/xtext/TerminalRulesTest";

  /**
   * The package namespace name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_PREFIX = "terminalRulesTestLanguage";

  /**
   * The singleton instance of the package.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  TerminalRulesTestLanguagePackage eINSTANCE = org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.TerminalRulesTestLanguagePackageImpl.init();

  /**
   * The meta object id for the '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.ModelImpl <em>Model</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.ModelImpl
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.TerminalRulesTestLanguagePackageImpl#getModel()
   * @generated
   */
  int MODEL = 0;

  /**
   * The feature id for the '<em><b>Id Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__ID_VALUE = 0;

  /**
   * The feature id for the '<em><b>Int Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__INT_VALUE = 1;

  /**
   * The feature id for the '<em><b>String Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__STRING_VALUE = 2;

  /**
   * The feature id for the '<em><b>Rich String Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__RICH_STRING_VALUE = 3;

  /**
   * The feature id for the '<em><b>Ml Comment Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__ML_COMMENT_VALUE = 4;

  /**
   * The feature id for the '<em><b>Sl Comment Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__SL_COMMENT_VALUE = 5;

  /**
   * The feature id for the '<em><b>Ws Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__WS_VALUE = 6;

  /**
   * The feature id for the '<em><b>Any Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__ANY_VALUE = 7;

  /**
   * The number of structural features of the '<em>Model</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL_FEATURE_COUNT = 8;


  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model <em>Model</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Model</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model
   * @generated
   */
  EClass getModel();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getIdValue <em>Id Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Id Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getIdValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_IdValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getIntValue <em>Int Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Int Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getIntValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_IntValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getStringValue <em>String Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>String Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getStringValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_StringValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getRichStringValue <em>Rich String Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Rich String Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getRichStringValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_RichStringValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getMlCommentValue <em>Ml Comment Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Ml Comment Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getMlCommentValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_MlCommentValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getSlCommentValue <em>Sl Comment Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Sl Comment Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getSlCommentValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_SlCommentValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getWsValue <em>Ws Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Ws Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getWsValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_WsValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getAnyValue <em>Any Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Any Value</em>'.
   * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.Model#getAnyValue()
   * @see #getModel()
   * @generated
   */
  EAttribute getModel_AnyValue();

  /**
   * Returns the factory that creates the instances of the model.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the factory that creates the instances of the model.
   * @generated
   */
  TerminalRulesTestLanguageFactory getTerminalRulesTestLanguageFactory();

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
     * The meta object literal for the '{@link org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.ModelImpl <em>Model</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.ModelImpl
     * @see org.eclipse.xtext.parser.terminalrules.terminalRulesTestLanguage.impl.TerminalRulesTestLanguagePackageImpl#getModel()
     * @generated
     */
    EClass MODEL = eINSTANCE.getModel();

    /**
     * The meta object literal for the '<em><b>Id Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__ID_VALUE = eINSTANCE.getModel_IdValue();

    /**
     * The meta object literal for the '<em><b>Int Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__INT_VALUE = eINSTANCE.getModel_IntValue();

    /**
     * The meta object literal for the '<em><b>String Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__STRING_VALUE = eINSTANCE.getModel_StringValue();

    /**
     * The meta object literal for the '<em><b>Rich String Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__RICH_STRING_VALUE = eINSTANCE.getModel_RichStringValue();

    /**
     * The meta object literal for the '<em><b>Ml Comment Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__ML_COMMENT_VALUE = eINSTANCE.getModel_MlCommentValue();

    /**
     * The meta object literal for the '<em><b>Sl Comment Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__SL_COMMENT_VALUE = eINSTANCE.getModel_SlCommentValue();

    /**
     * The meta object literal for the '<em><b>Ws Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__WS_VALUE = eINSTANCE.getModel_WsValue();

    /**
     * The meta object literal for the '<em><b>Any Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MODEL__ANY_VALUE = eINSTANCE.getModel_AnyValue();

  }

} //TerminalRulesTestLanguagePackage
