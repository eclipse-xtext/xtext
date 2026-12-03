/**
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 * 
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.xtext.serializer.sequencertest;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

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
 * @see org.eclipse.xtext.serializer.sequencertest.SequencertestFactory
 * @model kind="package"
 * @generated
 */
public interface SequencertestPackage extends EPackage
{
  /**
   * The package name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNAME = "sequencertest";

  /**
   * The package namespace URI.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_URI = "http://www.eclipse.org/2009/tmf/xtext/sequencertestlanguage";

  /**
   * The package namespace name.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  String eNS_PREFIX = "sequencertest";

  /**
   * The singleton instance of the package.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   */
  SequencertestPackage eINSTANCE = org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl.init();

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ModelImpl <em>Model</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.ModelImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getModel()
   * @generated
   */
  int MODEL = 0;

  /**
   * The feature id for the '<em><b>X1</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X1 = 0;

  /**
   * The feature id for the '<em><b>X2</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X2 = 1;

  /**
   * The feature id for the '<em><b>X3</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X3 = 2;

  /**
   * The feature id for the '<em><b>X4</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X4 = 3;

  /**
   * The feature id for the '<em><b>X5</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X5 = 4;

  /**
   * The feature id for the '<em><b>X6</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X6 = 5;

  /**
   * The feature id for the '<em><b>X7</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X7 = 6;

  /**
   * The feature id for the '<em><b>X8</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X8 = 7;

  /**
   * The feature id for the '<em><b>X9</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X9 = 8;

  /**
   * The feature id for the '<em><b>X10</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X10 = 9;

  /**
   * The feature id for the '<em><b>X11</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X11 = 10;

  /**
   * The feature id for the '<em><b>X12</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X12 = 11;

  /**
   * The feature id for the '<em><b>X13</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X13 = 12;

  /**
   * The feature id for the '<em><b>X14</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X14 = 13;

  /**
   * The feature id for the '<em><b>X15</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X15 = 14;

  /**
   * The feature id for the '<em><b>X19</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X19 = 15;

  /**
   * The feature id for the '<em><b>X20</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X20 = 16;

  /**
   * The feature id for the '<em><b>X21</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X21 = 17;

  /**
   * The feature id for the '<em><b>X22</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X22 = 18;

  /**
   * The feature id for the '<em><b>X23</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X23 = 19;

  /**
   * The feature id for the '<em><b>X24</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X24 = 20;

  /**
   * The feature id for the '<em><b>X25</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X25 = 21;

  /**
   * The feature id for the '<em><b>X26</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X26 = 22;

  /**
   * The feature id for the '<em><b>X27</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X27 = 23;

  /**
   * The feature id for the '<em><b>X28</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X28 = 24;

  /**
   * The feature id for the '<em><b>X29</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X29 = 25;

  /**
   * The feature id for the '<em><b>X30</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X30 = 26;

  /**
   * The feature id for the '<em><b>X31</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X31 = 27;

  /**
   * The feature id for the '<em><b>X32</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X32 = 28;

  /**
   * The feature id for the '<em><b>X33</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X33 = 29;

  /**
   * The feature id for the '<em><b>X34</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X34 = 30;

  /**
   * The feature id for the '<em><b>X35</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL__X35 = 31;

  /**
   * The number of structural features of the '<em>Model</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MODEL_FEATURE_COUNT = 32;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleGroupImpl <em>Simple Group</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleGroupImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleGroup()
   * @generated
   */
  int SIMPLE_GROUP = 1;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_GROUP__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_GROUP__VAL2 = 1;

  /**
   * The number of structural features of the '<em>Simple Group</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_GROUP_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleAlternativeImpl <em>Simple Alternative</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleAlternativeImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleAlternative()
   * @generated
   */
  int SIMPLE_ALTERNATIVE = 2;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_ALTERNATIVE__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_ALTERNATIVE__VAL2 = 1;

  /**
   * The number of structural features of the '<em>Simple Alternative</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_ALTERNATIVE_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleMultiplicitiesImpl <em>Simple Multiplicities</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleMultiplicitiesImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleMultiplicities()
   * @generated
   */
  int SIMPLE_MULTIPLICITIES = 3;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_MULTIPLICITIES__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_MULTIPLICITIES__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_MULTIPLICITIES__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_MULTIPLICITIES__VAL4 = 3;

  /**
   * The number of structural features of the '<em>Simple Multiplicities</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SIMPLE_MULTIPLICITIES_FEATURE_COUNT = 4;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.GroupMultiplicitiesImpl <em>Group Multiplicities</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.GroupMultiplicitiesImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getGroupMultiplicities()
   * @generated
   */
  int GROUP_MULTIPLICITIES = 4;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL4 = 3;

  /**
   * The feature id for the '<em><b>Val5</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL5 = 4;

  /**
   * The feature id for the '<em><b>Val6</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL6 = 5;

  /**
   * The feature id for the '<em><b>Val7</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES__VAL7 = 6;

  /**
   * The number of structural features of the '<em>Group Multiplicities</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int GROUP_MULTIPLICITIES_FEATURE_COUNT = 7;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AlternativeMultiplicitiesImpl <em>Alternative Multiplicities</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.AlternativeMultiplicitiesImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAlternativeMultiplicities()
   * @generated
   */
  int ALTERNATIVE_MULTIPLICITIES = 5;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL2 = 0;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL3 = 1;

  /**
   * The feature id for the '<em><b>Val4</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL4 = 2;

  /**
   * The feature id for the '<em><b>Val5</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL5 = 3;

  /**
   * The feature id for the '<em><b>Val6</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL6 = 4;

  /**
   * The feature id for the '<em><b>Val7</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES__VAL7 = 5;

  /**
   * The number of structural features of the '<em>Alternative Multiplicities</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALTERNATIVE_MULTIPLICITIES_FEATURE_COUNT = 6;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.List1Impl <em>List1</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.List1Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getList1()
   * @generated
   */
  int LIST1 = 6;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int LIST1__VAL1 = 0;

  /**
   * The number of structural features of the '<em>List1</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int LIST1_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.List2Impl <em>List2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.List2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getList2()
   * @generated
   */
  int LIST2 = 7;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int LIST2__VAL1 = 0;

  /**
   * The number of structural features of the '<em>List2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int LIST2_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AltList1Impl <em>Alt List1</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.AltList1Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAltList1()
   * @generated
   */
  int ALT_LIST1 = 8;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST1__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST1__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST1__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST1__VAL4 = 3;

  /**
   * The number of structural features of the '<em>Alt List1</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST1_FEATURE_COUNT = 4;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AltList2Impl <em>Alt List2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.AltList2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAltList2()
   * @generated
   */
  int ALT_LIST2 = 9;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST2__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST2__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST2__VAL3 = 2;

  /**
   * The number of structural features of the '<em>Alt List2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int ALT_LIST2_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsImpl <em>Single Keywords</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleKeywords()
   * @generated
   */
  int SINGLE_KEYWORDS = 10;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_KEYWORDS__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Keywords</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_KEYWORDS_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsOrIDImpl <em>Single Keywords Or ID</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsOrIDImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleKeywordsOrID()
   * @generated
   */
  int SINGLE_KEYWORDS_OR_ID = 11;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_KEYWORDS_OR_ID__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Keywords Or ID</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_KEYWORDS_OR_ID_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleTerminalsImpl <em>Single Terminals</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleTerminalsImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleTerminals()
   * @generated
   */
  int SINGLE_TERMINALS = 12;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_TERMINALS__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Terminals</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_TERMINALS_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleEnumImpl <em>Single Enum</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleEnumImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleEnum()
   * @generated
   */
  int SINGLE_ENUM = 13;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_ENUM__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Enum</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_ENUM_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleCrossReferenceImpl <em>Single Cross Reference</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleCrossReferenceImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleCrossReference()
   * @generated
   */
  int SINGLE_CROSS_REFERENCE = 14;

  /**
   * The feature id for the '<em><b>Name</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CROSS_REFERENCE__NAME = 0;

  /**
   * The feature id for the '<em><b>Ref</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CROSS_REFERENCE__REF = 1;

  /**
   * The number of structural features of the '<em>Single Cross Reference</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CROSS_REFERENCE_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceImpl <em>Single Containment Reference</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReference()
   * @generated
   */
  int SINGLE_CONTAINMENT_REFERENCE = 15;

