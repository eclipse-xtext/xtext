/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.serializer.sequencertest;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.eclipse.xtext.serializer.sequencertest.SequencertestPackage
 * @generated
 */
public interface SequencertestFactory extends EFactory
{
  /**
   * The singleton instance of the factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  SequencertestFactory eINSTANCE = org.eclipse.xtext.serializer.sequencertest.impl.SequencertestFactoryImpl.init();

  /**
   * Returns a new object of class '<em>Model</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Model</em>'.
   * @generated
   */
  Model createModel();

  /**
   * Returns a new object of class '<em>Simple Group</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Simple Group</em>'.
   * @generated
   */
  SimpleGroup createSimpleGroup();

  /**
   * Returns a new object of class '<em>Simple Alternative</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Simple Alternative</em>'.
   * @generated
   */
  SimpleAlternative createSimpleAlternative();

  /**
   * Returns a new object of class '<em>Simple Multiplicities</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Simple Multiplicities</em>'.
   * @generated
   */
  SimpleMultiplicities createSimpleMultiplicities();

  /**
   * Returns a new object of class '<em>Group Multiplicities</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Group Multiplicities</em>'.
   * @generated
   */
  GroupMultiplicities createGroupMultiplicities();

  /**
   * Returns a new object of class '<em>Alternative Multiplicities</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Alternative Multiplicities</em>'.
   * @generated
   */
  AlternativeMultiplicities createAlternativeMultiplicities();

  /**
   * Returns a new object of class '<em>List1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>List1</em>'.
   * @generated
   */
  List1 createList1();

  /**
   * Returns a new object of class '<em>List2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>List2</em>'.
   * @generated
   */
  List2 createList2();

  /**
   * Returns a new object of class '<em>Alt List1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Alt List1</em>'.
   * @generated
   */
  AltList1 createAltList1();

  /**
   * Returns a new object of class '<em>Alt List2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Alt List2</em>'.
   * @generated
   */
  AltList2 createAltList2();

  /**
   * Returns a new object of class '<em>Single Keywords</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Keywords</em>'.
   * @generated
   */
  SingleKeywords createSingleKeywords();

  /**
   * Returns a new object of class '<em>Single Keywords Or ID</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Keywords Or ID</em>'.
   * @generated
   */
  SingleKeywordsOrID createSingleKeywordsOrID();

  /**
   * Returns a new object of class '<em>Single Terminals</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Terminals</em>'.
   * @generated
   */
  SingleTerminals createSingleTerminals();

  /**
   * Returns a new object of class '<em>Single Enum</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Enum</em>'.
   * @generated
   */
  SingleEnum createSingleEnum();

  /**
   * Returns a new object of class '<em>Single Cross Reference</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Cross Reference</em>'.
   * @generated
   */
  SingleCrossReference createSingleCrossReference();

  /**
   * Returns a new object of class '<em>Single Containment Reference</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Containment Reference</em>'.
   * @generated
   */
  SingleContainmentReference createSingleContainmentReference();

  /**
   * Returns a new object of class '<em>Single Containment Reference Child1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Containment Reference Child1</em>'.
   * @generated
   */
  SingleContainmentReferenceChild1 createSingleContainmentReferenceChild1();

  /**
   * Returns a new object of class '<em>Single Containment Reference Child2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Containment Reference Child2</em>'.
   * @generated
   */
  SingleContainmentReferenceChild2 createSingleContainmentReferenceChild2();

  /**
   * Returns a new object of class '<em>Single Containment Reference Child3</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Single Containment Reference Child3</em>'.
   * @generated
   */
  SingleContainmentReferenceChild3 createSingleContainmentReferenceChild3();

  /**
   * Returns a new object of class '<em>Multi Keywords</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Multi Keywords</em>'.
   * @generated
   */
  MultiKeywords createMultiKeywords();

  /**
   * Returns a new object of class '<em>Multi Keywords Or ID</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Multi Keywords Or ID</em>'.
   * @generated
   */
  MultiKeywordsOrID createMultiKeywordsOrID();

  /**
   * Returns a new object of class '<em>Multi Terminals</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Multi Terminals</em>'.
   * @generated
   */
  MultiTerminals createMultiTerminals();

