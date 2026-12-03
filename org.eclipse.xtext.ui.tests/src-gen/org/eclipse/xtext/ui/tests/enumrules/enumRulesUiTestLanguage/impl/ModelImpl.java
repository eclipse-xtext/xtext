/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.xtext.enumrules.enumsUi.ExistingEnum;

import org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.EnumRulesUiTestLanguagePackage;
import org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.GeneratedEnum;
import org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.Model;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.impl.ModelImpl#getExisting <em>Existing</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.enumrules.enumRulesUiTestLanguage.impl.ModelImpl#getGenerated <em>Generated</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelImpl extends MinimalEObjectImpl.Container implements Model
{
  /**
   * The default value of the '{@link #getExisting() <em>Existing</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #getExisting()
   * @generated
   * @ordered
   */
  protected static final ExistingEnum EXISTING_EDEFAULT = ExistingEnum.SAME_NAME;

  /**
   * The cached value of the '{@link #getExisting() <em>Existing</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #getExisting()
   * @generated
   * @ordered
   */
  protected ExistingEnum existing = EXISTING_EDEFAULT;

  /**
   * The default value of the '{@link #getGenerated() <em>Generated</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #getGenerated()
   * @generated
   * @ordered
   */
  protected static final GeneratedEnum GENERATED_EDEFAULT = GeneratedEnum.SAME_NAME;

  /**
   * The cached value of the '{@link #getGenerated() <em>Generated</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #getGenerated()
   * @generated
   * @ordered
   */
  protected GeneratedEnum generated = GENERATED_EDEFAULT;

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  protected ModelImpl()
  {
    super();
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  protected EClass eStaticClass()
  {
    return EnumRulesUiTestLanguagePackage.Literals.MODEL;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public ExistingEnum getExisting()
  {
    return existing;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setExisting(ExistingEnum newExisting)
  {
    ExistingEnum oldExisting = existing;
    existing = newExisting == null ? EXISTING_EDEFAULT : newExisting;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, EnumRulesUiTestLanguagePackage.MODEL__EXISTING, oldExisting, existing));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public GeneratedEnum getGenerated()
  {
    return generated;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setGenerated(GeneratedEnum newGenerated)
  {
    GeneratedEnum oldGenerated = generated;
    generated = newGenerated == null ? GENERATED_EDEFAULT : newGenerated;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, EnumRulesUiTestLanguagePackage.MODEL__GENERATED, oldGenerated, generated));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public Object eGet(int featureID, boolean resolve, boolean coreType)
  {
    switch (featureID)
    {
      case EnumRulesUiTestLanguagePackage.MODEL__EXISTING:
        return getExisting();
      case EnumRulesUiTestLanguagePackage.MODEL__GENERATED:
        return getGenerated();
    }
    return super.eGet(featureID, resolve, coreType);
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void eSet(int featureID, Object newValue)
  {
    switch (featureID)
    {
      case EnumRulesUiTestLanguagePackage.MODEL__EXISTING:
        setExisting((ExistingEnum)newValue);
        return;
      case EnumRulesUiTestLanguagePackage.MODEL__GENERATED:
        setGenerated((GeneratedEnum)newValue);
        return;
    }
    super.eSet(featureID, newValue);
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void eUnset(int featureID)
  {
    switch (featureID)
    {
      case EnumRulesUiTestLanguagePackage.MODEL__EXISTING:
        setExisting(EXISTING_EDEFAULT);
        return;
      case EnumRulesUiTestLanguagePackage.MODEL__GENERATED:
        setGenerated(GENERATED_EDEFAULT);
        return;
    }
    super.eUnset(featureID);
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean eIsSet(int featureID)
  {
    switch (featureID)
    {
      case EnumRulesUiTestLanguagePackage.MODEL__EXISTING:
        return existing != EXISTING_EDEFAULT;
      case EnumRulesUiTestLanguagePackage.MODEL__GENERATED:
        return generated != GENERATED_EDEFAULT;
    }
    return super.eIsSet(featureID);
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public String toString()
  {
    if (eIsProxy()) return super.toString();

    StringBuilder result = new StringBuilder(super.toString());
    result.append(" (existing: ");
    result.append(existing);
    result.append(", generated: ");
    result.append(generated);
    result.append(')');
    return result.toString();
  }

} //ModelImpl