  /**
   * The feature id for the '<em><b>Child</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE__CHILD = 0;

  /**
   * The number of structural features of the '<em>Single Containment Reference</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild1Impl <em>Single Containment Reference Child1</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild1Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild1()
   * @generated
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD1 = 16;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD1__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Containment Reference Child1</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD1_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild2Impl <em>Single Containment Reference Child2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild2()
   * @generated
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD2 = 17;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD2__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Containment Reference Child2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD2_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild3Impl <em>Single Containment Reference Child3</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild3Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild3()
   * @generated
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD3 = 18;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD3__VAL = 0;

  /**
   * The number of structural features of the '<em>Single Containment Reference Child3</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int SINGLE_CONTAINMENT_REFERENCE_CHILD3_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsImpl <em>Multi Keywords</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiKeywords()
   * @generated
   */
  int MULTI_KEYWORDS = 19;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_KEYWORDS__VAL = 0;

  /**
   * The number of structural features of the '<em>Multi Keywords</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_KEYWORDS_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsOrIDImpl <em>Multi Keywords Or ID</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsOrIDImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiKeywordsOrID()
   * @generated
   */
  int MULTI_KEYWORDS_OR_ID = 20;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_KEYWORDS_OR_ID__VAL = 0;

  /**
   * The number of structural features of the '<em>Multi Keywords Or ID</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_KEYWORDS_OR_ID_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiTerminalsImpl <em>Multi Terminals</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiTerminalsImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiTerminals()
   * @generated
   */
  int MULTI_TERMINALS = 21;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_TERMINALS__VAL = 0;

  /**
   * The number of structural features of the '<em>Multi Terminals</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int MULTI_TERMINALS_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative1Impl <em>Dependent Alternative1</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative1Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDependentAlternative1()
   * @generated
   */
  int DEPENDENT_ALTERNATIVE1 = 22;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE1__VAL = 0;

  /**
   * The feature id for the '<em><b>Flag</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE1__FLAG = 1;

  /**
   * The number of structural features of the '<em>Dependent Alternative1</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE1_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative2Impl <em>Dependent Alternative2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDependentAlternative2()
   * @generated
   */
  int DEPENDENT_ALTERNATIVE2 = 23;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE2__VAL = 0;

  /**
   * The feature id for the '<em><b>Flag</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE2__FLAG = 1;

  /**
   * The number of structural features of the '<em>Dependent Alternative2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DEPENDENT_ALTERNATIVE2_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.OptionalImpl <em>Optional</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.OptionalImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getOptional()
   * @generated
   */
  int OPTIONAL = 24;

  /**
   * The feature id for the '<em><b>Int0</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL__INT0 = 0;

  /**
   * The feature id for the '<em><b>Int1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL__INT1 = 1;

  /**
   * The feature id for the '<em><b>Int2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL__INT2 = 2;

  /**
   * The number of structural features of the '<em>Optional</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.FloatImpl <em>Float</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.FloatImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getFloat()
   * @generated
   */
  int FLOAT = 25;

  /**
   * The number of structural features of the '<em>Float</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int FLOAT_FEATURE_COUNT = 0;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeImpl <em>Unordered Alternative</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternative()
   * @generated
   */
  int UNORDERED_ALTERNATIVE = 26;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' containment reference list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE__VAL4 = 3;

  /**
   * The number of structural features of the '<em>Unordered Alternative</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_FEATURE_COUNT = 4;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValImpl <em>Unordered Alternative Val</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeVal()
   * @generated
   */
  int UNORDERED_ALTERNATIVE_VAL = 27;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_VAL__VAL = 0;

  /**
   * The number of structural features of the '<em>Unordered Alternative Val</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_VAL_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValDelegateImpl <em>Unordered Alternative Val Delegate</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValDelegateImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeValDelegate()
   * @generated
   */
  int UNORDERED_ALTERNATIVE_VAL_DELEGATE = 28;

  /**
   * The number of structural features of the '<em>Unordered Alternative Val Delegate</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_VAL_DELEGATE_FEATURE_COUNT = 0;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeVal2Impl <em>Unordered Alternative Val2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeVal2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeVal2()
   * @generated
   */
  int UNORDERED_ALTERNATIVE_VAL2 = 29;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_VAL2__VAL = UNORDERED_ALTERNATIVE_VAL_DELEGATE_FEATURE_COUNT + 0;

  /**
   * The number of structural features of the '<em>Unordered Alternative Val2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_ALTERNATIVE_VAL2_FEATURE_COUNT = UNORDERED_ALTERNATIVE_VAL_DELEGATE_FEATURE_COUNT + 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupImpl <em>Unordered Group</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroup()
   * @generated
   */
  int UNORDERED_GROUP = 30;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP__VAL4 = 3;

  /**
   * The number of structural features of the '<em>Unordered Group</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_FEATURE_COUNT = 4;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValImpl <em>Unordered Group Val</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupVal()
   * @generated
   */
  int UNORDERED_GROUP_VAL = 31;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_VAL__VAL = 0;

  /**
   * The number of structural features of the '<em>Unordered Group Val</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_VAL_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValDelegateImpl <em>Unordered Group Val Delegate</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValDelegateImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupValDelegate()
   * @generated
   */
  int UNORDERED_GROUP_VAL_DELEGATE = 32;

  /**
   * The number of structural features of the '<em>Unordered Group Val Delegate</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_VAL_DELEGATE_FEATURE_COUNT = 0;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupVal2Impl <em>Unordered Group Val2</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupVal2Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupVal2()
   * @generated
   */
  int UNORDERED_GROUP_VAL2 = 33;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_VAL2__VAL = UNORDERED_GROUP_VAL_DELEGATE_FEATURE_COUNT + 0;

  /**
   * The number of structural features of the '<em>Unordered Group Val2</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_VAL2_FEATURE_COUNT = UNORDERED_GROUP_VAL_DELEGATE_FEATURE_COUNT + 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupOptionalImpl <em>Unordered Group Optional</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupOptionalImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupOptional()
   * @generated
   */
  int UNORDERED_GROUP_OPTIONAL = 34;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_OPTIONAL__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Va2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_OPTIONAL__VA2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_OPTIONAL__VAL3 = 2;

  /**
   * The number of structural features of the '<em>Unordered Group Optional</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_OPTIONAL_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupBooleanImpl <em>Unordered Group Boolean</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupBooleanImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupBoolean()
   * @generated
   */
  int UNORDERED_GROUP_BOOLEAN = 35;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_BOOLEAN__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_BOOLEAN__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_BOOLEAN__VAL3 = 2;

  /**
   * The number of structural features of the '<em>Unordered Group Boolean</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int UNORDERED_GROUP_BOOLEAN_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.Complex1Impl <em>Complex1</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.Complex1Impl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getComplex1()
   * @generated
   */
  int COMPLEX1 = 36;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL2 = 1;

  /**
   * The feature id for the '<em><b>Val3</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL3 = 2;

  /**
   * The feature id for the '<em><b>Val4</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL4 = 3;

  /**
   * The feature id for the '<em><b>Val5</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL5 = 4;

  /**
   * The feature id for the '<em><b>Val6</b></em>' attribute list.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1__VAL6 = 5;

  /**
   * The number of structural features of the '<em>Complex1</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int COMPLEX1_FEATURE_COUNT = 6;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.OptionalDoubleImpl <em>Optional Double</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.OptionalDoubleImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getOptionalDouble()
   * @generated
   */
  int OPTIONAL_DOUBLE = 37;

  /**
   * The feature id for the '<em><b>Double0</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL_DOUBLE__DOUBLE0 = 0;

  /**
   * The feature id for the '<em><b>Double1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL_DOUBLE__DOUBLE1 = 1;

  /**
   * The feature id for the '<em><b>Double2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL_DOUBLE__DOUBLE2 = 2;

  /**
   * The number of structural features of the '<em>Optional Double</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int OPTIONAL_DOUBLE_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.NullValueImpl <em>Null Value</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.NullValueImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getNullValue()
   * @generated
   */
  int NULL_VALUE = 38;

  /**
   * The feature id for the '<em><b>Value</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_VALUE__VALUE = 0;

  /**
   * The feature id for the '<em><b>Foo</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_VALUE__FOO = 1;

  /**
   * The number of structural features of the '<em>Null Value</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_VALUE_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.NullCrossRefImpl <em>Null Cross Ref</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.NullCrossRefImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getNullCrossRef()
   * @generated
   */
  int NULL_CROSS_REF = 39;