  /**
   * Returns a new object of class '<em>Dependent Alternative1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Dependent Alternative1</em>'.
   * @generated
   */
  DependentAlternative1 createDependentAlternative1();

  /**
   * Returns a new object of class '<em>Dependent Alternative2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Dependent Alternative2</em>'.
   * @generated
   */
  DependentAlternative2 createDependentAlternative2();

  /**
   * Returns a new object of class '<em>Optional</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Optional</em>'.
   * @generated
   */
  Optional createOptional();

  /**
   * Returns a new object of class '<em>Float</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Float</em>'.
   * @generated
   */
  Float createFloat();

  /**
   * Returns a new object of class '<em>Unordered Alternative</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Alternative</em>'.
   * @generated
   */
  UnorderedAlternative createUnorderedAlternative();

  /**
   * Returns a new object of class '<em>Unordered Alternative Val</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Alternative Val</em>'.
   * @generated
   */
  UnorderedAlternativeVal createUnorderedAlternativeVal();

  /**
   * Returns a new object of class '<em>Unordered Alternative Val Delegate</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Alternative Val Delegate</em>'.
   * @generated
   */
  UnorderedAlternativeValDelegate createUnorderedAlternativeValDelegate();

  /**
   * Returns a new object of class '<em>Unordered Alternative Val2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Alternative Val2</em>'.
   * @generated
   */
  UnorderedAlternativeVal2 createUnorderedAlternativeVal2();

  /**
   * Returns a new object of class '<em>Unordered Group</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group</em>'.
   * @generated
   */
  UnorderedGroup createUnorderedGroup();

  /**
   * Returns a new object of class '<em>Unordered Group Val</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group Val</em>'.
   * @generated
   */
  UnorderedGroupVal createUnorderedGroupVal();

  /**
   * Returns a new object of class '<em>Unordered Group Val Delegate</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group Val Delegate</em>'.
   * @generated
   */
  UnorderedGroupValDelegate createUnorderedGroupValDelegate();

  /**
   * Returns a new object of class '<em>Unordered Group Val2</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group Val2</em>'.
   * @generated
   */
  UnorderedGroupVal2 createUnorderedGroupVal2();

  /**
   * Returns a new object of class '<em>Unordered Group Optional</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group Optional</em>'.
   * @generated
   */
  UnorderedGroupOptional createUnorderedGroupOptional();

  /**
   * Returns a new object of class '<em>Unordered Group Boolean</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Unordered Group Boolean</em>'.
   * @generated
   */
  UnorderedGroupBoolean createUnorderedGroupBoolean();

  /**
   * Returns a new object of class '<em>Complex1</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Complex1</em>'.
   * @generated
   */
  Complex1 createComplex1();

  /**
   * Returns a new object of class '<em>Optional Double</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Optional Double</em>'.
   * @generated
   */
  OptionalDouble createOptionalDouble();

  /**
   * Returns a new object of class '<em>Null Value</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Null Value</em>'.
   * @generated
   */
  NullValue createNullValue();

  /**
   * Returns a new object of class '<em>Null Cross Ref</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Null Cross Ref</em>'.
   * @generated
   */
  NullCrossRef createNullCrossRef();

  /**
   * Returns a new object of class '<em>Fragment Caller Type</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Fragment Caller Type</em>'.
   * @generated
   */
  FragmentCallerType createFragmentCallerType();

  /**
   * Returns a new object of class '<em>Parameter Caller</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Parameter Caller</em>'.
   * @generated
   */
  ParameterCaller createParameterCaller();

  /**
   * Returns a new object of class '<em>Parameterized</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Parameterized</em>'.
   * @generated
   */
  Parameterized createParameterized();

  /**
   * Returns a new object of class '<em>Parameter Delegation</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Parameter Delegation</em>'.
   * @generated
   */
  ParameterDelegation createParameterDelegation();

  /**
   * Returns a new object of class '<em>Delegation</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Delegation</em>'.
   * @generated
   */
  Delegation createDelegation();

  /**
   * Returns a new object of class '<em>Delegation A</em>'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return a new object of class '<em>Delegation A</em>'.
   * @generated
   */
  DelegationA createDelegationA();

  /**
   * Returns the package supported by this factory.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the package supported by this factory.
   * @generated
   */
  SequencertestPackage getSequencertestPackage();

} //SequencertestFactory
