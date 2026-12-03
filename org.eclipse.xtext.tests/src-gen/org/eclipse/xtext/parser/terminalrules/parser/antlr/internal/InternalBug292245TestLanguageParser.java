package org.eclipse.xtext.parser.terminalrules.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.eclipse.xtext.parser.terminalrules.services.Bug292245TestLanguageGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

/*******************************************************************************
 * Copyright (c) 2010, 2026 itemis AG (http://www.itemis.eu) and others.
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 *******************************************************************************/
@SuppressWarnings("all")
public class InternalBug292245TestLanguageParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_APOSTROPHE_CHAR", "RULE_CHAR", "RULE_WS", "'FIX'", "'ERROR'", "'TICK'", "'^'"
    };
    public static final int T__9=9;
    public static final int T__8=8;
    public static final int T__7=7;
    public static final int RULE_WS=6;
    public static final int RULE_APOSTROPHE_CHAR=4;
    public static final int RULE_CHAR=5;
    public static final int EOF=-1;
    public static final int T__10=10;

    // delegates
    // delegators


        public InternalBug292245TestLanguageParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalBug292245TestLanguageParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalBug292245TestLanguageParser.tokenNames; }
    public String getGrammarFileName() { return "InternalBug292245TestLanguage.g"; }



     	private Bug292245TestLanguageGrammarAccess grammarAccess;

        public InternalBug292245TestLanguageParser(TokenStream input, Bug292245TestLanguageGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected Bug292245TestLanguageGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalBug292245TestLanguage.g:69:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:71:2: (iv_ruleModel= ruleModel EOF )
            // InternalBug292245TestLanguage.g:72:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalBug292245TestLanguage.g:81:1: ruleModel returns [EObject current=null] : ( (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ ) | (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ ) | (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ ) )* ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_fix_1_0 = null;

        AntlrDatatypeRuleToken lv_error_3_0 = null;

        AntlrDatatypeRuleToken lv_tick_5_0 = null;



        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:88:2: ( ( (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ ) | (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ ) | (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ ) )* )
            // InternalBug292245TestLanguage.g:89:2: ( (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ ) | (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ ) | (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ ) )*
            {
            // InternalBug292245TestLanguage.g:89:2: ( (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ ) | (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ ) | (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ ) )*
            loop4:
            do {
                int alt4=4;
                switch ( input.LA(1) ) {
                case 7:
                    {
                    alt4=1;
                    }
                    break;
                case 8:
                    {
                    alt4=2;
                    }
                    break;
                case 9:
                    {
                    alt4=3;
                    }
                    break;

                }

                switch (alt4) {
            	case 1 :
            	    // InternalBug292245TestLanguage.g:90:3: (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ )
            	    {
            	    // InternalBug292245TestLanguage.g:90:3: (otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+ )
            	    // InternalBug292245TestLanguage.g:91:4: otherlv_0= 'FIX' ( (lv_fix_1_0= ruleFix ) )+
            	    {
            	    otherlv_0=(Token)match(input,7,FollowSets000.FOLLOW_3); 

            	    				newLeafNode(otherlv_0, grammarAccess.getModelAccess().getFIXKeyword_0_0());
            	    			
            	    // InternalBug292245TestLanguage.g:95:4: ( (lv_fix_1_0= ruleFix ) )+
            	    int cnt1=0;
            	    loop1:
            	    do {
            	        int alt1=2;
            	        int LA1_0 = input.LA(1);

            	        if ( (LA1_0==RULE_APOSTROPHE_CHAR) ) {
            	            alt1=1;
            	        }


            	        switch (alt1) {
            	    	case 1 :
            	    	    // InternalBug292245TestLanguage.g:96:5: (lv_fix_1_0= ruleFix )
            	    	    {
            	    	    // InternalBug292245TestLanguage.g:96:5: (lv_fix_1_0= ruleFix )
            	    	    // InternalBug292245TestLanguage.g:97:6: lv_fix_1_0= ruleFix
            	    	    {

            	    	    						newCompositeNode(grammarAccess.getModelAccess().getFixFixParserRuleCall_0_1_0());
            	    	    					
            	    	    pushFollow(FollowSets000.FOLLOW_4);
            	    	    lv_fix_1_0=ruleFix();

            	    	    state._fsp--;


            	    	    						if (current==null) {
            	    	    							current = createModelElementForParent(grammarAccess.getModelRule());
            	    	    						}
            	    	    						add(
            	    	    							current,
            	    	    							"fix",
            	    	    							lv_fix_1_0,
            	    	    							"org.eclipse.xtext.parser.terminalrules.Bug292245TestLanguage.Fix");
            	    	    						afterParserOrEnumRuleCall();
            	    	    					

            	    	    }


            	    	    }
            	    	    break;

            	    	default :
            	    	    if ( cnt1 >= 1 ) break loop1;
            	                EarlyExitException eee =
            	                    new EarlyExitException(1, input);
            	                throw eee;
            	        }
            	        cnt1++;
            	    } while (true);


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalBug292245TestLanguage.g:116:3: (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ )
            	    {
            	    // InternalBug292245TestLanguage.g:116:3: (otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+ )
            	    // InternalBug292245TestLanguage.g:117:4: otherlv_2= 'ERROR' ( (lv_error_3_0= ruleError ) )+
            	    {
            	    otherlv_2=(Token)match(input,8,FollowSets000.FOLLOW_3); 

            	    				newLeafNode(otherlv_2, grammarAccess.getModelAccess().getERRORKeyword_1_0());
            	    			
            	    // InternalBug292245TestLanguage.g:121:4: ( (lv_error_3_0= ruleError ) )+
            	    int cnt2=0;
            	    loop2:
            	    do {
            	        int alt2=2;
            	        int LA2_0 = input.LA(1);

            	        if ( (LA2_0==RULE_APOSTROPHE_CHAR) ) {
            	            alt2=1;
            	        }


            	        switch (alt2) {
            	    	case 1 :
            	    	    // InternalBug292245TestLanguage.g:122:5: (lv_error_3_0= ruleError )
            	    	    {
            	    	    // InternalBug292245TestLanguage.g:122:5: (lv_error_3_0= ruleError )
            	    	    // InternalBug292245TestLanguage.g:123:6: lv_error_3_0= ruleError
            	    	    {

            	    	    						newCompositeNode(grammarAccess.getModelAccess().getErrorErrorParserRuleCall_1_1_0());
            	    	    					
            	    	    pushFollow(FollowSets000.FOLLOW_4);
            	    	    lv_error_3_0=ruleError();

            	    	    state._fsp--;


            	    	    						if (current==null) {
            	    	    							current = createModelElementForParent(grammarAccess.getModelRule());
            	    	    						}
            	    	    						add(
            	    	    							current,
            	    	    							"error",
            	    	    							lv_error_3_0,
            	    	    							"org.eclipse.xtext.parser.terminalrules.Bug292245TestLanguage.Error");
            	    	    						afterParserOrEnumRuleCall();
            	    	    					

            	    	    }


            	    	    }
            	    	    break;

            	    	default :
            	    	    if ( cnt2 >= 1 ) break loop2;
            	                EarlyExitException eee =
            	                    new EarlyExitException(2, input);
            	                throw eee;
            	        }
            	        cnt2++;
            	    } while (true);


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalBug292245TestLanguage.g:142:3: (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ )
            	    {
            	    // InternalBug292245TestLanguage.g:142:3: (otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+ )
            	    // InternalBug292245TestLanguage.g:143:4: otherlv_4= 'TICK' ( (lv_tick_5_0= ruleApostrophe ) )+
            	    {
            	    otherlv_4=(Token)match(input,9,FollowSets000.FOLLOW_3); 

            	    				newLeafNode(otherlv_4, grammarAccess.getModelAccess().getTICKKeyword_2_0());
            	    			
            	    // InternalBug292245TestLanguage.g:147:4: ( (lv_tick_5_0= ruleApostrophe ) )+
            	    int cnt3=0;
            	    loop3:
            	    do {
            	        int alt3=2;
            	        int LA3_0 = input.LA(1);

            	        if ( (LA3_0==RULE_APOSTROPHE_CHAR) ) {
            	            alt3=1;
            	        }


            	        switch (alt3) {
            	    	case 1 :
            	    	    // InternalBug292245TestLanguage.g:148:5: (lv_tick_5_0= ruleApostrophe )
            	    	    {
            	    	    // InternalBug292245TestLanguage.g:148:5: (lv_tick_5_0= ruleApostrophe )
            	    	    // InternalBug292245TestLanguage.g:149:6: lv_tick_5_0= ruleApostrophe
            	    	    {

            	    	    						newCompositeNode(grammarAccess.getModelAccess().getTickApostropheParserRuleCall_2_1_0());
            	    	    					
            	    	    pushFollow(FollowSets000.FOLLOW_4);
            	    	    lv_tick_5_0=ruleApostrophe();

            	    	    state._fsp--;


            	    	    						if (current==null) {
            	    	    							current = createModelElementForParent(grammarAccess.getModelRule());
            	    	    						}
            	    	    						add(
            	    	    							current,
            	    	    							"tick",
            	    	    							lv_tick_5_0,
            	    	    							"org.eclipse.xtext.parser.terminalrules.Bug292245TestLanguage.Apostrophe");
            	    	    						afterParserOrEnumRuleCall();
            	    	    					

            	    	    }


            	    	    }
            	    	    break;

            	    	default :
            	    	    if ( cnt3 >= 1 ) break loop3;
            	                EarlyExitException eee =
            	                    new EarlyExitException(3, input);
            	                throw eee;
            	        }
            	        cnt3++;
            	    } while (true);


            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleError"
    // InternalBug292245TestLanguage.g:174:1: entryRuleError returns [String current=null] : iv_ruleError= ruleError EOF ;
    public final String entryRuleError() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleError = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalBug292245TestLanguage.g:176:2: (iv_ruleError= ruleError EOF )
            // InternalBug292245TestLanguage.g:177:2: iv_ruleError= ruleError EOF
            {
             newCompositeNode(grammarAccess.getErrorRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleError=ruleError();

            state._fsp--;

             current =iv_ruleError.getText(); 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleError"


    // $ANTLR start "ruleError"
    // InternalBug292245TestLanguage.g:186:1: ruleError returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR ) ;
    public final AntlrDatatypeRuleToken ruleError() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_APOSTROPHE_CHAR_0=null;
        Token this_APOSTROPHE_CHAR_2=null;
        AntlrDatatypeRuleToken this_Graphical_1 = null;



        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalBug292245TestLanguage.g:193:2: ( (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR ) )
            // InternalBug292245TestLanguage.g:194:2: (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR )
            {
            // InternalBug292245TestLanguage.g:194:2: (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR )
            // InternalBug292245TestLanguage.g:195:3: this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR
            {
            this_APOSTROPHE_CHAR_0=(Token)match(input,RULE_APOSTROPHE_CHAR,FollowSets000.FOLLOW_5); 

            			current.merge(this_APOSTROPHE_CHAR_0);
            		

            			newLeafNode(this_APOSTROPHE_CHAR_0, grammarAccess.getErrorAccess().getAPOSTROPHE_CHARTerminalRuleCall_0());
            		

            			newCompositeNode(grammarAccess.getErrorAccess().getGraphicalParserRuleCall_1());
            		
            pushFollow(FollowSets000.FOLLOW_3);
            this_Graphical_1=ruleGraphical();

            state._fsp--;


            			current.merge(this_Graphical_1);
            		

            			afterParserOrEnumRuleCall();
            		
            this_APOSTROPHE_CHAR_2=(Token)match(input,RULE_APOSTROPHE_CHAR,FollowSets000.FOLLOW_2); 

            			current.merge(this_APOSTROPHE_CHAR_2);
            		

            			newLeafNode(this_APOSTROPHE_CHAR_2, grammarAccess.getErrorAccess().getAPOSTROPHE_CHARTerminalRuleCall_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleError"


    // $ANTLR start "entryRuleFix"
    // InternalBug292245TestLanguage.g:226:1: entryRuleFix returns [String current=null] : iv_ruleFix= ruleFix EOF ;
    public final String entryRuleFix() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleFix = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalBug292245TestLanguage.g:228:2: (iv_ruleFix= ruleFix EOF )
            // InternalBug292245TestLanguage.g:229:2: iv_ruleFix= ruleFix EOF
            {
             newCompositeNode(grammarAccess.getFixRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleFix=ruleFix();

            state._fsp--;

             current =iv_ruleFix.getText(); 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleFix"


    // $ANTLR start "ruleFix"
    // InternalBug292245TestLanguage.g:238:1: ruleFix returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR this_Rehide_3= ruleRehide ) ;
    public final AntlrDatatypeRuleToken ruleFix() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_APOSTROPHE_CHAR_0=null;
        Token this_APOSTROPHE_CHAR_2=null;
        AntlrDatatypeRuleToken this_Graphical_1 = null;

        AntlrDatatypeRuleToken this_Rehide_3 = null;



        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalBug292245TestLanguage.g:245:2: ( (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR this_Rehide_3= ruleRehide ) )
            // InternalBug292245TestLanguage.g:246:2: (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR this_Rehide_3= ruleRehide )
            {
            // InternalBug292245TestLanguage.g:246:2: (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR this_Rehide_3= ruleRehide )
            // InternalBug292245TestLanguage.g:247:3: this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR this_Graphical_1= ruleGraphical this_APOSTROPHE_CHAR_2= RULE_APOSTROPHE_CHAR this_Rehide_3= ruleRehide
            {
            this_APOSTROPHE_CHAR_0=(Token)match(input,RULE_APOSTROPHE_CHAR,FollowSets000.FOLLOW_5); 

            			current.merge(this_APOSTROPHE_CHAR_0);
            		

            			newLeafNode(this_APOSTROPHE_CHAR_0, grammarAccess.getFixAccess().getAPOSTROPHE_CHARTerminalRuleCall_0());
            		

            			newCompositeNode(grammarAccess.getFixAccess().getGraphicalParserRuleCall_1());
            		
            pushFollow(FollowSets000.FOLLOW_3);
            this_Graphical_1=ruleGraphical();

            state._fsp--;


            			current.merge(this_Graphical_1);
            		

            			afterParserOrEnumRuleCall();
            		
            this_APOSTROPHE_CHAR_2=(Token)match(input,RULE_APOSTROPHE_CHAR,FollowSets000.FOLLOW_6); 

            			current.merge(this_APOSTROPHE_CHAR_2);
            		

            			newLeafNode(this_APOSTROPHE_CHAR_2, grammarAccess.getFixAccess().getAPOSTROPHE_CHARTerminalRuleCall_2());
            		

            			newCompositeNode(grammarAccess.getFixAccess().getRehideParserRuleCall_3());
            		
            pushFollow(FollowSets000.FOLLOW_2);
            this_Rehide_3=ruleRehide();

            state._fsp--;


            			current.merge(this_Rehide_3);
            		

            			afterParserOrEnumRuleCall();
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleFix"


    // $ANTLR start "entryRuleApostrophe"
    // InternalBug292245TestLanguage.g:288:1: entryRuleApostrophe returns [String current=null] : iv_ruleApostrophe= ruleApostrophe EOF ;
    public final String entryRuleApostrophe() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleApostrophe = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:290:2: (iv_ruleApostrophe= ruleApostrophe EOF )
            // InternalBug292245TestLanguage.g:291:2: iv_ruleApostrophe= ruleApostrophe EOF
            {
             newCompositeNode(grammarAccess.getApostropheRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleApostrophe=ruleApostrophe();

            state._fsp--;

             current =iv_ruleApostrophe.getText(); 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleApostrophe"


    // $ANTLR start "ruleApostrophe"
    // InternalBug292245TestLanguage.g:300:1: ruleApostrophe returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR ;
    public final AntlrDatatypeRuleToken ruleApostrophe() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_APOSTROPHE_CHAR_0=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:307:2: (this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR )
            // InternalBug292245TestLanguage.g:308:2: this_APOSTROPHE_CHAR_0= RULE_APOSTROPHE_CHAR
            {
            this_APOSTROPHE_CHAR_0=(Token)match(input,RULE_APOSTROPHE_CHAR,FollowSets000.FOLLOW_2); 

            		current.merge(this_APOSTROPHE_CHAR_0);
            	

            		newLeafNode(this_APOSTROPHE_CHAR_0, grammarAccess.getApostropheAccess().getAPOSTROPHE_CHARTerminalRuleCall());
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleApostrophe"


    // $ANTLR start "entryRuleRehide"
    // InternalBug292245TestLanguage.g:321:1: entryRuleRehide returns [String current=null] : iv_ruleRehide= ruleRehide EOF ;
    public final String entryRuleRehide() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleRehide = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:323:2: (iv_ruleRehide= ruleRehide EOF )
            // InternalBug292245TestLanguage.g:324:2: iv_ruleRehide= ruleRehide EOF
            {
             newCompositeNode(grammarAccess.getRehideRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleRehide=ruleRehide();

            state._fsp--;

             current =iv_ruleRehide.getText(); 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleRehide"


    // $ANTLR start "ruleRehide"
    // InternalBug292245TestLanguage.g:333:1: ruleRehide returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= '^' )? ;
    public final AntlrDatatypeRuleToken ruleRehide() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens("RULE_WS");

        try {
            // InternalBug292245TestLanguage.g:340:2: ( (kw= '^' )? )
            // InternalBug292245TestLanguage.g:341:2: (kw= '^' )?
            {
            // InternalBug292245TestLanguage.g:341:2: (kw= '^' )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==10) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalBug292245TestLanguage.g:342:3: kw= '^'
                    {
                    kw=(Token)match(input,10,FollowSets000.FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getRehideAccess().getCircumflexAccentKeyword());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleRehide"


    // $ANTLR start "entryRuleGraphical"
    // InternalBug292245TestLanguage.g:354:1: entryRuleGraphical returns [String current=null] : iv_ruleGraphical= ruleGraphical EOF ;
    public final String entryRuleGraphical() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleGraphical = null;


        try {
            // InternalBug292245TestLanguage.g:354:49: (iv_ruleGraphical= ruleGraphical EOF )
            // InternalBug292245TestLanguage.g:355:2: iv_ruleGraphical= ruleGraphical EOF
            {
             newCompositeNode(grammarAccess.getGraphicalRule()); 
            pushFollow(FollowSets000.FOLLOW_1);
            iv_ruleGraphical=ruleGraphical();

            state._fsp--;

             current =iv_ruleGraphical.getText(); 
            match(input,EOF,FollowSets000.FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleGraphical"


    // $ANTLR start "ruleGraphical"
    // InternalBug292245TestLanguage.g:361:1: ruleGraphical returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_CHAR_0= RULE_CHAR | this_WS_1= RULE_WS ) ;
    public final AntlrDatatypeRuleToken ruleGraphical() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_CHAR_0=null;
        Token this_WS_1=null;


        	enterRule();

        try {
            // InternalBug292245TestLanguage.g:367:2: ( (this_CHAR_0= RULE_CHAR | this_WS_1= RULE_WS ) )
            // InternalBug292245TestLanguage.g:368:2: (this_CHAR_0= RULE_CHAR | this_WS_1= RULE_WS )
            {
            // InternalBug292245TestLanguage.g:368:2: (this_CHAR_0= RULE_CHAR | this_WS_1= RULE_WS )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==RULE_CHAR) ) {
                alt6=1;
            }
            else if ( (LA6_0==RULE_WS) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalBug292245TestLanguage.g:369:3: this_CHAR_0= RULE_CHAR
                    {
                    this_CHAR_0=(Token)match(input,RULE_CHAR,FollowSets000.FOLLOW_2); 

                    			current.merge(this_CHAR_0);
                    		

                    			newLeafNode(this_CHAR_0, grammarAccess.getGraphicalAccess().getCHARTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalBug292245TestLanguage.g:377:3: this_WS_1= RULE_WS
                    {
                    this_WS_1=(Token)match(input,RULE_WS,FollowSets000.FOLLOW_2); 

                    			current.merge(this_WS_1);
                    		

                    			newLeafNode(this_WS_1, grammarAccess.getGraphicalAccess().getWSTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleGraphical"

    // Delegated rules


 

    
    private static class FollowSets000 {
        public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
        public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
        public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
        public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000392L});
        public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000060L});
        public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000400L});
    }


}