  /**
   * The feature id for the '<em><b>Ref</b></em>' reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_CROSS_REF__REF = 0;

  /**
   * The feature id for the '<em><b>Foo</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_CROSS_REF__FOO = 1;

  /**
   * The number of structural features of the '<em>Null Cross Ref</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int NULL_CROSS_REF_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.FragmentCallerTypeImpl <em>Fragment Caller Type</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.FragmentCallerTypeImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getFragmentCallerType()
   * @generated
   */
  int FRAGMENT_CALLER_TYPE = 40;

  /**
   * The feature id for the '<em><b>Val1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int FRAGMENT_CALLER_TYPE__VAL1 = 0;

  /**
   * The feature id for the '<em><b>Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int FRAGMENT_CALLER_TYPE__VAL = 1;

  /**
   * The feature id for the '<em><b>Frag Val</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int FRAGMENT_CALLER_TYPE__FRAG_VAL = 2;

  /**
   * The number of structural features of the '<em>Fragment Caller Type</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int FRAGMENT_CALLER_TYPE_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterCallerImpl <em>Parameter Caller</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterCallerImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterCaller()
   * @generated
   */
  int PARAMETER_CALLER = 41;

  /**
   * The feature id for the '<em><b>P</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETER_CALLER__P = 0;

  /**
   * The number of structural features of the '<em>Parameter Caller</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETER_CALLER_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterizedImpl <em>Parameterized</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterizedImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterized()
   * @generated
   */
  int PARAMETERIZED = 42;

  /**
   * The feature id for the '<em><b>V1</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETERIZED__V1 = 0;

  /**
   * The feature id for the '<em><b>V2</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETERIZED__V2 = 1;

  /**
   * The feature id for the '<em><b>V3</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETERIZED__V3 = 2;

  /**
   * The number of structural features of the '<em>Parameterized</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETERIZED_FEATURE_COUNT = 3;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterDelegationImpl <em>Parameter Delegation</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterDelegationImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterDelegation()
   * @generated
   */
  int PARAMETER_DELEGATION = 43;

  /**
   * The feature id for the '<em><b>P</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETER_DELEGATION__P = 0;

  /**
   * The number of structural features of the '<em>Parameter Delegation</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int PARAMETER_DELEGATION_FEATURE_COUNT = 1;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DelegationImpl <em>Delegation</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.DelegationImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDelegation()
   * @generated
   */
  int DELEGATION = 44;

  /**
   * The feature id for the '<em><b>P</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION__P = 0;

  /**
   * The feature id for the '<em><b>Np</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION__NP = 1;

  /**
   * The number of structural features of the '<em>Delegation</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_FEATURE_COUNT = 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DelegationAImpl <em>Delegation A</em>}' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.impl.DelegationAImpl
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDelegationA()
   * @generated
   */
  int DELEGATION_A = 45;

  /**
   * The feature id for the '<em><b>P</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_A__P = DELEGATION__P;

  /**
   * The feature id for the '<em><b>Np</b></em>' attribute.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_A__NP = DELEGATION__NP;

  /**
   * The feature id for the '<em><b>Left</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_A__LEFT = DELEGATION_FEATURE_COUNT + 0;

  /**
   * The feature id for the '<em><b>Rc2</b></em>' containment reference.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_A__RC2 = DELEGATION_FEATURE_COUNT + 1;

  /**
   * The number of structural features of the '<em>Delegation A</em>' class.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @generated
   * @ordered
   */
  int DELEGATION_A_FEATURE_COUNT = DELEGATION_FEATURE_COUNT + 2;

  /**
   * The meta object id for the '{@link org.eclipse.xtext.serializer.sequencertest.DefEnum <em>Def Enum</em>}' enum.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @see org.eclipse.xtext.serializer.sequencertest.DefEnum
   * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDefEnum()
   * @generated
   */
  int DEF_ENUM = 46;


  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Model <em>Model</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Model</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model
   * @generated
   */
  EClass getModel();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX1 <em>X1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX1()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X1();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX2 <em>X2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX2()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X2();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX3 <em>X3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX3()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X3();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX4 <em>X4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX4()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X4();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX5 <em>X5</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X5</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX5()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X5();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX6 <em>X6</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X6</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX6()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X6();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX7 <em>X7</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X7</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX7()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X7();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX8 <em>X8</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X8</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX8()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X8();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX9 <em>X9</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X9</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX9()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X9();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX10 <em>X10</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X10</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX10()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X10();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX11 <em>X11</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X11</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX11()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X11();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX12 <em>X12</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X12</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX12()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X12();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX13 <em>X13</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X13</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX13()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X13();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX14 <em>X14</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X14</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX14()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X14();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX15 <em>X15</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X15</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX15()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X15();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX19 <em>X19</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X19</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX19()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X19();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX20 <em>X20</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X20</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX20()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X20();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX21 <em>X21</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X21</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX21()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X21();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX22 <em>X22</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X22</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX22()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X22();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX23 <em>X23</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X23</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX23()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X23();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX24 <em>X24</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X24</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX24()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X24();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX25 <em>X25</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X25</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX25()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X25();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX26 <em>X26</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X26</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX26()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X26();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX27 <em>X27</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X27</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX27()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X27();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX28 <em>X28</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X28</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX28()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X28();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX29 <em>X29</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X29</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX29()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X29();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX30 <em>X30</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X30</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX30()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X30();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX31 <em>X31</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X31</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX31()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X31();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX32 <em>X32</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X32</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX32()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X32();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX33 <em>X33</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X33</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX33()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X33();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX34 <em>X34</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X34</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX34()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X34();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.Model#getX35 <em>X35</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>X35</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Model#getX35()
   * @see #getModel()
   * @generated
   */
  EReference getModel_X35();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SimpleGroup <em>Simple Group</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Simple Group</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleGroup
   * @generated
   */
  EClass getSimpleGroup();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleGroup#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleGroup#getVal1()
   * @see #getSimpleGroup()
   * @generated
   */
  EAttribute getSimpleGroup_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleGroup#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleGroup#getVal2()
   * @see #getSimpleGroup()
   * @generated
   */
  EAttribute getSimpleGroup_Val2();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SimpleAlternative <em>Simple Alternative</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Simple Alternative</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleAlternative
   * @generated
   */
  EClass getSimpleAlternative();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleAlternative#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleAlternative#getVal1()
   * @see #getSimpleAlternative()
   * @generated
   */
  EAttribute getSimpleAlternative_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleAlternative#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleAlternative#getVal2()
   * @see #getSimpleAlternative()
   * @generated
   */
  EAttribute getSimpleAlternative_Val2();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities <em>Simple Multiplicities</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Simple Multiplicities</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities
   * @generated
   */
  EClass getSimpleMultiplicities();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal1()
   * @see #getSimpleMultiplicities()
   * @generated
   */
  EAttribute getSimpleMultiplicities_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal2()
   * @see #getSimpleMultiplicities()
   * @generated
   */
  EAttribute getSimpleMultiplicities_Val2();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal3()
   * @see #getSimpleMultiplicities()
   * @generated
   */
  EAttribute getSimpleMultiplicities_Val3();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SimpleMultiplicities#getVal4()
   * @see #getSimpleMultiplicities()
   * @generated
   */
  EAttribute getSimpleMultiplicities_Val4();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities <em>Group Multiplicities</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Group Multiplicities</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities
   * @generated
   */
  EClass getGroupMultiplicities();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal1()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal2()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal3()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val3();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal4()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val4();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal5 <em>Val5</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val5</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal5()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val5();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal6 <em>Val6</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val6</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal6()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val6();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal7 <em>Val7</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val7</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.GroupMultiplicities#getVal7()
   * @see #getGroupMultiplicities()
   * @generated
   */
  EAttribute getGroupMultiplicities_Val7();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities <em>Alternative Multiplicities</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Alternative Multiplicities</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities
   * @generated
   */
  EClass getAlternativeMultiplicities();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal2()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal3()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val3();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal4()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val4();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal5 <em>Val5</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val5</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal5()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val5();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal6 <em>Val6</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val6</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal6()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val6();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal7 <em>Val7</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val7</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AlternativeMultiplicities#getVal7()
   * @see #getAlternativeMultiplicities()
   * @generated
   */
  EAttribute getAlternativeMultiplicities_Val7();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.List1 <em>List1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>List1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.List1
   * @generated
   */
  EClass getList1();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.List1#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.List1#getVal1()
   * @see #getList1()
   * @generated
   */
  EAttribute getList1_Val1();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.List2 <em>List2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>List2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.List2
   * @generated
   */
  EClass getList2();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.List2#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.List2#getVal1()
   * @see #getList2()
   * @generated
   */
  EAttribute getList2_Val1();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.AltList1 <em>Alt List1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Alt List1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList1
   * @generated
   */
  EClass getAltList1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList1#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList1#getVal1()
   * @see #getAltList1()
   * @generated
   */
  EAttribute getAltList1_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList1#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList1#getVal2()
   * @see #getAltList1()
   * @generated
   */
  EAttribute getAltList1_Val2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList1#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList1#getVal3()
   * @see #getAltList1()
   * @generated
   */
  EAttribute getAltList1_Val3();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList1#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList1#getVal4()
   * @see #getAltList1()
   * @generated
   */
  EAttribute getAltList1_Val4();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.AltList2 <em>Alt List2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Alt List2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList2
   * @generated
   */
  EClass getAltList2();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.AltList2#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList2#getVal1()
   * @see #getAltList2()
   * @generated
   */
  EAttribute getAltList2_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList2#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList2#getVal2()
   * @see #getAltList2()
   * @generated
   */
  EAttribute getAltList2_Val2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.AltList2#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.AltList2#getVal3()
   * @see #getAltList2()
   * @generated
   */
  EAttribute getAltList2_Val3();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleKeywords <em>Single Keywords</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Keywords</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleKeywords
   * @generated
   */
  EClass getSingleKeywords();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleKeywords#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleKeywords#getVal()
   * @see #getSingleKeywords()
   * @generated
   */
  EAttribute getSingleKeywords_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleKeywordsOrID <em>Single Keywords Or ID</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Keywords Or ID</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleKeywordsOrID
   * @generated
   */
  EClass getSingleKeywordsOrID();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleKeywordsOrID#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleKeywordsOrID#getVal()
   * @see #getSingleKeywordsOrID()
   * @generated
   */
  EAttribute getSingleKeywordsOrID_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleTerminals <em>Single Terminals</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Terminals</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleTerminals
   * @generated
   */
  EClass getSingleTerminals();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleTerminals#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleTerminals#getVal()
   * @see #getSingleTerminals()
   * @generated
   */
  EAttribute getSingleTerminals_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleEnum <em>Single Enum</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Enum</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleEnum
   * @generated
   */
  EClass getSingleEnum();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleEnum#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleEnum#getVal()
   * @see #getSingleEnum()
   * @generated
   */
  EAttribute getSingleEnum_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleCrossReference <em>Single Cross Reference</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Cross Reference</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleCrossReference
   * @generated
   */
  EClass getSingleCrossReference();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleCrossReference#getName <em>Name</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Name</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleCrossReference#getName()
   * @see #getSingleCrossReference()
   * @generated
   */
  EAttribute getSingleCrossReference_Name();

