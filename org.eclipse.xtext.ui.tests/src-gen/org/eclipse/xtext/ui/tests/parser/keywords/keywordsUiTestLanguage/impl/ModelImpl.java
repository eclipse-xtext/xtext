/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.KeywordsUiTestLanguagePackage;
import org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.Model;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isFirst <em>First</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isSecond <em>Second</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isThird <em>Third</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isForth <em>Forth</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isFifth <em>Fifth</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isSixth <em>Sixth</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isSeventh <em>Seventh</em>}</li>
 *   <li>{@link org.eclipse.xtext.ui.tests.parser.keywords.keywordsUiTestLanguage.impl.ModelImpl#isEighth <em>Eighth</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelImpl extends MinimalEObjectImpl.Container implements Model
{
  /**
   * The default value of the '{@link #isFirst() <em>First</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isFirst()
   * @generated
   * @ordered
   */
  protected static final boolean FIRST_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isFirst() <em>First</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isFirst()
   * @generated
   * @ordered
   */
  protected boolean first = FIRST_EDEFAULT;

  /**
   * The default value of the '{@link #isSecond() <em>Second</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSecond()
   * @generated
   * @ordered
   */
  protected static final boolean SECOND_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isSecond() <em>Second</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSecond()
   * @generated
   * @ordered
   */
  protected boolean second = SECOND_EDEFAULT;

  /**
   * The default value of the '{@link #isThird() <em>Third</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isThird()
   * @generated
   * @ordered
   */
  protected static final boolean THIRD_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isThird() <em>Third</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isThird()
   * @generated
   * @ordered
   */
  protected boolean third = THIRD_EDEFAULT;

  /**
   * The default value of the '{@link #isForth() <em>Forth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isForth()
   * @generated
   * @ordered
   */
  protected static final boolean FORTH_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isForth() <em>Forth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isForth()
   * @generated
   * @ordered
   */
  protected boolean forth = FORTH_EDEFAULT;

  /**
   * The default value of the '{@link #isFifth() <em>Fifth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isFifth()
   * @generated
   * @ordered
   */
  protected static final boolean FIFTH_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isFifth() <em>Fifth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isFifth()
   * @generated
   * @ordered
   */
  protected boolean fifth = FIFTH_EDEFAULT;

  /**
   * The default value of the '{@link #isSixth() <em>Sixth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSixth()
   * @generated
   * @ordered
   */
  protected static final boolean SIXTH_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isSixth() <em>Sixth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSixth()
   * @generated
   * @ordered
   */
  protected boolean sixth = SIXTH_EDEFAULT;

  /**
   * The default value of the '{@link #isSeventh() <em>Seventh</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSeventh()
   * @generated
   * @ordered
   */
  protected static final boolean SEVENTH_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isSeventh() <em>Seventh</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isSeventh()
   * @generated
   * @ordered
   */
  protected boolean seventh = SEVENTH_EDEFAULT;

  /**
   * The default value of the '{@link #isEighth() <em>Eighth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isEighth()
   * @generated
   * @ordered
   */
  protected static final boolean EIGHTH_EDEFAULT = false;

  /**
   * The cached value of the '{@link #isEighth() <em>Eighth</em>}' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see #isEighth()
   * @generated
   * @ordered
   */
  protected boolean eighth = EIGHTH_EDEFAULT;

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
    return KeywordsUiTestLanguagePackage.Literals.MODEL;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isFirst()
  {
    return first;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setFirst(boolean newFirst)
  {
    boolean oldFirst = first;
    first = newFirst;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__FIRST, oldFirst, first));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isSecond()
  {
    return second;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setSecond(boolean newSecond)
  {
    boolean oldSecond = second;
    second = newSecond;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__SECOND, oldSecond, second));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isThird()
  {
    return third;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setThird(boolean newThird)
  {
    boolean oldThird = third;
    third = newThird;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__THIRD, oldThird, third));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isForth()
  {
    return forth;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setForth(boolean newForth)
  {
    boolean oldForth = forth;
    forth = newForth;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__FORTH, oldForth, forth));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isFifth()
  {
    return fifth;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setFifth(boolean newFifth)
  {
    boolean oldFifth = fifth;
    fifth = newFifth;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__FIFTH, oldFifth, fifth));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isSixth()
  {
    return sixth;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setSixth(boolean newSixth)
  {
    boolean oldSixth = sixth;
    sixth = newSixth;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__SIXTH, oldSixth, sixth));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isSeventh()
  {
    return seventh;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setSeventh(boolean newSeventh)
  {
    boolean oldSeventh = seventh;
    seventh = newSeventh;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__SEVENTH, oldSeventh, seventh));
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public boolean isEighth()
  {
    return eighth;
  }

  /**
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  @Override
  public void setEighth(boolean newEighth)
  {
    boolean oldEighth = eighth;
    eighth = newEighth;
    if (eNotificationRequired())
      eNotify(new ENotificationImpl(this, Notification.SET, KeywordsUiTestLanguagePackage.MODEL__EIGHTH, oldEighth, eighth));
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
      case KeywordsUiTestLanguagePackage.MODEL__FIRST:
        return isFirst();
      case KeywordsUiTestLanguagePackage.MODEL__SECOND:
        return isSecond();
      case KeywordsUiTestLanguagePackage.MODEL__THIRD:
        return isThird();
      case KeywordsUiTestLanguagePackage.MODEL__FORTH:
        return isForth();
      case KeywordsUiTestLanguagePackage.MODEL__FIFTH:
        return isFifth();
      case KeywordsUiTestLanguagePackage.MODEL__SIXTH:
        return isSixth();
      case KeywordsUiTestLanguagePackage.MODEL__SEVENTH:
        return isSeventh();
      case KeywordsUiTestLanguagePackage.MODEL__EIGHTH:
        return isEighth();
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
      case KeywordsUiTestLanguagePackage.MODEL__FIRST:
        setFirst((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SECOND:
        setSecond((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__THIRD:
        setThird((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__FORTH:
        setForth((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__FIFTH:
        setFifth((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SIXTH:
        setSixth((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SEVENTH:
        setSeventh((Boolean)newValue);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__EIGHTH:
        setEighth((Boolean)newValue);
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
      case KeywordsUiTestLanguagePackage.MODEL__FIRST:
        setFirst(FIRST_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SECOND:
        setSecond(SECOND_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__THIRD:
        setThird(THIRD_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__FORTH:
        setForth(FORTH_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__FIFTH:
        setFifth(FIFTH_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SIXTH:
        setSixth(SIXTH_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__SEVENTH:
        setSeventh(SEVENTH_EDEFAULT);
        return;
      case KeywordsUiTestLanguagePackage.MODEL__EIGHTH:
        setEighth(EIGHTH_EDEFAULT);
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
      case KeywordsUiTestLanguagePackage.MODEL__FIRST:
        return first != FIRST_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__SECOND:
        return second != SECOND_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__THIRD:
        return third != THIRD_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__FORTH:
        return forth != FORTH_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__FIFTH:
        return fifth != FIFTH_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__SIXTH:
        return sixth != SIXTH_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__SEVENTH:
        return seventh != SEVENTH_EDEFAULT;
      case KeywordsUiTestLanguagePackage.MODEL__EIGHTH:
        return eighth != EIGHTH_EDEFAULT;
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
    result.append(" (first: ");
    result.append(first);
    result.append(", second: ");
    result.append(second);
    result.append(", third: ");
    result.append(third);
    result.append(", forth: ");
    result.append(forth);
    result.append(", fifth: ");
    result.append(fifth);
    result.append(", sixth: ");
    result.append(sixth);
    result.append(", seventh: ");
    result.append(seventh);
    result.append(", eighth: ");
    result.append(eighth);
    result.append(')');
    return result.toString();
  }

} //ModelImpl