  /**
   * Returns the meta object for the reference '{@link org.eclipse.xtext.serializer.sequencertest.SingleCrossReference#getRef <em>Ref</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the reference '<em>Ref</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleCrossReference#getRef()
   * @see #getSingleCrossReference()
   * @generated
   */
  EReference getSingleCrossReference_Ref();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReference <em>Single Containment Reference</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Containment Reference</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReference
   * @generated
   */
  EClass getSingleContainmentReference();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReference#getChild <em>Child</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>Child</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReference#getChild()
   * @see #getSingleContainmentReference()
   * @generated
   */
  EReference getSingleContainmentReference_Child();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild1 <em>Single Containment Reference Child1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Containment Reference Child1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild1
   * @generated
   */
  EClass getSingleContainmentReferenceChild1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild1#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild1#getVal()
   * @see #getSingleContainmentReferenceChild1()
   * @generated
   */
  EAttribute getSingleContainmentReferenceChild1_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild2 <em>Single Containment Reference Child2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Containment Reference Child2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild2
   * @generated
   */
  EClass getSingleContainmentReferenceChild2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild2#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild2#getVal()
   * @see #getSingleContainmentReferenceChild2()
   * @generated
   */
  EAttribute getSingleContainmentReferenceChild2_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild3 <em>Single Containment Reference Child3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Single Containment Reference Child3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild3
   * @generated
   */
  EClass getSingleContainmentReferenceChild3();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild3#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.SingleContainmentReferenceChild3#getVal()
   * @see #getSingleContainmentReferenceChild3()
   * @generated
   */
  EAttribute getSingleContainmentReferenceChild3_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.MultiKeywords <em>Multi Keywords</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Multi Keywords</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiKeywords
   * @generated
   */
  EClass getMultiKeywords();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.MultiKeywords#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiKeywords#getVal()
   * @see #getMultiKeywords()
   * @generated
   */
  EAttribute getMultiKeywords_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.MultiKeywordsOrID <em>Multi Keywords Or ID</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Multi Keywords Or ID</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiKeywordsOrID
   * @generated
   */
  EClass getMultiKeywordsOrID();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.MultiKeywordsOrID#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiKeywordsOrID#getVal()
   * @see #getMultiKeywordsOrID()
   * @generated
   */
  EAttribute getMultiKeywordsOrID_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.MultiTerminals <em>Multi Terminals</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Multi Terminals</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiTerminals
   * @generated
   */
  EClass getMultiTerminals();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.MultiTerminals#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.MultiTerminals#getVal()
   * @see #getMultiTerminals()
   * @generated
   */
  EAttribute getMultiTerminals_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative1 <em>Dependent Alternative1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Dependent Alternative1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative1
   * @generated
   */
  EClass getDependentAlternative1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative1#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative1#getVal()
   * @see #getDependentAlternative1()
   * @generated
   */
  EAttribute getDependentAlternative1_Val();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative1#isFlag <em>Flag</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Flag</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative1#isFlag()
   * @see #getDependentAlternative1()
   * @generated
   */
  EAttribute getDependentAlternative1_Flag();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative2 <em>Dependent Alternative2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Dependent Alternative2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative2
   * @generated
   */
  EClass getDependentAlternative2();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative2#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative2#getVal()
   * @see #getDependentAlternative2()
   * @generated
   */
  EAttribute getDependentAlternative2_Val();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.DependentAlternative2#isFlag <em>Flag</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Flag</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DependentAlternative2#isFlag()
   * @see #getDependentAlternative2()
   * @generated
   */
  EAttribute getDependentAlternative2_Flag();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Optional <em>Optional</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Optional</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Optional
   * @generated
   */
  EClass getOptional();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Optional#getInt0 <em>Int0</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Int0</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Optional#getInt0()
   * @see #getOptional()
   * @generated
   */
  EAttribute getOptional_Int0();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Optional#getInt1 <em>Int1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Int1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Optional#getInt1()
   * @see #getOptional()
   * @generated
   */
  EAttribute getOptional_Int1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Optional#getInt2 <em>Int2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Int2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Optional#getInt2()
   * @see #getOptional()
   * @generated
   */
  EAttribute getOptional_Int2();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Float <em>Float</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Float</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Float
   * @generated
   */
  EClass getFloat();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative <em>Unordered Alternative</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Alternative</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative
   * @generated
   */
  EClass getUnorderedAlternative();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal1()
   * @see #getUnorderedAlternative()
   * @generated
   */
  EAttribute getUnorderedAlternative_Val1();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal2()
   * @see #getUnorderedAlternative()
   * @generated
   */
  EAttribute getUnorderedAlternative_Val2();

  /**
   * Returns the meta object for the containment reference list '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference list '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal3()
   * @see #getUnorderedAlternative()
   * @generated
   */
  EReference getUnorderedAlternative_Val3();

  /**
   * Returns the meta object for the containment reference list '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference list '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternative#getVal4()
   * @see #getUnorderedAlternative()
   * @generated
   */
  EReference getUnorderedAlternative_Val4();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal <em>Unordered Alternative Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Alternative Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal
   * @generated
   */
  EClass getUnorderedAlternativeVal();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal#getVal()
   * @see #getUnorderedAlternativeVal()
   * @generated
   */
  EAttribute getUnorderedAlternativeVal_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeValDelegate <em>Unordered Alternative Val Delegate</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Alternative Val Delegate</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeValDelegate
   * @generated
   */
  EClass getUnorderedAlternativeValDelegate();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal2 <em>Unordered Alternative Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Alternative Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal2
   * @generated
   */
  EClass getUnorderedAlternativeVal2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal2#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedAlternativeVal2#getVal()
   * @see #getUnorderedAlternativeVal2()
   * @generated
   */
  EAttribute getUnorderedAlternativeVal2_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroup <em>Unordered Group</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroup
   * @generated
   */
  EClass getUnorderedGroup();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal1()
   * @see #getUnorderedGroup()
   * @generated
   */
  EAttribute getUnorderedGroup_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal2()
   * @see #getUnorderedGroup()
   * @generated
   */
  EAttribute getUnorderedGroup_Val2();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal3()
   * @see #getUnorderedGroup()
   * @generated
   */
  EReference getUnorderedGroup_Val3();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroup#getVal4()
   * @see #getUnorderedGroup()
   * @generated
   */
  EReference getUnorderedGroup_Val4();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal <em>Unordered Group Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal
   * @generated
   */
  EClass getUnorderedGroupVal();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal#getVal()
   * @see #getUnorderedGroupVal()
   * @generated
   */
  EAttribute getUnorderedGroupVal_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupValDelegate <em>Unordered Group Val Delegate</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group Val Delegate</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupValDelegate
   * @generated
   */
  EClass getUnorderedGroupValDelegate();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal2 <em>Unordered Group Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal2
   * @generated
   */
  EClass getUnorderedGroupVal2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal2#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupVal2#getVal()
   * @see #getUnorderedGroupVal2()
   * @generated
   */
  EAttribute getUnorderedGroupVal2_Val();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional <em>Unordered Group Optional</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group Optional</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional
   * @generated
   */
  EClass getUnorderedGroupOptional();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVal1()
   * @see #getUnorderedGroupOptional()
   * @generated
   */
  EAttribute getUnorderedGroupOptional_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVa2 <em>Va2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Va2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVa2()
   * @see #getUnorderedGroupOptional()
   * @generated
   */
  EAttribute getUnorderedGroupOptional_Va2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupOptional#getVal3()
   * @see #getUnorderedGroupOptional()
   * @generated
   */
  EAttribute getUnorderedGroupOptional_Val3();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean <em>Unordered Group Boolean</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Unordered Group Boolean</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean
   * @generated
   */
  EClass getUnorderedGroupBoolean();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal1()
   * @see #getUnorderedGroupBoolean()
   * @generated
   */
  EAttribute getUnorderedGroupBoolean_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal2()
   * @see #getUnorderedGroupBoolean()
   * @generated
   */
  EAttribute getUnorderedGroupBoolean_Val2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.UnorderedGroupBoolean#isVal3()
   * @see #getUnorderedGroupBoolean()
   * @generated
   */
  EAttribute getUnorderedGroupBoolean_Val3();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Complex1 <em>Complex1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Complex1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1
   * @generated
   */
  EClass getComplex1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal1()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal2 <em>Val2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal2()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val2();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal3 <em>Val3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal3()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val3();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal4 <em>Val4</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val4</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal4()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val4();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal5 <em>Val5</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val5</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal5()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val5();

  /**
   * Returns the meta object for the attribute list '{@link org.eclipse.xtext.serializer.sequencertest.Complex1#getVal6 <em>Val6</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute list '<em>Val6</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Complex1#getVal6()
   * @see #getComplex1()
   * @generated
   */
  EAttribute getComplex1_Val6();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.OptionalDouble <em>Optional Double</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Optional Double</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.OptionalDouble
   * @generated
   */
  EClass getOptionalDouble();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble0 <em>Double0</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Double0</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble0()
   * @see #getOptionalDouble()
   * @generated
   */
  EAttribute getOptionalDouble_Double0();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble1 <em>Double1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Double1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble1()
   * @see #getOptionalDouble()
   * @generated
   */
  EAttribute getOptionalDouble_Double1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble2 <em>Double2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Double2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.OptionalDouble#getDouble2()
   * @see #getOptionalDouble()
   * @generated
   */
  EAttribute getOptionalDouble_Double2();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.NullValue <em>Null Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Null Value</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullValue
   * @generated
   */
  EClass getNullValue();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.NullValue#getValue <em>Value</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Value</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullValue#getValue()
   * @see #getNullValue()
   * @generated
   */
  EAttribute getNullValue_Value();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.NullValue#getFoo <em>Foo</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Foo</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullValue#getFoo()
   * @see #getNullValue()
   * @generated
   */
  EAttribute getNullValue_Foo();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.NullCrossRef <em>Null Cross Ref</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Null Cross Ref</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullCrossRef
   * @generated
   */
  EClass getNullCrossRef();

  /**
   * Returns the meta object for the reference '{@link org.eclipse.xtext.serializer.sequencertest.NullCrossRef#getRef <em>Ref</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the reference '<em>Ref</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullCrossRef#getRef()
   * @see #getNullCrossRef()
   * @generated
   */
  EReference getNullCrossRef_Ref();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.NullCrossRef#getFoo <em>Foo</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Foo</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.NullCrossRef#getFoo()
   * @see #getNullCrossRef()
   * @generated
   */
  EAttribute getNullCrossRef_Foo();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.FragmentCallerType <em>Fragment Caller Type</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Fragment Caller Type</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.FragmentCallerType
   * @generated
   */
  EClass getFragmentCallerType();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getVal1 <em>Val1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getVal1()
   * @see #getFragmentCallerType()
   * @generated
   */
  EAttribute getFragmentCallerType_Val1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getVal <em>Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getVal()
   * @see #getFragmentCallerType()
   * @generated
   */
  EAttribute getFragmentCallerType_Val();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getFragVal <em>Frag Val</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Frag Val</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.FragmentCallerType#getFragVal()
   * @see #getFragmentCallerType()
   * @generated
   */
  EAttribute getFragmentCallerType_FragVal();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.ParameterCaller <em>Parameter Caller</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Parameter Caller</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.ParameterCaller
   * @generated
   */
  EClass getParameterCaller();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.ParameterCaller#getP <em>P</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>P</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.ParameterCaller#getP()
   * @see #getParameterCaller()
   * @generated
   */
  EReference getParameterCaller_P();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Parameterized <em>Parameterized</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Parameterized</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Parameterized
   * @generated
   */
  EClass getParameterized();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Parameterized#getV1 <em>V1</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>V1</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Parameterized#getV1()
   * @see #getParameterized()
   * @generated
   */
  EAttribute getParameterized_V1();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Parameterized#getV2 <em>V2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>V2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Parameterized#getV2()
   * @see #getParameterized()
   * @generated
   */
  EAttribute getParameterized_V2();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Parameterized#getV3 <em>V3</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>V3</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Parameterized#getV3()
   * @see #getParameterized()
   * @generated
   */
  EAttribute getParameterized_V3();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.ParameterDelegation <em>Parameter Delegation</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Parameter Delegation</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.ParameterDelegation
   * @generated
   */
  EClass getParameterDelegation();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.ParameterDelegation#getP <em>P</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>P</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.ParameterDelegation#getP()
   * @see #getParameterDelegation()
   * @generated
   */
  EReference getParameterDelegation_P();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.Delegation <em>Delegation</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Delegation</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Delegation
   * @generated
   */
  EClass getDelegation();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Delegation#getP <em>P</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>P</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Delegation#getP()
   * @see #getDelegation()
   * @generated
   */
  EAttribute getDelegation_P();

  /**
   * Returns the meta object for the attribute '{@link org.eclipse.xtext.serializer.sequencertest.Delegation#getNp <em>Np</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the attribute '<em>Np</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.Delegation#getNp()
   * @see #getDelegation()
   * @generated
   */
  EAttribute getDelegation_Np();

  /**
   * Returns the meta object for class '{@link org.eclipse.xtext.serializer.sequencertest.DelegationA <em>Delegation A</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for class '<em>Delegation A</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DelegationA
   * @generated
   */
  EClass getDelegationA();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.DelegationA#getLeft <em>Left</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>Left</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DelegationA#getLeft()
   * @see #getDelegationA()
   * @generated
   */
  EReference getDelegationA_Left();

  /**
   * Returns the meta object for the containment reference '{@link org.eclipse.xtext.serializer.sequencertest.DelegationA#getRc2 <em>Rc2</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for the containment reference '<em>Rc2</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DelegationA#getRc2()
   * @see #getDelegationA()
   * @generated
   */
  EReference getDelegationA_Rc2();

  /**
   * Returns the meta object for enum '{@link org.eclipse.xtext.serializer.sequencertest.DefEnum <em>Def Enum</em>}'.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the meta object for enum '<em>Def Enum</em>'.
   * @see org.eclipse.xtext.serializer.sequencertest.DefEnum
   * @generated
   */
  EEnum getDefEnum();

  /**
   * Returns the factory that creates the instances of the model.
   * <!-- begin-user-doc -->
   * <!-- end-user-doc -->
   * @return the factory that creates the instances of the model.
   * @generated
   */
  SequencertestFactory getSequencertestFactory();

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
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ModelImpl <em>Model</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.ModelImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getModel()
     * @generated
     */
    EClass MODEL = eINSTANCE.getModel();

    /**
     * The meta object literal for the '<em><b>X1</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X1 = eINSTANCE.getModel_X1();

    /**
     * The meta object literal for the '<em><b>X2</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X2 = eINSTANCE.getModel_X2();

    /**
     * The meta object literal for the '<em><b>X3</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X3 = eINSTANCE.getModel_X3();

    /**
     * The meta object literal for the '<em><b>X4</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X4 = eINSTANCE.getModel_X4();

    /**
     * The meta object literal for the '<em><b>X5</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X5 = eINSTANCE.getModel_X5();

    /**
     * The meta object literal for the '<em><b>X6</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X6 = eINSTANCE.getModel_X6();

    /**
     * The meta object literal for the '<em><b>X7</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X7 = eINSTANCE.getModel_X7();

    /**
     * The meta object literal for the '<em><b>X8</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X8 = eINSTANCE.getModel_X8();

    /**
     * The meta object literal for the '<em><b>X9</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X9 = eINSTANCE.getModel_X9();

    /**
     * The meta object literal for the '<em><b>X10</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X10 = eINSTANCE.getModel_X10();

    /**
     * The meta object literal for the '<em><b>X11</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X11 = eINSTANCE.getModel_X11();

    /**
     * The meta object literal for the '<em><b>X12</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X12 = eINSTANCE.getModel_X12();

    /**
     * The meta object literal for the '<em><b>X13</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X13 = eINSTANCE.getModel_X13();

    /**
     * The meta object literal for the '<em><b>X14</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X14 = eINSTANCE.getModel_X14();

    /**
     * The meta object literal for the '<em><b>X15</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X15 = eINSTANCE.getModel_X15();

    /**
     * The meta object literal for the '<em><b>X19</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X19 = eINSTANCE.getModel_X19();

    /**
     * The meta object literal for the '<em><b>X20</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X20 = eINSTANCE.getModel_X20();

    /**
     * The meta object literal for the '<em><b>X21</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X21 = eINSTANCE.getModel_X21();

    /**
     * The meta object literal for the '<em><b>X22</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X22 = eINSTANCE.getModel_X22();

    /**
     * The meta object literal for the '<em><b>X23</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X23 = eINSTANCE.getModel_X23();

    /**
     * The meta object literal for the '<em><b>X24</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X24 = eINSTANCE.getModel_X24();

    /**
     * The meta object literal for the '<em><b>X25</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X25 = eINSTANCE.getModel_X25();

    /**
     * The meta object literal for the '<em><b>X26</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X26 = eINSTANCE.getModel_X26();

    /**
     * The meta object literal for the '<em><b>X27</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X27 = eINSTANCE.getModel_X27();

    /**
     * The meta object literal for the '<em><b>X28</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X28 = eINSTANCE.getModel_X28();

    /**
     * The meta object literal for the '<em><b>X29</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X29 = eINSTANCE.getModel_X29();

    /**
     * The meta object literal for the '<em><b>X30</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X30 = eINSTANCE.getModel_X30();

    /**
     * The meta object literal for the '<em><b>X31</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X31 = eINSTANCE.getModel_X31();

    /**
     * The meta object literal for the '<em><b>X32</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X32 = eINSTANCE.getModel_X32();

    /**
     * The meta object literal for the '<em><b>X33</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X33 = eINSTANCE.getModel_X33();

    /**
     * The meta object literal for the '<em><b>X34</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X34 = eINSTANCE.getModel_X34();

    /**
     * The meta object literal for the '<em><b>X35</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference MODEL__X35 = eINSTANCE.getModel_X35();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleGroupImpl <em>Simple Group</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleGroupImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleGroup()
     * @generated
     */
    EClass SIMPLE_GROUP = eINSTANCE.getSimpleGroup();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_GROUP__VAL1 = eINSTANCE.getSimpleGroup_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_GROUP__VAL2 = eINSTANCE.getSimpleGroup_Val2();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleAlternativeImpl <em>Simple Alternative</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleAlternativeImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleAlternative()
     * @generated
     */
    EClass SIMPLE_ALTERNATIVE = eINSTANCE.getSimpleAlternative();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_ALTERNATIVE__VAL1 = eINSTANCE.getSimpleAlternative_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_ALTERNATIVE__VAL2 = eINSTANCE.getSimpleAlternative_Val2();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SimpleMultiplicitiesImpl <em>Simple Multiplicities</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SimpleMultiplicitiesImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSimpleMultiplicities()
     * @generated
     */
    EClass SIMPLE_MULTIPLICITIES = eINSTANCE.getSimpleMultiplicities();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_MULTIPLICITIES__VAL1 = eINSTANCE.getSimpleMultiplicities_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_MULTIPLICITIES__VAL2 = eINSTANCE.getSimpleMultiplicities_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_MULTIPLICITIES__VAL3 = eINSTANCE.getSimpleMultiplicities_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SIMPLE_MULTIPLICITIES__VAL4 = eINSTANCE.getSimpleMultiplicities_Val4();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.GroupMultiplicitiesImpl <em>Group Multiplicities</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.GroupMultiplicitiesImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getGroupMultiplicities()
     * @generated
     */
    EClass GROUP_MULTIPLICITIES = eINSTANCE.getGroupMultiplicities();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL1 = eINSTANCE.getGroupMultiplicities_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL2 = eINSTANCE.getGroupMultiplicities_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL3 = eINSTANCE.getGroupMultiplicities_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL4 = eINSTANCE.getGroupMultiplicities_Val4();

    /**
     * The meta object literal for the '<em><b>Val5</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL5 = eINSTANCE.getGroupMultiplicities_Val5();

    /**
     * The meta object literal for the '<em><b>Val6</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL6 = eINSTANCE.getGroupMultiplicities_Val6();

    /**
     * The meta object literal for the '<em><b>Val7</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute GROUP_MULTIPLICITIES__VAL7 = eINSTANCE.getGroupMultiplicities_Val7();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AlternativeMultiplicitiesImpl <em>Alternative Multiplicities</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.AlternativeMultiplicitiesImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAlternativeMultiplicities()
     * @generated
     */
    EClass ALTERNATIVE_MULTIPLICITIES = eINSTANCE.getAlternativeMultiplicities();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL2 = eINSTANCE.getAlternativeMultiplicities_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL3 = eINSTANCE.getAlternativeMultiplicities_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL4 = eINSTANCE.getAlternativeMultiplicities_Val4();

    /**
     * The meta object literal for the '<em><b>Val5</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL5 = eINSTANCE.getAlternativeMultiplicities_Val5();

    /**
     * The meta object literal for the '<em><b>Val6</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL6 = eINSTANCE.getAlternativeMultiplicities_Val6();

    /**
     * The meta object literal for the '<em><b>Val7</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALTERNATIVE_MULTIPLICITIES__VAL7 = eINSTANCE.getAlternativeMultiplicities_Val7();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.List1Impl <em>List1</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.List1Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getList1()
     * @generated
     */
    EClass LIST1 = eINSTANCE.getList1();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute LIST1__VAL1 = eINSTANCE.getList1_Val1();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.List2Impl <em>List2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.List2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getList2()
     * @generated
     */
    EClass LIST2 = eINSTANCE.getList2();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute LIST2__VAL1 = eINSTANCE.getList2_Val1();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AltList1Impl <em>Alt List1</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.AltList1Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAltList1()
     * @generated
     */
    EClass ALT_LIST1 = eINSTANCE.getAltList1();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST1__VAL1 = eINSTANCE.getAltList1_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST1__VAL2 = eINSTANCE.getAltList1_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST1__VAL3 = eINSTANCE.getAltList1_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST1__VAL4 = eINSTANCE.getAltList1_Val4();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.AltList2Impl <em>Alt List2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.AltList2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getAltList2()
     * @generated
     */
    EClass ALT_LIST2 = eINSTANCE.getAltList2();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST2__VAL1 = eINSTANCE.getAltList2_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST2__VAL2 = eINSTANCE.getAltList2_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute ALT_LIST2__VAL3 = eINSTANCE.getAltList2_Val3();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsImpl <em>Single Keywords</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleKeywords()
     * @generated
     */
    EClass SINGLE_KEYWORDS = eINSTANCE.getSingleKeywords();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_KEYWORDS__VAL = eINSTANCE.getSingleKeywords_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsOrIDImpl <em>Single Keywords Or ID</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleKeywordsOrIDImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleKeywordsOrID()
     * @generated
     */
    EClass SINGLE_KEYWORDS_OR_ID = eINSTANCE.getSingleKeywordsOrID();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_KEYWORDS_OR_ID__VAL = eINSTANCE.getSingleKeywordsOrID_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleTerminalsImpl <em>Single Terminals</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleTerminalsImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleTerminals()
     * @generated
     */
    EClass SINGLE_TERMINALS = eINSTANCE.getSingleTerminals();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_TERMINALS__VAL = eINSTANCE.getSingleTerminals_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleEnumImpl <em>Single Enum</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleEnumImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleEnum()
     * @generated
     */
    EClass SINGLE_ENUM = eINSTANCE.getSingleEnum();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_ENUM__VAL = eINSTANCE.getSingleEnum_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleCrossReferenceImpl <em>Single Cross Reference</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleCrossReferenceImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleCrossReference()
     * @generated
     */
    EClass SINGLE_CROSS_REFERENCE = eINSTANCE.getSingleCrossReference();

    /**
     * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_CROSS_REFERENCE__NAME = eINSTANCE.getSingleCrossReference_Name();

    /**
     * The meta object literal for the '<em><b>Ref</b></em>' reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference SINGLE_CROSS_REFERENCE__REF = eINSTANCE.getSingleCrossReference_Ref();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceImpl <em>Single Containment Reference</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReference()
     * @generated
     */
    EClass SINGLE_CONTAINMENT_REFERENCE = eINSTANCE.getSingleContainmentReference();

    /**
     * The meta object literal for the '<em><b>Child</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference SINGLE_CONTAINMENT_REFERENCE__CHILD = eINSTANCE.getSingleContainmentReference_Child();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild1Impl <em>Single Containment Reference Child1</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild1Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild1()
     * @generated
     */
    EClass SINGLE_CONTAINMENT_REFERENCE_CHILD1 = eINSTANCE.getSingleContainmentReferenceChild1();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_CONTAINMENT_REFERENCE_CHILD1__VAL = eINSTANCE.getSingleContainmentReferenceChild1_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild2Impl <em>Single Containment Reference Child2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild2()
     * @generated
     */
    EClass SINGLE_CONTAINMENT_REFERENCE_CHILD2 = eINSTANCE.getSingleContainmentReferenceChild2();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_CONTAINMENT_REFERENCE_CHILD2__VAL = eINSTANCE.getSingleContainmentReferenceChild2_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild3Impl <em>Single Containment Reference Child3</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SingleContainmentReferenceChild3Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getSingleContainmentReferenceChild3()
     * @generated
     */
    EClass SINGLE_CONTAINMENT_REFERENCE_CHILD3 = eINSTANCE.getSingleContainmentReferenceChild3();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute SINGLE_CONTAINMENT_REFERENCE_CHILD3__VAL = eINSTANCE.getSingleContainmentReferenceChild3_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsImpl <em>Multi Keywords</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiKeywords()
     * @generated
     */
    EClass MULTI_KEYWORDS = eINSTANCE.getMultiKeywords();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MULTI_KEYWORDS__VAL = eINSTANCE.getMultiKeywords_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsOrIDImpl <em>Multi Keywords Or ID</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiKeywordsOrIDImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiKeywordsOrID()
     * @generated
     */
    EClass MULTI_KEYWORDS_OR_ID = eINSTANCE.getMultiKeywordsOrID();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MULTI_KEYWORDS_OR_ID__VAL = eINSTANCE.getMultiKeywordsOrID_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.MultiTerminalsImpl <em>Multi Terminals</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.MultiTerminalsImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getMultiTerminals()
     * @generated
     */
    EClass MULTI_TERMINALS = eINSTANCE.getMultiTerminals();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute MULTI_TERMINALS__VAL = eINSTANCE.getMultiTerminals_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative1Impl <em>Dependent Alternative1</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative1Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDependentAlternative1()
     * @generated
     */
    EClass DEPENDENT_ALTERNATIVE1 = eINSTANCE.getDependentAlternative1();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DEPENDENT_ALTERNATIVE1__VAL = eINSTANCE.getDependentAlternative1_Val();

    /**
     * The meta object literal for the '<em><b>Flag</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DEPENDENT_ALTERNATIVE1__FLAG = eINSTANCE.getDependentAlternative1_Flag();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative2Impl <em>Dependent Alternative2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.DependentAlternative2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDependentAlternative2()
     * @generated
     */
    EClass DEPENDENT_ALTERNATIVE2 = eINSTANCE.getDependentAlternative2();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DEPENDENT_ALTERNATIVE2__VAL = eINSTANCE.getDependentAlternative2_Val();

    /**
     * The meta object literal for the '<em><b>Flag</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DEPENDENT_ALTERNATIVE2__FLAG = eINSTANCE.getDependentAlternative2_Flag();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.OptionalImpl <em>Optional</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.OptionalImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getOptional()
     * @generated
     */
    EClass OPTIONAL = eINSTANCE.getOptional();

    /**
     * The meta object literal for the '<em><b>Int0</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL__INT0 = eINSTANCE.getOptional_Int0();

    /**
     * The meta object literal for the '<em><b>Int1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL__INT1 = eINSTANCE.getOptional_Int1();

    /**
     * The meta object literal for the '<em><b>Int2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL__INT2 = eINSTANCE.getOptional_Int2();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.FloatImpl <em>Float</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.FloatImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getFloat()
     * @generated
     */
    EClass FLOAT = eINSTANCE.getFloat();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeImpl <em>Unordered Alternative</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternative()
     * @generated
     */
    EClass UNORDERED_ALTERNATIVE = eINSTANCE.getUnorderedAlternative();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_ALTERNATIVE__VAL1 = eINSTANCE.getUnorderedAlternative_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_ALTERNATIVE__VAL2 = eINSTANCE.getUnorderedAlternative_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' containment reference list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference UNORDERED_ALTERNATIVE__VAL3 = eINSTANCE.getUnorderedAlternative_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' containment reference list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference UNORDERED_ALTERNATIVE__VAL4 = eINSTANCE.getUnorderedAlternative_Val4();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValImpl <em>Unordered Alternative Val</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeVal()
     * @generated
     */
    EClass UNORDERED_ALTERNATIVE_VAL = eINSTANCE.getUnorderedAlternativeVal();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_ALTERNATIVE_VAL__VAL = eINSTANCE.getUnorderedAlternativeVal_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValDelegateImpl <em>Unordered Alternative Val Delegate</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeValDelegateImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeValDelegate()
     * @generated
     */
    EClass UNORDERED_ALTERNATIVE_VAL_DELEGATE = eINSTANCE.getUnorderedAlternativeValDelegate();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeVal2Impl <em>Unordered Alternative Val2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedAlternativeVal2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedAlternativeVal2()
     * @generated
     */
    EClass UNORDERED_ALTERNATIVE_VAL2 = eINSTANCE.getUnorderedAlternativeVal2();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_ALTERNATIVE_VAL2__VAL = eINSTANCE.getUnorderedAlternativeVal2_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupImpl <em>Unordered Group</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroup()
     * @generated
     */
    EClass UNORDERED_GROUP = eINSTANCE.getUnorderedGroup();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP__VAL1 = eINSTANCE.getUnorderedGroup_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP__VAL2 = eINSTANCE.getUnorderedGroup_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference UNORDERED_GROUP__VAL3 = eINSTANCE.getUnorderedGroup_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference UNORDERED_GROUP__VAL4 = eINSTANCE.getUnorderedGroup_Val4();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValImpl <em>Unordered Group Val</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupVal()
     * @generated
     */
    EClass UNORDERED_GROUP_VAL = eINSTANCE.getUnorderedGroupVal();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_VAL__VAL = eINSTANCE.getUnorderedGroupVal_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValDelegateImpl <em>Unordered Group Val Delegate</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupValDelegateImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupValDelegate()
     * @generated
     */
    EClass UNORDERED_GROUP_VAL_DELEGATE = eINSTANCE.getUnorderedGroupValDelegate();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupVal2Impl <em>Unordered Group Val2</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupVal2Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupVal2()
     * @generated
     */
    EClass UNORDERED_GROUP_VAL2 = eINSTANCE.getUnorderedGroupVal2();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_VAL2__VAL = eINSTANCE.getUnorderedGroupVal2_Val();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupOptionalImpl <em>Unordered Group Optional</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupOptionalImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupOptional()
     * @generated
     */
    EClass UNORDERED_GROUP_OPTIONAL = eINSTANCE.getUnorderedGroupOptional();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_OPTIONAL__VAL1 = eINSTANCE.getUnorderedGroupOptional_Val1();

    /**
     * The meta object literal for the '<em><b>Va2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_OPTIONAL__VA2 = eINSTANCE.getUnorderedGroupOptional_Va2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_OPTIONAL__VAL3 = eINSTANCE.getUnorderedGroupOptional_Val3();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupBooleanImpl <em>Unordered Group Boolean</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.UnorderedGroupBooleanImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getUnorderedGroupBoolean()
     * @generated
     */
    EClass UNORDERED_GROUP_BOOLEAN = eINSTANCE.getUnorderedGroupBoolean();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_BOOLEAN__VAL1 = eINSTANCE.getUnorderedGroupBoolean_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_BOOLEAN__VAL2 = eINSTANCE.getUnorderedGroupBoolean_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute UNORDERED_GROUP_BOOLEAN__VAL3 = eINSTANCE.getUnorderedGroupBoolean_Val3();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.Complex1Impl <em>Complex1</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.Complex1Impl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getComplex1()
     * @generated
     */
    EClass COMPLEX1 = eINSTANCE.getComplex1();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL1 = eINSTANCE.getComplex1_Val1();

    /**
     * The meta object literal for the '<em><b>Val2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL2 = eINSTANCE.getComplex1_Val2();

    /**
     * The meta object literal for the '<em><b>Val3</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL3 = eINSTANCE.getComplex1_Val3();

    /**
     * The meta object literal for the '<em><b>Val4</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL4 = eINSTANCE.getComplex1_Val4();

    /**
     * The meta object literal for the '<em><b>Val5</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL5 = eINSTANCE.getComplex1_Val5();

    /**
     * The meta object literal for the '<em><b>Val6</b></em>' attribute list feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute COMPLEX1__VAL6 = eINSTANCE.getComplex1_Val6();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.OptionalDoubleImpl <em>Optional Double</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.OptionalDoubleImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getOptionalDouble()
     * @generated
     */
    EClass OPTIONAL_DOUBLE = eINSTANCE.getOptionalDouble();

    /**
     * The meta object literal for the '<em><b>Double0</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL_DOUBLE__DOUBLE0 = eINSTANCE.getOptionalDouble_Double0();

    /**
     * The meta object literal for the '<em><b>Double1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL_DOUBLE__DOUBLE1 = eINSTANCE.getOptionalDouble_Double1();

    /**
     * The meta object literal for the '<em><b>Double2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute OPTIONAL_DOUBLE__DOUBLE2 = eINSTANCE.getOptionalDouble_Double2();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.NullValueImpl <em>Null Value</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.NullValueImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getNullValue()
     * @generated
     */
    EClass NULL_VALUE = eINSTANCE.getNullValue();

    /**
     * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute NULL_VALUE__VALUE = eINSTANCE.getNullValue_Value();

    /**
     * The meta object literal for the '<em><b>Foo</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute NULL_VALUE__FOO = eINSTANCE.getNullValue_Foo();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.NullCrossRefImpl <em>Null Cross Ref</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.NullCrossRefImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getNullCrossRef()
     * @generated
     */
    EClass NULL_CROSS_REF = eINSTANCE.getNullCrossRef();

    /**
     * The meta object literal for the '<em><b>Ref</b></em>' reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference NULL_CROSS_REF__REF = eINSTANCE.getNullCrossRef_Ref();

    /**
     * The meta object literal for the '<em><b>Foo</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute NULL_CROSS_REF__FOO = eINSTANCE.getNullCrossRef_Foo();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.FragmentCallerTypeImpl <em>Fragment Caller Type</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.FragmentCallerTypeImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getFragmentCallerType()
     * @generated
     */
    EClass FRAGMENT_CALLER_TYPE = eINSTANCE.getFragmentCallerType();

    /**
     * The meta object literal for the '<em><b>Val1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute FRAGMENT_CALLER_TYPE__VAL1 = eINSTANCE.getFragmentCallerType_Val1();

    /**
     * The meta object literal for the '<em><b>Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute FRAGMENT_CALLER_TYPE__VAL = eINSTANCE.getFragmentCallerType_Val();

    /**
     * The meta object literal for the '<em><b>Frag Val</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute FRAGMENT_CALLER_TYPE__FRAG_VAL = eINSTANCE.getFragmentCallerType_FragVal();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterCallerImpl <em>Parameter Caller</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterCallerImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterCaller()
     * @generated
     */
    EClass PARAMETER_CALLER = eINSTANCE.getParameterCaller();

    /**
     * The meta object literal for the '<em><b>P</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference PARAMETER_CALLER__P = eINSTANCE.getParameterCaller_P();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterizedImpl <em>Parameterized</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterizedImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterized()
     * @generated
     */
    EClass PARAMETERIZED = eINSTANCE.getParameterized();

    /**
     * The meta object literal for the '<em><b>V1</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute PARAMETERIZED__V1 = eINSTANCE.getParameterized_V1();

    /**
     * The meta object literal for the '<em><b>V2</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute PARAMETERIZED__V2 = eINSTANCE.getParameterized_V2();

    /**
     * The meta object literal for the '<em><b>V3</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute PARAMETERIZED__V3 = eINSTANCE.getParameterized_V3();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.ParameterDelegationImpl <em>Parameter Delegation</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.ParameterDelegationImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getParameterDelegation()
     * @generated
     */
    EClass PARAMETER_DELEGATION = eINSTANCE.getParameterDelegation();

    /**
     * The meta object literal for the '<em><b>P</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference PARAMETER_DELEGATION__P = eINSTANCE.getParameterDelegation_P();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DelegationImpl <em>Delegation</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.DelegationImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDelegation()
     * @generated
     */
    EClass DELEGATION = eINSTANCE.getDelegation();

    /**
     * The meta object literal for the '<em><b>P</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DELEGATION__P = eINSTANCE.getDelegation_P();

    /**
     * The meta object literal for the '<em><b>Np</b></em>' attribute feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EAttribute DELEGATION__NP = eINSTANCE.getDelegation_Np();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.impl.DelegationAImpl <em>Delegation A</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.impl.DelegationAImpl
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDelegationA()
     * @generated
     */
    EClass DELEGATION_A = eINSTANCE.getDelegationA();

    /**
     * The meta object literal for the '<em><b>Left</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference DELEGATION_A__LEFT = eINSTANCE.getDelegationA_Left();

    /**
     * The meta object literal for the '<em><b>Rc2</b></em>' containment reference feature.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    EReference DELEGATION_A__RC2 = eINSTANCE.getDelegationA_Rc2();

    /**
     * The meta object literal for the '{@link org.eclipse.xtext.serializer.sequencertest.DefEnum <em>Def Enum</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.xtext.serializer.sequencertest.DefEnum
     * @see org.eclipse.xtext.serializer.sequencertest.impl.SequencertestPackageImpl#getDefEnum()
     * @generated
     */
    EEnum DEF_ENUM = eINSTANCE.getDefEnum();

  }

} //SequencertestPackage
