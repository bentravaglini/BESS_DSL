package org.example.bess.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.example.bess.dsl.services.BESSGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalBESSParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'container'", "'{'", "'}'", "'library'", "'batteryRackType'", "'manufacturer'", "'model'", "'capacityKWh'", "'minVoltage'", "'chemistry'", "'maxVoltage'", "'bmsType'", "'protocol'", "'inverterType'", "'ratedPowerKW'", "'minDCVoltage'", "'maxDCVoltage'", "'hvacType'", "'coolingCapacityKW'", "'coolingType'", "'batteryRack'", "'type'", "'bms'", "'inverter'", "'hvac'", "'connection'", "'connectionType'", "'source'", "'target'", "'-'", "'.'", "'E'", "'e'", "'LFP'", "'NMC'", "'AIR'", "'LIQUID'", "'DC'", "'AC'", "'COMMUNICATION'", "'CONTROL'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__51=51;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalBESSParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalBESSParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalBESSParser.tokenNames; }
    public String getGrammarFileName() { return "InternalBESS.g"; }



     	private BESSGrammarAccess grammarAccess;

        public InternalBESSParser(TokenStream input, BESSGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected BESSGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalBESS.g:65:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalBESS.g:65:46: (iv_ruleModel= ruleModel EOF )
            // InternalBESS.g:66:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalBESS.g:72:1: ruleModel returns [EObject current=null] : (this_BESSContainer_0= ruleBESSContainer | this_EquipmentLibrary_1= ruleEquipmentLibrary ) ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        EObject this_BESSContainer_0 = null;

        EObject this_EquipmentLibrary_1 = null;



        	enterRule();

        try {
            // InternalBESS.g:78:2: ( (this_BESSContainer_0= ruleBESSContainer | this_EquipmentLibrary_1= ruleEquipmentLibrary ) )
            // InternalBESS.g:79:2: (this_BESSContainer_0= ruleBESSContainer | this_EquipmentLibrary_1= ruleEquipmentLibrary )
            {
            // InternalBESS.g:79:2: (this_BESSContainer_0= ruleBESSContainer | this_EquipmentLibrary_1= ruleEquipmentLibrary )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==11) ) {
                alt1=1;
            }
            else if ( (LA1_0==14) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalBESS.g:80:3: this_BESSContainer_0= ruleBESSContainer
                    {

                    			newCompositeNode(grammarAccess.getModelAccess().getBESSContainerParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_BESSContainer_0=ruleBESSContainer();

                    state._fsp--;


                    			current = this_BESSContainer_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalBESS.g:89:3: this_EquipmentLibrary_1= ruleEquipmentLibrary
                    {

                    			newCompositeNode(grammarAccess.getModelAccess().getEquipmentLibraryParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_EquipmentLibrary_1=ruleEquipmentLibrary();

                    state._fsp--;


                    			current = this_EquipmentLibrary_1;
                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleBESSContainer"
    // InternalBESS.g:101:1: entryRuleBESSContainer returns [EObject current=null] : iv_ruleBESSContainer= ruleBESSContainer EOF ;
    public final EObject entryRuleBESSContainer() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBESSContainer = null;


        try {
            // InternalBESS.g:101:54: (iv_ruleBESSContainer= ruleBESSContainer EOF )
            // InternalBESS.g:102:2: iv_ruleBESSContainer= ruleBESSContainer EOF
            {
             newCompositeNode(grammarAccess.getBESSContainerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBESSContainer=ruleBESSContainer();

            state._fsp--;

             current =iv_ruleBESSContainer; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleBESSContainer"


    // $ANTLR start "ruleBESSContainer"
    // InternalBESS.g:108:1: ruleBESSContainer returns [EObject current=null] : ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' ) ;
    public final EObject ruleBESSContainer() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_6=null;
        EObject lv_equipment_4_0 = null;

        EObject lv_connections_5_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:114:2: ( ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' ) )
            // InternalBESS.g:115:2: ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' )
            {
            // InternalBESS.g:115:2: ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' )
            // InternalBESS.g:116:3: () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}'
            {
            // InternalBESS.g:116:3: ()
            // InternalBESS.g:117:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getBESSContainerAccess().getBESSContainerAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getBESSContainerAccess().getContainerKeyword_1());
            		
            // InternalBESS.g:127:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalBESS.g:128:4: (lv_name_2_0= RULE_ID )
            {
            // InternalBESS.g:128:4: (lv_name_2_0= RULE_ID )
            // InternalBESS.g:129:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_2_0, grammarAccess.getBESSContainerAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBESSContainerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_3, grammarAccess.getBESSContainerAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalBESS.g:149:3: ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )*
            loop2:
            do {
                int alt2=3;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==31||(LA2_0>=33 && LA2_0<=35)) ) {
                    alt2=1;
                }
                else if ( (LA2_0==36) ) {
                    alt2=2;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalBESS.g:150:4: ( (lv_equipment_4_0= ruleEquipment ) )
            	    {
            	    // InternalBESS.g:150:4: ( (lv_equipment_4_0= ruleEquipment ) )
            	    // InternalBESS.g:151:5: (lv_equipment_4_0= ruleEquipment )
            	    {
            	    // InternalBESS.g:151:5: (lv_equipment_4_0= ruleEquipment )
            	    // InternalBESS.g:152:6: lv_equipment_4_0= ruleEquipment
            	    {

            	    						newCompositeNode(grammarAccess.getBESSContainerAccess().getEquipmentEquipmentParserRuleCall_4_0_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_equipment_4_0=ruleEquipment();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getBESSContainerRule());
            	    						}
            	    						add(
            	    							current,
            	    							"equipment",
            	    							lv_equipment_4_0,
            	    							"org.example.bess.dsl.BESS.Equipment");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalBESS.g:170:4: ( (lv_connections_5_0= ruleConnection ) )
            	    {
            	    // InternalBESS.g:170:4: ( (lv_connections_5_0= ruleConnection ) )
            	    // InternalBESS.g:171:5: (lv_connections_5_0= ruleConnection )
            	    {
            	    // InternalBESS.g:171:5: (lv_connections_5_0= ruleConnection )
            	    // InternalBESS.g:172:6: lv_connections_5_0= ruleConnection
            	    {

            	    						newCompositeNode(grammarAccess.getBESSContainerAccess().getConnectionsConnectionParserRuleCall_4_1_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_connections_5_0=ruleConnection();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getBESSContainerRule());
            	    						}
            	    						add(
            	    							current,
            	    							"connections",
            	    							lv_connections_5_0,
            	    							"org.example.bess.dsl.BESS.Connection");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_6=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getBESSContainerAccess().getRightCurlyBracketKeyword_5());
            		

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
    // $ANTLR end "ruleBESSContainer"


    // $ANTLR start "entryRuleEquipmentLibrary"
    // InternalBESS.g:198:1: entryRuleEquipmentLibrary returns [EObject current=null] : iv_ruleEquipmentLibrary= ruleEquipmentLibrary EOF ;
    public final EObject entryRuleEquipmentLibrary() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipmentLibrary = null;


        try {
            // InternalBESS.g:198:57: (iv_ruleEquipmentLibrary= ruleEquipmentLibrary EOF )
            // InternalBESS.g:199:2: iv_ruleEquipmentLibrary= ruleEquipmentLibrary EOF
            {
             newCompositeNode(grammarAccess.getEquipmentLibraryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipmentLibrary=ruleEquipmentLibrary();

            state._fsp--;

             current =iv_ruleEquipmentLibrary; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleEquipmentLibrary"


    // $ANTLR start "ruleEquipmentLibrary"
    // InternalBESS.g:205:1: ruleEquipmentLibrary returns [EObject current=null] : ( () otherlv_1= 'library' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_types_4_0= ruleEquipmentType ) )* otherlv_5= '}' ) ;
    public final EObject ruleEquipmentLibrary() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_types_4_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:211:2: ( ( () otherlv_1= 'library' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_types_4_0= ruleEquipmentType ) )* otherlv_5= '}' ) )
            // InternalBESS.g:212:2: ( () otherlv_1= 'library' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_types_4_0= ruleEquipmentType ) )* otherlv_5= '}' )
            {
            // InternalBESS.g:212:2: ( () otherlv_1= 'library' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_types_4_0= ruleEquipmentType ) )* otherlv_5= '}' )
            // InternalBESS.g:213:3: () otherlv_1= 'library' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_types_4_0= ruleEquipmentType ) )* otherlv_5= '}'
            {
            // InternalBESS.g:213:3: ()
            // InternalBESS.g:214:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getEquipmentLibraryAccess().getEquipmentLibraryAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,14,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getEquipmentLibraryAccess().getLibraryKeyword_1());
            		
            // InternalBESS.g:224:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalBESS.g:225:4: (lv_name_2_0= RULE_ID )
            {
            // InternalBESS.g:225:4: (lv_name_2_0= RULE_ID )
            // InternalBESS.g:226:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_2_0, grammarAccess.getEquipmentLibraryAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEquipmentLibraryRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getEquipmentLibraryAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalBESS.g:246:3: ( (lv_types_4_0= ruleEquipmentType ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==15||LA3_0==22||LA3_0==24||LA3_0==28) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalBESS.g:247:4: (lv_types_4_0= ruleEquipmentType )
            	    {
            	    // InternalBESS.g:247:4: (lv_types_4_0= ruleEquipmentType )
            	    // InternalBESS.g:248:5: lv_types_4_0= ruleEquipmentType
            	    {

            	    					newCompositeNode(grammarAccess.getEquipmentLibraryAccess().getTypesEquipmentTypeParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_types_4_0=ruleEquipmentType();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getEquipmentLibraryRule());
            	    					}
            	    					add(
            	    						current,
            	    						"types",
            	    						lv_types_4_0,
            	    						"org.example.bess.dsl.BESS.EquipmentType");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getEquipmentLibraryAccess().getRightCurlyBracketKeyword_5());
            		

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
    // $ANTLR end "ruleEquipmentLibrary"


    // $ANTLR start "entryRuleEquipmentType"
    // InternalBESS.g:273:1: entryRuleEquipmentType returns [EObject current=null] : iv_ruleEquipmentType= ruleEquipmentType EOF ;
    public final EObject entryRuleEquipmentType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipmentType = null;


        try {
            // InternalBESS.g:273:54: (iv_ruleEquipmentType= ruleEquipmentType EOF )
            // InternalBESS.g:274:2: iv_ruleEquipmentType= ruleEquipmentType EOF
            {
             newCompositeNode(grammarAccess.getEquipmentTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipmentType=ruleEquipmentType();

            state._fsp--;

             current =iv_ruleEquipmentType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleEquipmentType"


    // $ANTLR start "ruleEquipmentType"
    // InternalBESS.g:280:1: ruleEquipmentType returns [EObject current=null] : (this_BatteryRackType_0= ruleBatteryRackType | this_BMSType_1= ruleBMSType | this_InverterType_2= ruleInverterType | this_HVACType_3= ruleHVACType ) ;
    public final EObject ruleEquipmentType() throws RecognitionException {
        EObject current = null;

        EObject this_BatteryRackType_0 = null;

        EObject this_BMSType_1 = null;

        EObject this_InverterType_2 = null;

        EObject this_HVACType_3 = null;



        	enterRule();

        try {
            // InternalBESS.g:286:2: ( (this_BatteryRackType_0= ruleBatteryRackType | this_BMSType_1= ruleBMSType | this_InverterType_2= ruleInverterType | this_HVACType_3= ruleHVACType ) )
            // InternalBESS.g:287:2: (this_BatteryRackType_0= ruleBatteryRackType | this_BMSType_1= ruleBMSType | this_InverterType_2= ruleInverterType | this_HVACType_3= ruleHVACType )
            {
            // InternalBESS.g:287:2: (this_BatteryRackType_0= ruleBatteryRackType | this_BMSType_1= ruleBMSType | this_InverterType_2= ruleInverterType | this_HVACType_3= ruleHVACType )
            int alt4=4;
            switch ( input.LA(1) ) {
            case 15:
                {
                alt4=1;
                }
                break;
            case 22:
                {
                alt4=2;
                }
                break;
            case 24:
                {
                alt4=3;
                }
                break;
            case 28:
                {
                alt4=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalBESS.g:288:3: this_BatteryRackType_0= ruleBatteryRackType
                    {

                    			newCompositeNode(grammarAccess.getEquipmentTypeAccess().getBatteryRackTypeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_BatteryRackType_0=ruleBatteryRackType();

                    state._fsp--;


                    			current = this_BatteryRackType_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalBESS.g:297:3: this_BMSType_1= ruleBMSType
                    {

                    			newCompositeNode(grammarAccess.getEquipmentTypeAccess().getBMSTypeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_BMSType_1=ruleBMSType();

                    state._fsp--;


                    			current = this_BMSType_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalBESS.g:306:3: this_InverterType_2= ruleInverterType
                    {

                    			newCompositeNode(grammarAccess.getEquipmentTypeAccess().getInverterTypeParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_InverterType_2=ruleInverterType();

                    state._fsp--;


                    			current = this_InverterType_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalBESS.g:315:3: this_HVACType_3= ruleHVACType
                    {

                    			newCompositeNode(grammarAccess.getEquipmentTypeAccess().getHVACTypeParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_HVACType_3=ruleHVACType();

                    state._fsp--;


                    			current = this_HVACType_3;
                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleEquipmentType"


    // $ANTLR start "entryRuleBatteryRackType"
    // InternalBESS.g:327:1: entryRuleBatteryRackType returns [EObject current=null] : iv_ruleBatteryRackType= ruleBatteryRackType EOF ;
    public final EObject entryRuleBatteryRackType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBatteryRackType = null;


        try {
            // InternalBESS.g:327:56: (iv_ruleBatteryRackType= ruleBatteryRackType EOF )
            // InternalBESS.g:328:2: iv_ruleBatteryRackType= ruleBatteryRackType EOF
            {
             newCompositeNode(grammarAccess.getBatteryRackTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBatteryRackType=ruleBatteryRackType();

            state._fsp--;

             current =iv_ruleBatteryRackType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleBatteryRackType"


    // $ANTLR start "ruleBatteryRackType"
    // InternalBESS.g:334:1: ruleBatteryRackType returns [EObject current=null] : (otherlv_0= 'batteryRackType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) ;
    public final EObject ruleBatteryRackType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        AntlrDatatypeRuleToken lv_manufacturer_4_0 = null;

        AntlrDatatypeRuleToken lv_model_6_0 = null;

        AntlrDatatypeRuleToken lv_capacityKWh_8_0 = null;

        AntlrDatatypeRuleToken lv_minVoltage_10_0 = null;

        Enumerator lv_chemistry_12_0 = null;

        AntlrDatatypeRuleToken lv_maxVoltage_14_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:340:2: ( (otherlv_0= 'batteryRackType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) )
            // InternalBESS.g:341:2: (otherlv_0= 'batteryRackType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' )
            {
            // InternalBESS.g:341:2: (otherlv_0= 'batteryRackType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' )
            // InternalBESS.g:342:3: otherlv_0= 'batteryRackType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= '}'
            {
            otherlv_0=(Token)match(input,15,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBatteryRackTypeAccess().getBatteryRackTypeKeyword_0());
            		
            // InternalBESS.g:346:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalBESS.g:347:4: (lv_name_1_0= RULE_ID )
            {
            // InternalBESS.g:347:4: (lv_name_1_0= RULE_ID )
            // InternalBESS.g:348:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getBatteryRackTypeAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBatteryRackTypeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getBatteryRackTypeAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getBatteryRackTypeAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:372:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:373:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:373:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:374:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_9);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getBatteryRackTypeAccess().getModelKeyword_5());
            		
            // InternalBESS.g:395:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:396:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:396:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:397:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_10);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,18,FOLLOW_11); 

            			newLeafNode(otherlv_7, grammarAccess.getBatteryRackTypeAccess().getCapacityKWhKeyword_7());
            		
            // InternalBESS.g:418:3: ( (lv_capacityKWh_8_0= ruleEDouble ) )
            // InternalBESS.g:419:4: (lv_capacityKWh_8_0= ruleEDouble )
            {
            // InternalBESS.g:419:4: (lv_capacityKWh_8_0= ruleEDouble )
            // InternalBESS.g:420:5: lv_capacityKWh_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getCapacityKWhEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_12);
            lv_capacityKWh_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"capacityKWh",
            						lv_capacityKWh_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,19,FOLLOW_11); 

            			newLeafNode(otherlv_9, grammarAccess.getBatteryRackTypeAccess().getMinVoltageKeyword_9());
            		
            // InternalBESS.g:441:3: ( (lv_minVoltage_10_0= ruleEDouble ) )
            // InternalBESS.g:442:4: (lv_minVoltage_10_0= ruleEDouble )
            {
            // InternalBESS.g:442:4: (lv_minVoltage_10_0= ruleEDouble )
            // InternalBESS.g:443:5: lv_minVoltage_10_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getMinVoltageEDoubleParserRuleCall_10_0());
            				
            pushFollow(FOLLOW_13);
            lv_minVoltage_10_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"minVoltage",
            						lv_minVoltage_10_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_11=(Token)match(input,20,FOLLOW_14); 

            			newLeafNode(otherlv_11, grammarAccess.getBatteryRackTypeAccess().getChemistryKeyword_11());
            		
            // InternalBESS.g:464:3: ( (lv_chemistry_12_0= ruleBatteryChemistry ) )
            // InternalBESS.g:465:4: (lv_chemistry_12_0= ruleBatteryChemistry )
            {
            // InternalBESS.g:465:4: (lv_chemistry_12_0= ruleBatteryChemistry )
            // InternalBESS.g:466:5: lv_chemistry_12_0= ruleBatteryChemistry
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getChemistryBatteryChemistryEnumRuleCall_12_0());
            				
            pushFollow(FOLLOW_15);
            lv_chemistry_12_0=ruleBatteryChemistry();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"chemistry",
            						lv_chemistry_12_0,
            						"org.example.bess.dsl.BESS.BatteryChemistry");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_13=(Token)match(input,21,FOLLOW_11); 

            			newLeafNode(otherlv_13, grammarAccess.getBatteryRackTypeAccess().getMaxVoltageKeyword_13());
            		
            // InternalBESS.g:487:3: ( (lv_maxVoltage_14_0= ruleEDouble ) )
            // InternalBESS.g:488:4: (lv_maxVoltage_14_0= ruleEDouble )
            {
            // InternalBESS.g:488:4: (lv_maxVoltage_14_0= ruleEDouble )
            // InternalBESS.g:489:5: lv_maxVoltage_14_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackTypeAccess().getMaxVoltageEDoubleParserRuleCall_14_0());
            				
            pushFollow(FOLLOW_16);
            lv_maxVoltage_14_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackTypeRule());
            					}
            					set(
            						current,
            						"maxVoltage",
            						lv_maxVoltage_14_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_15=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_15, grammarAccess.getBatteryRackTypeAccess().getRightCurlyBracketKeyword_15());
            		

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
    // $ANTLR end "ruleBatteryRackType"


    // $ANTLR start "entryRuleBMSType"
    // InternalBESS.g:514:1: entryRuleBMSType returns [EObject current=null] : iv_ruleBMSType= ruleBMSType EOF ;
    public final EObject entryRuleBMSType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBMSType = null;


        try {
            // InternalBESS.g:514:48: (iv_ruleBMSType= ruleBMSType EOF )
            // InternalBESS.g:515:2: iv_ruleBMSType= ruleBMSType EOF
            {
             newCompositeNode(grammarAccess.getBMSTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBMSType=ruleBMSType();

            state._fsp--;

             current =iv_ruleBMSType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleBMSType"


    // $ANTLR start "ruleBMSType"
    // InternalBESS.g:521:1: ruleBMSType returns [EObject current=null] : (otherlv_0= 'bmsType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' ) ;
    public final EObject ruleBMSType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        AntlrDatatypeRuleToken lv_manufacturer_4_0 = null;

        AntlrDatatypeRuleToken lv_model_6_0 = null;

        AntlrDatatypeRuleToken lv_protocol_8_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:527:2: ( (otherlv_0= 'bmsType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' ) )
            // InternalBESS.g:528:2: (otherlv_0= 'bmsType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' )
            {
            // InternalBESS.g:528:2: (otherlv_0= 'bmsType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' )
            // InternalBESS.g:529:3: otherlv_0= 'bmsType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,22,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBMSTypeAccess().getBmsTypeKeyword_0());
            		
            // InternalBESS.g:533:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalBESS.g:534:4: (lv_name_1_0= RULE_ID )
            {
            // InternalBESS.g:534:4: (lv_name_1_0= RULE_ID )
            // InternalBESS.g:535:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getBMSTypeAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBMSTypeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getBMSTypeAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getBMSTypeAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:559:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:560:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:560:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:561:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSTypeAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_9);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSTypeRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getBMSTypeAccess().getModelKeyword_5());
            		
            // InternalBESS.g:582:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:583:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:583:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:584:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSTypeAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_17);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSTypeRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,23,FOLLOW_8); 

            			newLeafNode(otherlv_7, grammarAccess.getBMSTypeAccess().getProtocolKeyword_7());
            		
            // InternalBESS.g:605:3: ( (lv_protocol_8_0= ruleEString ) )
            // InternalBESS.g:606:4: (lv_protocol_8_0= ruleEString )
            {
            // InternalBESS.g:606:4: (lv_protocol_8_0= ruleEString )
            // InternalBESS.g:607:5: lv_protocol_8_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSTypeAccess().getProtocolEStringParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_16);
            lv_protocol_8_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSTypeRule());
            					}
            					set(
            						current,
            						"protocol",
            						lv_protocol_8_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getBMSTypeAccess().getRightCurlyBracketKeyword_9());
            		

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
    // $ANTLR end "ruleBMSType"


    // $ANTLR start "entryRuleInverterType"
    // InternalBESS.g:632:1: entryRuleInverterType returns [EObject current=null] : iv_ruleInverterType= ruleInverterType EOF ;
    public final EObject entryRuleInverterType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleInverterType = null;


        try {
            // InternalBESS.g:632:53: (iv_ruleInverterType= ruleInverterType EOF )
            // InternalBESS.g:633:2: iv_ruleInverterType= ruleInverterType EOF
            {
             newCompositeNode(grammarAccess.getInverterTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleInverterType=ruleInverterType();

            state._fsp--;

             current =iv_ruleInverterType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleInverterType"


    // $ANTLR start "ruleInverterType"
    // InternalBESS.g:639:1: ruleInverterType returns [EObject current=null] : (otherlv_0= 'inverterType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' ) ;
    public final EObject ruleInverterType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        AntlrDatatypeRuleToken lv_manufacturer_4_0 = null;

        AntlrDatatypeRuleToken lv_model_6_0 = null;

        AntlrDatatypeRuleToken lv_ratedPowerKW_8_0 = null;

        AntlrDatatypeRuleToken lv_minDCVoltage_10_0 = null;

        AntlrDatatypeRuleToken lv_maxDCVoltage_12_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:645:2: ( (otherlv_0= 'inverterType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' ) )
            // InternalBESS.g:646:2: (otherlv_0= 'inverterType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' )
            {
            // InternalBESS.g:646:2: (otherlv_0= 'inverterType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' )
            // InternalBESS.g:647:3: otherlv_0= 'inverterType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getInverterTypeAccess().getInverterTypeKeyword_0());
            		
            // InternalBESS.g:651:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalBESS.g:652:4: (lv_name_1_0= RULE_ID )
            {
            // InternalBESS.g:652:4: (lv_name_1_0= RULE_ID )
            // InternalBESS.g:653:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getInverterTypeAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getInverterTypeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getInverterTypeAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getInverterTypeAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:677:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:678:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:678:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:679:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getInverterTypeAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_9);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterTypeRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getInverterTypeAccess().getModelKeyword_5());
            		
            // InternalBESS.g:700:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:701:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:701:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:702:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getInverterTypeAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_18);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterTypeRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,25,FOLLOW_11); 

            			newLeafNode(otherlv_7, grammarAccess.getInverterTypeAccess().getRatedPowerKWKeyword_7());
            		
            // InternalBESS.g:723:3: ( (lv_ratedPowerKW_8_0= ruleEDouble ) )
            // InternalBESS.g:724:4: (lv_ratedPowerKW_8_0= ruleEDouble )
            {
            // InternalBESS.g:724:4: (lv_ratedPowerKW_8_0= ruleEDouble )
            // InternalBESS.g:725:5: lv_ratedPowerKW_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterTypeAccess().getRatedPowerKWEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_19);
            lv_ratedPowerKW_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterTypeRule());
            					}
            					set(
            						current,
            						"ratedPowerKW",
            						lv_ratedPowerKW_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,26,FOLLOW_11); 

            			newLeafNode(otherlv_9, grammarAccess.getInverterTypeAccess().getMinDCVoltageKeyword_9());
            		
            // InternalBESS.g:746:3: ( (lv_minDCVoltage_10_0= ruleEDouble ) )
            // InternalBESS.g:747:4: (lv_minDCVoltage_10_0= ruleEDouble )
            {
            // InternalBESS.g:747:4: (lv_minDCVoltage_10_0= ruleEDouble )
            // InternalBESS.g:748:5: lv_minDCVoltage_10_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterTypeAccess().getMinDCVoltageEDoubleParserRuleCall_10_0());
            				
            pushFollow(FOLLOW_20);
            lv_minDCVoltage_10_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterTypeRule());
            					}
            					set(
            						current,
            						"minDCVoltage",
            						lv_minDCVoltage_10_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_11=(Token)match(input,27,FOLLOW_11); 

            			newLeafNode(otherlv_11, grammarAccess.getInverterTypeAccess().getMaxDCVoltageKeyword_11());
            		
            // InternalBESS.g:769:3: ( (lv_maxDCVoltage_12_0= ruleEDouble ) )
            // InternalBESS.g:770:4: (lv_maxDCVoltage_12_0= ruleEDouble )
            {
            // InternalBESS.g:770:4: (lv_maxDCVoltage_12_0= ruleEDouble )
            // InternalBESS.g:771:5: lv_maxDCVoltage_12_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterTypeAccess().getMaxDCVoltageEDoubleParserRuleCall_12_0());
            				
            pushFollow(FOLLOW_16);
            lv_maxDCVoltage_12_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterTypeRule());
            					}
            					set(
            						current,
            						"maxDCVoltage",
            						lv_maxDCVoltage_12_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_13=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_13, grammarAccess.getInverterTypeAccess().getRightCurlyBracketKeyword_13());
            		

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
    // $ANTLR end "ruleInverterType"


    // $ANTLR start "entryRuleHVACType"
    // InternalBESS.g:796:1: entryRuleHVACType returns [EObject current=null] : iv_ruleHVACType= ruleHVACType EOF ;
    public final EObject entryRuleHVACType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHVACType = null;


        try {
            // InternalBESS.g:796:49: (iv_ruleHVACType= ruleHVACType EOF )
            // InternalBESS.g:797:2: iv_ruleHVACType= ruleHVACType EOF
            {
             newCompositeNode(grammarAccess.getHVACTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHVACType=ruleHVACType();

            state._fsp--;

             current =iv_ruleHVACType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleHVACType"


    // $ANTLR start "ruleHVACType"
    // InternalBESS.g:803:1: ruleHVACType returns [EObject current=null] : (otherlv_0= 'hvacType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' ) ;
    public final EObject ruleHVACType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_manufacturer_4_0 = null;

        AntlrDatatypeRuleToken lv_model_6_0 = null;

        AntlrDatatypeRuleToken lv_coolingCapacityKW_8_0 = null;

        Enumerator lv_coolingType_10_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:809:2: ( (otherlv_0= 'hvacType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' ) )
            // InternalBESS.g:810:2: (otherlv_0= 'hvacType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' )
            {
            // InternalBESS.g:810:2: (otherlv_0= 'hvacType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' )
            // InternalBESS.g:811:3: otherlv_0= 'hvacType' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,28,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getHVACTypeAccess().getHvacTypeKeyword_0());
            		
            // InternalBESS.g:815:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalBESS.g:816:4: (lv_name_1_0= RULE_ID )
            {
            // InternalBESS.g:816:4: (lv_name_1_0= RULE_ID )
            // InternalBESS.g:817:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getHVACTypeAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getHVACTypeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getHVACTypeAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getHVACTypeAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:841:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:842:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:842:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:843:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getHVACTypeAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_9);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACTypeRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getHVACTypeAccess().getModelKeyword_5());
            		
            // InternalBESS.g:864:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:865:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:865:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:866:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getHVACTypeAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_21);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACTypeRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,29,FOLLOW_11); 

            			newLeafNode(otherlv_7, grammarAccess.getHVACTypeAccess().getCoolingCapacityKWKeyword_7());
            		
            // InternalBESS.g:887:3: ( (lv_coolingCapacityKW_8_0= ruleEDouble ) )
            // InternalBESS.g:888:4: (lv_coolingCapacityKW_8_0= ruleEDouble )
            {
            // InternalBESS.g:888:4: (lv_coolingCapacityKW_8_0= ruleEDouble )
            // InternalBESS.g:889:5: lv_coolingCapacityKW_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getHVACTypeAccess().getCoolingCapacityKWEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_22);
            lv_coolingCapacityKW_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACTypeRule());
            					}
            					set(
            						current,
            						"coolingCapacityKW",
            						lv_coolingCapacityKW_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,30,FOLLOW_23); 

            			newLeafNode(otherlv_9, grammarAccess.getHVACTypeAccess().getCoolingTypeKeyword_9());
            		
            // InternalBESS.g:910:3: ( (lv_coolingType_10_0= ruleCoolingType ) )
            // InternalBESS.g:911:4: (lv_coolingType_10_0= ruleCoolingType )
            {
            // InternalBESS.g:911:4: (lv_coolingType_10_0= ruleCoolingType )
            // InternalBESS.g:912:5: lv_coolingType_10_0= ruleCoolingType
            {

            					newCompositeNode(grammarAccess.getHVACTypeAccess().getCoolingTypeCoolingTypeEnumRuleCall_10_0());
            				
            pushFollow(FOLLOW_16);
            lv_coolingType_10_0=ruleCoolingType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACTypeRule());
            					}
            					set(
            						current,
            						"coolingType",
            						lv_coolingType_10_0,
            						"org.example.bess.dsl.BESS.CoolingType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_11=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getHVACTypeAccess().getRightCurlyBracketKeyword_11());
            		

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
    // $ANTLR end "ruleHVACType"


    // $ANTLR start "entryRuleEquipment"
    // InternalBESS.g:937:1: entryRuleEquipment returns [EObject current=null] : iv_ruleEquipment= ruleEquipment EOF ;
    public final EObject entryRuleEquipment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipment = null;


        try {
            // InternalBESS.g:937:50: (iv_ruleEquipment= ruleEquipment EOF )
            // InternalBESS.g:938:2: iv_ruleEquipment= ruleEquipment EOF
            {
             newCompositeNode(grammarAccess.getEquipmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipment=ruleEquipment();

            state._fsp--;

             current =iv_ruleEquipment; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleEquipment"


    // $ANTLR start "ruleEquipment"
    // InternalBESS.g:944:1: ruleEquipment returns [EObject current=null] : (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC ) ;
    public final EObject ruleEquipment() throws RecognitionException {
        EObject current = null;

        EObject this_BatteryRack_0 = null;

        EObject this_BMS_1 = null;

        EObject this_Inverter_2 = null;

        EObject this_HVAC_3 = null;



        	enterRule();

        try {
            // InternalBESS.g:950:2: ( (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC ) )
            // InternalBESS.g:951:2: (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC )
            {
            // InternalBESS.g:951:2: (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC )
            int alt5=4;
            switch ( input.LA(1) ) {
            case 31:
                {
                alt5=1;
                }
                break;
            case 33:
                {
                alt5=2;
                }
                break;
            case 34:
                {
                alt5=3;
                }
                break;
            case 35:
                {
                alt5=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }

            switch (alt5) {
                case 1 :
                    // InternalBESS.g:952:3: this_BatteryRack_0= ruleBatteryRack
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getBatteryRackParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_BatteryRack_0=ruleBatteryRack();

                    state._fsp--;


                    			current = this_BatteryRack_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalBESS.g:961:3: this_BMS_1= ruleBMS
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getBMSParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_BMS_1=ruleBMS();

                    state._fsp--;


                    			current = this_BMS_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalBESS.g:970:3: this_Inverter_2= ruleInverter
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getInverterParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Inverter_2=ruleInverter();

                    state._fsp--;


                    			current = this_Inverter_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalBESS.g:979:3: this_HVAC_3= ruleHVAC
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getHVACParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_HVAC_3=ruleHVAC();

                    state._fsp--;


                    			current = this_HVAC_3;
                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleEquipment"


    // $ANTLR start "entryRuleBatteryRack"
    // InternalBESS.g:991:1: entryRuleBatteryRack returns [EObject current=null] : iv_ruleBatteryRack= ruleBatteryRack EOF ;
    public final EObject entryRuleBatteryRack() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBatteryRack = null;


        try {
            // InternalBESS.g:991:52: (iv_ruleBatteryRack= ruleBatteryRack EOF )
            // InternalBESS.g:992:2: iv_ruleBatteryRack= ruleBatteryRack EOF
            {
             newCompositeNode(grammarAccess.getBatteryRackRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBatteryRack=ruleBatteryRack();

            state._fsp--;

             current =iv_ruleBatteryRack; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleBatteryRack"


    // $ANTLR start "ruleBatteryRack"
    // InternalBESS.g:998:1: ruleBatteryRack returns [EObject current=null] : (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) ) ) ;
    public final EObject ruleBatteryRack() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_17=null;
        Token otherlv_19=null;
        Token otherlv_21=null;
        AntlrDatatypeRuleToken lv_manufacturer_8_0 = null;

        AntlrDatatypeRuleToken lv_model_10_0 = null;

        AntlrDatatypeRuleToken lv_capacityKWh_12_0 = null;

        AntlrDatatypeRuleToken lv_minVoltage_14_0 = null;

        Enumerator lv_chemistry_16_0 = null;

        AntlrDatatypeRuleToken lv_maxVoltage_18_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:1004:2: ( (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) ) ) )
            // InternalBESS.g:1005:2: (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) ) )
            {
            // InternalBESS.g:1005:2: (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) ) )
            // InternalBESS.g:1006:3: otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) )
            {
            otherlv_0=(Token)match(input,31,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBatteryRackAccess().getBatteryRackKeyword_0());
            		
            // InternalBESS.g:1010:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:1011:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:1011:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:1012:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(lv_id_1_0, grammarAccess.getBatteryRackAccess().getIdIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBatteryRackRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalBESS.g:1028:3: ( (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) ) | (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==32) ) {
                alt6=1;
            }
            else if ( (LA6_0==12) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalBESS.g:1029:4: (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) )
                    {
                    // InternalBESS.g:1029:4: (otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) ) )
                    // InternalBESS.g:1030:5: otherlv_2= 'type' ( ( ruleEString ) ) otherlv_4= 'bms' ( ( ruleEString ) )
                    {
                    otherlv_2=(Token)match(input,32,FOLLOW_8); 

                    					newLeafNode(otherlv_2, grammarAccess.getBatteryRackAccess().getTypeKeyword_2_0_0());
                    				
                    // InternalBESS.g:1034:5: ( ( ruleEString ) )
                    // InternalBESS.g:1035:6: ( ruleEString )
                    {
                    // InternalBESS.g:1035:6: ( ruleEString )
                    // InternalBESS.g:1036:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getBatteryRackRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getTypeBatteryRackTypeCrossReference_2_0_1_0());
                    						
                    pushFollow(FOLLOW_25);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_4=(Token)match(input,33,FOLLOW_8); 

                    					newLeafNode(otherlv_4, grammarAccess.getBatteryRackAccess().getBmsKeyword_2_0_2());
                    				
                    // InternalBESS.g:1054:5: ( ( ruleEString ) )
                    // InternalBESS.g:1055:6: ( ruleEString )
                    {
                    // InternalBESS.g:1055:6: ( ruleEString )
                    // InternalBESS.g:1056:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getBatteryRackRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getBmsBMSCrossReference_2_0_3_0());
                    						
                    pushFollow(FOLLOW_2);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1072:4: (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' )
                    {
                    // InternalBESS.g:1072:4: (otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}' )
                    // InternalBESS.g:1073:5: otherlv_6= '{' otherlv_7= 'manufacturer' ( (lv_manufacturer_8_0= ruleEString ) ) otherlv_9= 'model' ( (lv_model_10_0= ruleEString ) ) otherlv_11= 'capacityKWh' ( (lv_capacityKWh_12_0= ruleEDouble ) ) otherlv_13= 'minVoltage' ( (lv_minVoltage_14_0= ruleEDouble ) ) otherlv_15= 'chemistry' ( (lv_chemistry_16_0= ruleBatteryChemistry ) ) otherlv_17= 'maxVoltage' ( (lv_maxVoltage_18_0= ruleEDouble ) ) otherlv_19= 'bms' ( ( ruleEString ) ) otherlv_21= '}'
                    {
                    otherlv_6=(Token)match(input,12,FOLLOW_7); 

                    					newLeafNode(otherlv_6, grammarAccess.getBatteryRackAccess().getLeftCurlyBracketKeyword_2_1_0());
                    				
                    otherlv_7=(Token)match(input,16,FOLLOW_8); 

                    					newLeafNode(otherlv_7, grammarAccess.getBatteryRackAccess().getManufacturerKeyword_2_1_1());
                    				
                    // InternalBESS.g:1081:5: ( (lv_manufacturer_8_0= ruleEString ) )
                    // InternalBESS.g:1082:6: (lv_manufacturer_8_0= ruleEString )
                    {
                    // InternalBESS.g:1082:6: (lv_manufacturer_8_0= ruleEString )
                    // InternalBESS.g:1083:7: lv_manufacturer_8_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getManufacturerEStringParserRuleCall_2_1_2_0());
                    						
                    pushFollow(FOLLOW_9);
                    lv_manufacturer_8_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"manufacturer",
                    								lv_manufacturer_8_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_9=(Token)match(input,17,FOLLOW_8); 

                    					newLeafNode(otherlv_9, grammarAccess.getBatteryRackAccess().getModelKeyword_2_1_3());
                    				
                    // InternalBESS.g:1104:5: ( (lv_model_10_0= ruleEString ) )
                    // InternalBESS.g:1105:6: (lv_model_10_0= ruleEString )
                    {
                    // InternalBESS.g:1105:6: (lv_model_10_0= ruleEString )
                    // InternalBESS.g:1106:7: lv_model_10_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getModelEStringParserRuleCall_2_1_4_0());
                    						
                    pushFollow(FOLLOW_10);
                    lv_model_10_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"model",
                    								lv_model_10_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_11=(Token)match(input,18,FOLLOW_11); 

                    					newLeafNode(otherlv_11, grammarAccess.getBatteryRackAccess().getCapacityKWhKeyword_2_1_5());
                    				
                    // InternalBESS.g:1127:5: ( (lv_capacityKWh_12_0= ruleEDouble ) )
                    // InternalBESS.g:1128:6: (lv_capacityKWh_12_0= ruleEDouble )
                    {
                    // InternalBESS.g:1128:6: (lv_capacityKWh_12_0= ruleEDouble )
                    // InternalBESS.g:1129:7: lv_capacityKWh_12_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getCapacityKWhEDoubleParserRuleCall_2_1_6_0());
                    						
                    pushFollow(FOLLOW_12);
                    lv_capacityKWh_12_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"capacityKWh",
                    								lv_capacityKWh_12_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_13=(Token)match(input,19,FOLLOW_11); 

                    					newLeafNode(otherlv_13, grammarAccess.getBatteryRackAccess().getMinVoltageKeyword_2_1_7());
                    				
                    // InternalBESS.g:1150:5: ( (lv_minVoltage_14_0= ruleEDouble ) )
                    // InternalBESS.g:1151:6: (lv_minVoltage_14_0= ruleEDouble )
                    {
                    // InternalBESS.g:1151:6: (lv_minVoltage_14_0= ruleEDouble )
                    // InternalBESS.g:1152:7: lv_minVoltage_14_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getMinVoltageEDoubleParserRuleCall_2_1_8_0());
                    						
                    pushFollow(FOLLOW_13);
                    lv_minVoltage_14_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"minVoltage",
                    								lv_minVoltage_14_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_15=(Token)match(input,20,FOLLOW_14); 

                    					newLeafNode(otherlv_15, grammarAccess.getBatteryRackAccess().getChemistryKeyword_2_1_9());
                    				
                    // InternalBESS.g:1173:5: ( (lv_chemistry_16_0= ruleBatteryChemistry ) )
                    // InternalBESS.g:1174:6: (lv_chemistry_16_0= ruleBatteryChemistry )
                    {
                    // InternalBESS.g:1174:6: (lv_chemistry_16_0= ruleBatteryChemistry )
                    // InternalBESS.g:1175:7: lv_chemistry_16_0= ruleBatteryChemistry
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getChemistryBatteryChemistryEnumRuleCall_2_1_10_0());
                    						
                    pushFollow(FOLLOW_15);
                    lv_chemistry_16_0=ruleBatteryChemistry();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"chemistry",
                    								lv_chemistry_16_0,
                    								"org.example.bess.dsl.BESS.BatteryChemistry");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_17=(Token)match(input,21,FOLLOW_11); 

                    					newLeafNode(otherlv_17, grammarAccess.getBatteryRackAccess().getMaxVoltageKeyword_2_1_11());
                    				
                    // InternalBESS.g:1196:5: ( (lv_maxVoltage_18_0= ruleEDouble ) )
                    // InternalBESS.g:1197:6: (lv_maxVoltage_18_0= ruleEDouble )
                    {
                    // InternalBESS.g:1197:6: (lv_maxVoltage_18_0= ruleEDouble )
                    // InternalBESS.g:1198:7: lv_maxVoltage_18_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getMaxVoltageEDoubleParserRuleCall_2_1_12_0());
                    						
                    pushFollow(FOLLOW_25);
                    lv_maxVoltage_18_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBatteryRackRule());
                    							}
                    							set(
                    								current,
                    								"maxVoltage",
                    								lv_maxVoltage_18_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_19=(Token)match(input,33,FOLLOW_8); 

                    					newLeafNode(otherlv_19, grammarAccess.getBatteryRackAccess().getBmsKeyword_2_1_13());
                    				
                    // InternalBESS.g:1219:5: ( ( ruleEString ) )
                    // InternalBESS.g:1220:6: ( ruleEString )
                    {
                    // InternalBESS.g:1220:6: ( ruleEString )
                    // InternalBESS.g:1221:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getBatteryRackRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getBatteryRackAccess().getBmsBMSCrossReference_2_1_14_0());
                    						
                    pushFollow(FOLLOW_16);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_21=(Token)match(input,13,FOLLOW_2); 

                    					newLeafNode(otherlv_21, grammarAccess.getBatteryRackAccess().getRightCurlyBracketKeyword_2_1_15());
                    				

                    }


                    }
                    break;

            }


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
    // $ANTLR end "ruleBatteryRack"


    // $ANTLR start "entryRuleBMS"
    // InternalBESS.g:1245:1: entryRuleBMS returns [EObject current=null] : iv_ruleBMS= ruleBMS EOF ;
    public final EObject entryRuleBMS() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBMS = null;


        try {
            // InternalBESS.g:1245:44: (iv_ruleBMS= ruleBMS EOF )
            // InternalBESS.g:1246:2: iv_ruleBMS= ruleBMS EOF
            {
             newCompositeNode(grammarAccess.getBMSRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBMS=ruleBMS();

            state._fsp--;

             current =iv_ruleBMS; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleBMS"


    // $ANTLR start "ruleBMS"
    // InternalBESS.g:1252:1: ruleBMS returns [EObject current=null] : (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) ) ) ;
    public final EObject ruleBMS() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_manufacturer_6_0 = null;

        AntlrDatatypeRuleToken lv_model_8_0 = null;

        AntlrDatatypeRuleToken lv_protocol_10_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:1258:2: ( (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) ) ) )
            // InternalBESS.g:1259:2: (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) ) )
            {
            // InternalBESS.g:1259:2: (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) ) )
            // InternalBESS.g:1260:3: otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) )
            {
            otherlv_0=(Token)match(input,33,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBMSAccess().getBmsKeyword_0());
            		
            // InternalBESS.g:1264:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:1265:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:1265:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:1266:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(lv_id_1_0, grammarAccess.getBMSAccess().getIdIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBMSRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalBESS.g:1282:3: ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' ) )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==32) ) {
                alt7=1;
            }
            else if ( (LA7_0==12) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalBESS.g:1283:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    {
                    // InternalBESS.g:1283:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    // InternalBESS.g:1284:5: otherlv_2= 'type' ( ( ruleEString ) )
                    {
                    otherlv_2=(Token)match(input,32,FOLLOW_8); 

                    					newLeafNode(otherlv_2, grammarAccess.getBMSAccess().getTypeKeyword_2_0_0());
                    				
                    // InternalBESS.g:1288:5: ( ( ruleEString ) )
                    // InternalBESS.g:1289:6: ( ruleEString )
                    {
                    // InternalBESS.g:1289:6: ( ruleEString )
                    // InternalBESS.g:1290:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getBMSRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getBMSAccess().getTypeBMSTypeCrossReference_2_0_1_0());
                    						
                    pushFollow(FOLLOW_2);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1306:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' )
                    {
                    // InternalBESS.g:1306:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}' )
                    // InternalBESS.g:1307:5: otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'protocol' ( (lv_protocol_10_0= ruleEString ) ) otherlv_11= '}'
                    {
                    otherlv_4=(Token)match(input,12,FOLLOW_7); 

                    					newLeafNode(otherlv_4, grammarAccess.getBMSAccess().getLeftCurlyBracketKeyword_2_1_0());
                    				
                    otherlv_5=(Token)match(input,16,FOLLOW_8); 

                    					newLeafNode(otherlv_5, grammarAccess.getBMSAccess().getManufacturerKeyword_2_1_1());
                    				
                    // InternalBESS.g:1315:5: ( (lv_manufacturer_6_0= ruleEString ) )
                    // InternalBESS.g:1316:6: (lv_manufacturer_6_0= ruleEString )
                    {
                    // InternalBESS.g:1316:6: (lv_manufacturer_6_0= ruleEString )
                    // InternalBESS.g:1317:7: lv_manufacturer_6_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getBMSAccess().getManufacturerEStringParserRuleCall_2_1_2_0());
                    						
                    pushFollow(FOLLOW_9);
                    lv_manufacturer_6_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBMSRule());
                    							}
                    							set(
                    								current,
                    								"manufacturer",
                    								lv_manufacturer_6_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_7=(Token)match(input,17,FOLLOW_8); 

                    					newLeafNode(otherlv_7, grammarAccess.getBMSAccess().getModelKeyword_2_1_3());
                    				
                    // InternalBESS.g:1338:5: ( (lv_model_8_0= ruleEString ) )
                    // InternalBESS.g:1339:6: (lv_model_8_0= ruleEString )
                    {
                    // InternalBESS.g:1339:6: (lv_model_8_0= ruleEString )
                    // InternalBESS.g:1340:7: lv_model_8_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getBMSAccess().getModelEStringParserRuleCall_2_1_4_0());
                    						
                    pushFollow(FOLLOW_17);
                    lv_model_8_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBMSRule());
                    							}
                    							set(
                    								current,
                    								"model",
                    								lv_model_8_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_9=(Token)match(input,23,FOLLOW_8); 

                    					newLeafNode(otherlv_9, grammarAccess.getBMSAccess().getProtocolKeyword_2_1_5());
                    				
                    // InternalBESS.g:1361:5: ( (lv_protocol_10_0= ruleEString ) )
                    // InternalBESS.g:1362:6: (lv_protocol_10_0= ruleEString )
                    {
                    // InternalBESS.g:1362:6: (lv_protocol_10_0= ruleEString )
                    // InternalBESS.g:1363:7: lv_protocol_10_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getBMSAccess().getProtocolEStringParserRuleCall_2_1_6_0());
                    						
                    pushFollow(FOLLOW_16);
                    lv_protocol_10_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getBMSRule());
                    							}
                    							set(
                    								current,
                    								"protocol",
                    								lv_protocol_10_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_11=(Token)match(input,13,FOLLOW_2); 

                    					newLeafNode(otherlv_11, grammarAccess.getBMSAccess().getRightCurlyBracketKeyword_2_1_7());
                    				

                    }


                    }
                    break;

            }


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
    // $ANTLR end "ruleBMS"


    // $ANTLR start "entryRuleInverter"
    // InternalBESS.g:1390:1: entryRuleInverter returns [EObject current=null] : iv_ruleInverter= ruleInverter EOF ;
    public final EObject entryRuleInverter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleInverter = null;


        try {
            // InternalBESS.g:1390:49: (iv_ruleInverter= ruleInverter EOF )
            // InternalBESS.g:1391:2: iv_ruleInverter= ruleInverter EOF
            {
             newCompositeNode(grammarAccess.getInverterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleInverter=ruleInverter();

            state._fsp--;

             current =iv_ruleInverter; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleInverter"


    // $ANTLR start "ruleInverter"
    // InternalBESS.g:1397:1: ruleInverter returns [EObject current=null] : (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) ) ) ;
    public final EObject ruleInverter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        AntlrDatatypeRuleToken lv_manufacturer_6_0 = null;

        AntlrDatatypeRuleToken lv_model_8_0 = null;

        AntlrDatatypeRuleToken lv_ratedPowerKW_10_0 = null;

        AntlrDatatypeRuleToken lv_minDCVoltage_12_0 = null;

        AntlrDatatypeRuleToken lv_maxDCVoltage_14_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:1403:2: ( (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) ) ) )
            // InternalBESS.g:1404:2: (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) ) )
            {
            // InternalBESS.g:1404:2: (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) ) )
            // InternalBESS.g:1405:3: otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) )
            {
            otherlv_0=(Token)match(input,34,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getInverterAccess().getInverterKeyword_0());
            		
            // InternalBESS.g:1409:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:1410:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:1410:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:1411:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(lv_id_1_0, grammarAccess.getInverterAccess().getIdIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getInverterRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalBESS.g:1427:3: ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' ) )
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==32) ) {
                alt8=1;
            }
            else if ( (LA8_0==12) ) {
                alt8=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }
            switch (alt8) {
                case 1 :
                    // InternalBESS.g:1428:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    {
                    // InternalBESS.g:1428:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    // InternalBESS.g:1429:5: otherlv_2= 'type' ( ( ruleEString ) )
                    {
                    otherlv_2=(Token)match(input,32,FOLLOW_8); 

                    					newLeafNode(otherlv_2, grammarAccess.getInverterAccess().getTypeKeyword_2_0_0());
                    				
                    // InternalBESS.g:1433:5: ( ( ruleEString ) )
                    // InternalBESS.g:1434:6: ( ruleEString )
                    {
                    // InternalBESS.g:1434:6: ( ruleEString )
                    // InternalBESS.g:1435:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getInverterRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getInverterAccess().getTypeInverterTypeCrossReference_2_0_1_0());
                    						
                    pushFollow(FOLLOW_2);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1451:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' )
                    {
                    // InternalBESS.g:1451:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}' )
                    // InternalBESS.g:1452:5: otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'ratedPowerKW' ( (lv_ratedPowerKW_10_0= ruleEDouble ) ) otherlv_11= 'minDCVoltage' ( (lv_minDCVoltage_12_0= ruleEDouble ) ) otherlv_13= 'maxDCVoltage' ( (lv_maxDCVoltage_14_0= ruleEDouble ) ) otherlv_15= '}'
                    {
                    otherlv_4=(Token)match(input,12,FOLLOW_7); 

                    					newLeafNode(otherlv_4, grammarAccess.getInverterAccess().getLeftCurlyBracketKeyword_2_1_0());
                    				
                    otherlv_5=(Token)match(input,16,FOLLOW_8); 

                    					newLeafNode(otherlv_5, grammarAccess.getInverterAccess().getManufacturerKeyword_2_1_1());
                    				
                    // InternalBESS.g:1460:5: ( (lv_manufacturer_6_0= ruleEString ) )
                    // InternalBESS.g:1461:6: (lv_manufacturer_6_0= ruleEString )
                    {
                    // InternalBESS.g:1461:6: (lv_manufacturer_6_0= ruleEString )
                    // InternalBESS.g:1462:7: lv_manufacturer_6_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getInverterAccess().getManufacturerEStringParserRuleCall_2_1_2_0());
                    						
                    pushFollow(FOLLOW_9);
                    lv_manufacturer_6_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getInverterRule());
                    							}
                    							set(
                    								current,
                    								"manufacturer",
                    								lv_manufacturer_6_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_7=(Token)match(input,17,FOLLOW_8); 

                    					newLeafNode(otherlv_7, grammarAccess.getInverterAccess().getModelKeyword_2_1_3());
                    				
                    // InternalBESS.g:1483:5: ( (lv_model_8_0= ruleEString ) )
                    // InternalBESS.g:1484:6: (lv_model_8_0= ruleEString )
                    {
                    // InternalBESS.g:1484:6: (lv_model_8_0= ruleEString )
                    // InternalBESS.g:1485:7: lv_model_8_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getInverterAccess().getModelEStringParserRuleCall_2_1_4_0());
                    						
                    pushFollow(FOLLOW_18);
                    lv_model_8_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getInverterRule());
                    							}
                    							set(
                    								current,
                    								"model",
                    								lv_model_8_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_9=(Token)match(input,25,FOLLOW_11); 

                    					newLeafNode(otherlv_9, grammarAccess.getInverterAccess().getRatedPowerKWKeyword_2_1_5());
                    				
                    // InternalBESS.g:1506:5: ( (lv_ratedPowerKW_10_0= ruleEDouble ) )
                    // InternalBESS.g:1507:6: (lv_ratedPowerKW_10_0= ruleEDouble )
                    {
                    // InternalBESS.g:1507:6: (lv_ratedPowerKW_10_0= ruleEDouble )
                    // InternalBESS.g:1508:7: lv_ratedPowerKW_10_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getInverterAccess().getRatedPowerKWEDoubleParserRuleCall_2_1_6_0());
                    						
                    pushFollow(FOLLOW_19);
                    lv_ratedPowerKW_10_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getInverterRule());
                    							}
                    							set(
                    								current,
                    								"ratedPowerKW",
                    								lv_ratedPowerKW_10_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_11=(Token)match(input,26,FOLLOW_11); 

                    					newLeafNode(otherlv_11, grammarAccess.getInverterAccess().getMinDCVoltageKeyword_2_1_7());
                    				
                    // InternalBESS.g:1529:5: ( (lv_minDCVoltage_12_0= ruleEDouble ) )
                    // InternalBESS.g:1530:6: (lv_minDCVoltage_12_0= ruleEDouble )
                    {
                    // InternalBESS.g:1530:6: (lv_minDCVoltage_12_0= ruleEDouble )
                    // InternalBESS.g:1531:7: lv_minDCVoltage_12_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getInverterAccess().getMinDCVoltageEDoubleParserRuleCall_2_1_8_0());
                    						
                    pushFollow(FOLLOW_20);
                    lv_minDCVoltage_12_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getInverterRule());
                    							}
                    							set(
                    								current,
                    								"minDCVoltage",
                    								lv_minDCVoltage_12_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_13=(Token)match(input,27,FOLLOW_11); 

                    					newLeafNode(otherlv_13, grammarAccess.getInverterAccess().getMaxDCVoltageKeyword_2_1_9());
                    				
                    // InternalBESS.g:1552:5: ( (lv_maxDCVoltage_14_0= ruleEDouble ) )
                    // InternalBESS.g:1553:6: (lv_maxDCVoltage_14_0= ruleEDouble )
                    {
                    // InternalBESS.g:1553:6: (lv_maxDCVoltage_14_0= ruleEDouble )
                    // InternalBESS.g:1554:7: lv_maxDCVoltage_14_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getInverterAccess().getMaxDCVoltageEDoubleParserRuleCall_2_1_10_0());
                    						
                    pushFollow(FOLLOW_16);
                    lv_maxDCVoltage_14_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getInverterRule());
                    							}
                    							set(
                    								current,
                    								"maxDCVoltage",
                    								lv_maxDCVoltage_14_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_15=(Token)match(input,13,FOLLOW_2); 

                    					newLeafNode(otherlv_15, grammarAccess.getInverterAccess().getRightCurlyBracketKeyword_2_1_11());
                    				

                    }


                    }
                    break;

            }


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
    // $ANTLR end "ruleInverter"


    // $ANTLR start "entryRuleHVAC"
    // InternalBESS.g:1581:1: entryRuleHVAC returns [EObject current=null] : iv_ruleHVAC= ruleHVAC EOF ;
    public final EObject entryRuleHVAC() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHVAC = null;


        try {
            // InternalBESS.g:1581:45: (iv_ruleHVAC= ruleHVAC EOF )
            // InternalBESS.g:1582:2: iv_ruleHVAC= ruleHVAC EOF
            {
             newCompositeNode(grammarAccess.getHVACRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHVAC=ruleHVAC();

            state._fsp--;

             current =iv_ruleHVAC; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleHVAC"


    // $ANTLR start "ruleHVAC"
    // InternalBESS.g:1588:1: ruleHVAC returns [EObject current=null] : (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) ) ) ;
    public final EObject ruleHVAC() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        AntlrDatatypeRuleToken lv_manufacturer_6_0 = null;

        AntlrDatatypeRuleToken lv_model_8_0 = null;

        AntlrDatatypeRuleToken lv_coolingCapacityKW_10_0 = null;

        Enumerator lv_coolingType_12_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:1594:2: ( (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) ) ) )
            // InternalBESS.g:1595:2: (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) ) )
            {
            // InternalBESS.g:1595:2: (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) ) )
            // InternalBESS.g:1596:3: otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) )
            {
            otherlv_0=(Token)match(input,35,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getHVACAccess().getHvacKeyword_0());
            		
            // InternalBESS.g:1600:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:1601:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:1601:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:1602:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(lv_id_1_0, grammarAccess.getHVACAccess().getIdIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getHVACRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalBESS.g:1618:3: ( (otherlv_2= 'type' ( ( ruleEString ) ) ) | (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' ) )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==32) ) {
                alt9=1;
            }
            else if ( (LA9_0==12) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalBESS.g:1619:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    {
                    // InternalBESS.g:1619:4: (otherlv_2= 'type' ( ( ruleEString ) ) )
                    // InternalBESS.g:1620:5: otherlv_2= 'type' ( ( ruleEString ) )
                    {
                    otherlv_2=(Token)match(input,32,FOLLOW_8); 

                    					newLeafNode(otherlv_2, grammarAccess.getHVACAccess().getTypeKeyword_2_0_0());
                    				
                    // InternalBESS.g:1624:5: ( ( ruleEString ) )
                    // InternalBESS.g:1625:6: ( ruleEString )
                    {
                    // InternalBESS.g:1625:6: ( ruleEString )
                    // InternalBESS.g:1626:7: ruleEString
                    {

                    							if (current==null) {
                    								current = createModelElement(grammarAccess.getHVACRule());
                    							}
                    						

                    							newCompositeNode(grammarAccess.getHVACAccess().getTypeHVACTypeCrossReference_2_0_1_0());
                    						
                    pushFollow(FOLLOW_2);
                    ruleEString();

                    state._fsp--;


                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1642:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' )
                    {
                    // InternalBESS.g:1642:4: (otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}' )
                    // InternalBESS.g:1643:5: otherlv_4= '{' otherlv_5= 'manufacturer' ( (lv_manufacturer_6_0= ruleEString ) ) otherlv_7= 'model' ( (lv_model_8_0= ruleEString ) ) otherlv_9= 'coolingCapacityKW' ( (lv_coolingCapacityKW_10_0= ruleEDouble ) ) otherlv_11= 'coolingType' ( (lv_coolingType_12_0= ruleCoolingType ) ) otherlv_13= '}'
                    {
                    otherlv_4=(Token)match(input,12,FOLLOW_7); 

                    					newLeafNode(otherlv_4, grammarAccess.getHVACAccess().getLeftCurlyBracketKeyword_2_1_0());
                    				
                    otherlv_5=(Token)match(input,16,FOLLOW_8); 

                    					newLeafNode(otherlv_5, grammarAccess.getHVACAccess().getManufacturerKeyword_2_1_1());
                    				
                    // InternalBESS.g:1651:5: ( (lv_manufacturer_6_0= ruleEString ) )
                    // InternalBESS.g:1652:6: (lv_manufacturer_6_0= ruleEString )
                    {
                    // InternalBESS.g:1652:6: (lv_manufacturer_6_0= ruleEString )
                    // InternalBESS.g:1653:7: lv_manufacturer_6_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getHVACAccess().getManufacturerEStringParserRuleCall_2_1_2_0());
                    						
                    pushFollow(FOLLOW_9);
                    lv_manufacturer_6_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getHVACRule());
                    							}
                    							set(
                    								current,
                    								"manufacturer",
                    								lv_manufacturer_6_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_7=(Token)match(input,17,FOLLOW_8); 

                    					newLeafNode(otherlv_7, grammarAccess.getHVACAccess().getModelKeyword_2_1_3());
                    				
                    // InternalBESS.g:1674:5: ( (lv_model_8_0= ruleEString ) )
                    // InternalBESS.g:1675:6: (lv_model_8_0= ruleEString )
                    {
                    // InternalBESS.g:1675:6: (lv_model_8_0= ruleEString )
                    // InternalBESS.g:1676:7: lv_model_8_0= ruleEString
                    {

                    							newCompositeNode(grammarAccess.getHVACAccess().getModelEStringParserRuleCall_2_1_4_0());
                    						
                    pushFollow(FOLLOW_21);
                    lv_model_8_0=ruleEString();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getHVACRule());
                    							}
                    							set(
                    								current,
                    								"model",
                    								lv_model_8_0,
                    								"org.example.bess.dsl.BESS.EString");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_9=(Token)match(input,29,FOLLOW_11); 

                    					newLeafNode(otherlv_9, grammarAccess.getHVACAccess().getCoolingCapacityKWKeyword_2_1_5());
                    				
                    // InternalBESS.g:1697:5: ( (lv_coolingCapacityKW_10_0= ruleEDouble ) )
                    // InternalBESS.g:1698:6: (lv_coolingCapacityKW_10_0= ruleEDouble )
                    {
                    // InternalBESS.g:1698:6: (lv_coolingCapacityKW_10_0= ruleEDouble )
                    // InternalBESS.g:1699:7: lv_coolingCapacityKW_10_0= ruleEDouble
                    {

                    							newCompositeNode(grammarAccess.getHVACAccess().getCoolingCapacityKWEDoubleParserRuleCall_2_1_6_0());
                    						
                    pushFollow(FOLLOW_22);
                    lv_coolingCapacityKW_10_0=ruleEDouble();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getHVACRule());
                    							}
                    							set(
                    								current,
                    								"coolingCapacityKW",
                    								lv_coolingCapacityKW_10_0,
                    								"org.example.bess.dsl.BESS.EDouble");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_11=(Token)match(input,30,FOLLOW_23); 

                    					newLeafNode(otherlv_11, grammarAccess.getHVACAccess().getCoolingTypeKeyword_2_1_7());
                    				
                    // InternalBESS.g:1720:5: ( (lv_coolingType_12_0= ruleCoolingType ) )
                    // InternalBESS.g:1721:6: (lv_coolingType_12_0= ruleCoolingType )
                    {
                    // InternalBESS.g:1721:6: (lv_coolingType_12_0= ruleCoolingType )
                    // InternalBESS.g:1722:7: lv_coolingType_12_0= ruleCoolingType
                    {

                    							newCompositeNode(grammarAccess.getHVACAccess().getCoolingTypeCoolingTypeEnumRuleCall_2_1_8_0());
                    						
                    pushFollow(FOLLOW_16);
                    lv_coolingType_12_0=ruleCoolingType();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getHVACRule());
                    							}
                    							set(
                    								current,
                    								"coolingType",
                    								lv_coolingType_12_0,
                    								"org.example.bess.dsl.BESS.CoolingType");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_13=(Token)match(input,13,FOLLOW_2); 

                    					newLeafNode(otherlv_13, grammarAccess.getHVACAccess().getRightCurlyBracketKeyword_2_1_9());
                    				

                    }


                    }
                    break;

            }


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
    // $ANTLR end "ruleHVAC"


    // $ANTLR start "entryRuleConnection"
    // InternalBESS.g:1749:1: entryRuleConnection returns [EObject current=null] : iv_ruleConnection= ruleConnection EOF ;
    public final EObject entryRuleConnection() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConnection = null;


        try {
            // InternalBESS.g:1749:51: (iv_ruleConnection= ruleConnection EOF )
            // InternalBESS.g:1750:2: iv_ruleConnection= ruleConnection EOF
            {
             newCompositeNode(grammarAccess.getConnectionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConnection=ruleConnection();

            state._fsp--;

             current =iv_ruleConnection; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleConnection"


    // $ANTLR start "ruleConnection"
    // InternalBESS.g:1756:1: ruleConnection returns [EObject current=null] : (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' ) ;
    public final EObject ruleConnection() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Enumerator lv_connectionType_4_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:1762:2: ( (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' ) )
            // InternalBESS.g:1763:2: (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' )
            {
            // InternalBESS.g:1763:2: (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' )
            // InternalBESS.g:1764:3: otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getConnectionAccess().getConnectionKeyword_0());
            		
            // InternalBESS.g:1768:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:1769:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:1769:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:1770:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_id_1_0, grammarAccess.getConnectionAccess().getIdIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConnectionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_26); 

            			newLeafNode(otherlv_2, grammarAccess.getConnectionAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,37,FOLLOW_27); 

            			newLeafNode(otherlv_3, grammarAccess.getConnectionAccess().getConnectionTypeKeyword_3());
            		
            // InternalBESS.g:1794:3: ( (lv_connectionType_4_0= ruleConnectionType ) )
            // InternalBESS.g:1795:4: (lv_connectionType_4_0= ruleConnectionType )
            {
            // InternalBESS.g:1795:4: (lv_connectionType_4_0= ruleConnectionType )
            // InternalBESS.g:1796:5: lv_connectionType_4_0= ruleConnectionType
            {

            					newCompositeNode(grammarAccess.getConnectionAccess().getConnectionTypeConnectionTypeEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_28);
            lv_connectionType_4_0=ruleConnectionType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConnectionRule());
            					}
            					set(
            						current,
            						"connectionType",
            						lv_connectionType_4_0,
            						"org.example.bess.dsl.BESS.ConnectionType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,38,FOLLOW_8); 

            			newLeafNode(otherlv_5, grammarAccess.getConnectionAccess().getSourceKeyword_5());
            		
            // InternalBESS.g:1817:3: ( ( ruleEString ) )
            // InternalBESS.g:1818:4: ( ruleEString )
            {
            // InternalBESS.g:1818:4: ( ruleEString )
            // InternalBESS.g:1819:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConnectionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getConnectionAccess().getSourceEquipmentCrossReference_6_0());
            				
            pushFollow(FOLLOW_29);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,39,FOLLOW_8); 

            			newLeafNode(otherlv_7, grammarAccess.getConnectionAccess().getTargetKeyword_7());
            		
            // InternalBESS.g:1837:3: ( ( ruleEString ) )
            // InternalBESS.g:1838:4: ( ruleEString )
            {
            // InternalBESS.g:1838:4: ( ruleEString )
            // InternalBESS.g:1839:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConnectionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getConnectionAccess().getTargetEquipmentCrossReference_8_0());
            				
            pushFollow(FOLLOW_16);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getConnectionAccess().getRightCurlyBracketKeyword_9());
            		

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
    // $ANTLR end "ruleConnection"


    // $ANTLR start "entryRuleEString"
    // InternalBESS.g:1861:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalBESS.g:1861:47: (iv_ruleEString= ruleEString EOF )
            // InternalBESS.g:1862:2: iv_ruleEString= ruleEString EOF
            {
             newCompositeNode(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;

             current =iv_ruleEString.getText(); 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalBESS.g:1868:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalBESS.g:1874:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalBESS.g:1875:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalBESS.g:1875:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==RULE_STRING) ) {
                alt10=1;
            }
            else if ( (LA10_0==RULE_ID) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalBESS.g:1876:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalBESS.g:1884:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                    		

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
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleEDouble"
    // InternalBESS.g:1895:1: entryRuleEDouble returns [String current=null] : iv_ruleEDouble= ruleEDouble EOF ;
    public final String entryRuleEDouble() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEDouble = null;


        try {
            // InternalBESS.g:1895:47: (iv_ruleEDouble= ruleEDouble EOF )
            // InternalBESS.g:1896:2: iv_ruleEDouble= ruleEDouble EOF
            {
             newCompositeNode(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEDouble=ruleEDouble();

            state._fsp--;

             current =iv_ruleEDouble.getText(); 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalBESS.g:1902:1: ruleEDouble returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleEDouble() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;
        Token this_INT_7=null;


        	enterRule();

        try {
            // InternalBESS.g:1908:2: ( ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? ) )
            // InternalBESS.g:1909:2: ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? )
            {
            // InternalBESS.g:1909:2: ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? )
            // InternalBESS.g:1910:3: (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )?
            {
            // InternalBESS.g:1910:3: (kw= '-' )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==40) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalBESS.g:1911:4: kw= '-'
                    {
                    kw=(Token)match(input,40,FOLLOW_30); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            // InternalBESS.g:1917:3: (this_INT_1= RULE_INT )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==RULE_INT) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalBESS.g:1918:4: this_INT_1= RULE_INT
                    {
                    this_INT_1=(Token)match(input,RULE_INT,FOLLOW_31); 

                    				current.merge(this_INT_1);
                    			

                    				newLeafNode(this_INT_1, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1());
                    			

                    }
                    break;

            }

            kw=(Token)match(input,41,FOLLOW_32); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getEDoubleAccess().getFullStopKeyword_2());
            		
            this_INT_3=(Token)match(input,RULE_INT,FOLLOW_33); 

            			current.merge(this_INT_3);
            		

            			newLeafNode(this_INT_3, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_3());
            		
            // InternalBESS.g:1938:3: ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( ((LA15_0>=42 && LA15_0<=43)) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalBESS.g:1939:4: (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT
                    {
                    // InternalBESS.g:1939:4: (kw= 'E' | kw= 'e' )
                    int alt13=2;
                    int LA13_0 = input.LA(1);

                    if ( (LA13_0==42) ) {
                        alt13=1;
                    }
                    else if ( (LA13_0==43) ) {
                        alt13=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 13, 0, input);

                        throw nvae;
                    }
                    switch (alt13) {
                        case 1 :
                            // InternalBESS.g:1940:5: kw= 'E'
                            {
                            kw=(Token)match(input,42,FOLLOW_34); 

                            					current.merge(kw);
                            					newLeafNode(kw, grammarAccess.getEDoubleAccess().getEKeyword_4_0_0());
                            				

                            }
                            break;
                        case 2 :
                            // InternalBESS.g:1946:5: kw= 'e'
                            {
                            kw=(Token)match(input,43,FOLLOW_34); 

                            					current.merge(kw);
                            					newLeafNode(kw, grammarAccess.getEDoubleAccess().getEKeyword_4_0_1());
                            				

                            }
                            break;

                    }

                    // InternalBESS.g:1952:4: (kw= '-' )?
                    int alt14=2;
                    int LA14_0 = input.LA(1);

                    if ( (LA14_0==40) ) {
                        alt14=1;
                    }
                    switch (alt14) {
                        case 1 :
                            // InternalBESS.g:1953:5: kw= '-'
                            {
                            kw=(Token)match(input,40,FOLLOW_32); 

                            					current.merge(kw);
                            					newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_4_1());
                            				

                            }
                            break;

                    }

                    this_INT_7=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_7);
                    			

                    				newLeafNode(this_INT_7, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_4_2());
                    			

                    }
                    break;

            }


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
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleBatteryChemistry"
    // InternalBESS.g:1971:1: ruleBatteryChemistry returns [Enumerator current=null] : ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) ) ;
    public final Enumerator ruleBatteryChemistry() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalBESS.g:1977:2: ( ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) ) )
            // InternalBESS.g:1978:2: ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) )
            {
            // InternalBESS.g:1978:2: ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==44) ) {
                alt16=1;
            }
            else if ( (LA16_0==45) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalBESS.g:1979:3: (enumLiteral_0= 'LFP' )
                    {
                    // InternalBESS.g:1979:3: (enumLiteral_0= 'LFP' )
                    // InternalBESS.g:1980:4: enumLiteral_0= 'LFP'
                    {
                    enumLiteral_0=(Token)match(input,44,FOLLOW_2); 

                    				current = grammarAccess.getBatteryChemistryAccess().getLFPEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getBatteryChemistryAccess().getLFPEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1987:3: (enumLiteral_1= 'NMC' )
                    {
                    // InternalBESS.g:1987:3: (enumLiteral_1= 'NMC' )
                    // InternalBESS.g:1988:4: enumLiteral_1= 'NMC'
                    {
                    enumLiteral_1=(Token)match(input,45,FOLLOW_2); 

                    				current = grammarAccess.getBatteryChemistryAccess().getNMCEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getBatteryChemistryAccess().getNMCEnumLiteralDeclaration_1());
                    			

                    }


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
    // $ANTLR end "ruleBatteryChemistry"


    // $ANTLR start "ruleCoolingType"
    // InternalBESS.g:1998:1: ruleCoolingType returns [Enumerator current=null] : ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) ) ;
    public final Enumerator ruleCoolingType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalBESS.g:2004:2: ( ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) ) )
            // InternalBESS.g:2005:2: ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) )
            {
            // InternalBESS.g:2005:2: ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==46) ) {
                alt17=1;
            }
            else if ( (LA17_0==47) ) {
                alt17=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // InternalBESS.g:2006:3: (enumLiteral_0= 'AIR' )
                    {
                    // InternalBESS.g:2006:3: (enumLiteral_0= 'AIR' )
                    // InternalBESS.g:2007:4: enumLiteral_0= 'AIR'
                    {
                    enumLiteral_0=(Token)match(input,46,FOLLOW_2); 

                    				current = grammarAccess.getCoolingTypeAccess().getAIREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getCoolingTypeAccess().getAIREnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:2014:3: (enumLiteral_1= 'LIQUID' )
                    {
                    // InternalBESS.g:2014:3: (enumLiteral_1= 'LIQUID' )
                    // InternalBESS.g:2015:4: enumLiteral_1= 'LIQUID'
                    {
                    enumLiteral_1=(Token)match(input,47,FOLLOW_2); 

                    				current = grammarAccess.getCoolingTypeAccess().getLIQUIDEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getCoolingTypeAccess().getLIQUIDEnumLiteralDeclaration_1());
                    			

                    }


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
    // $ANTLR end "ruleCoolingType"


    // $ANTLR start "ruleConnectionType"
    // InternalBESS.g:2025:1: ruleConnectionType returns [Enumerator current=null] : ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) ) ;
    public final Enumerator ruleConnectionType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalBESS.g:2031:2: ( ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) ) )
            // InternalBESS.g:2032:2: ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) )
            {
            // InternalBESS.g:2032:2: ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) )
            int alt18=4;
            switch ( input.LA(1) ) {
            case 48:
                {
                alt18=1;
                }
                break;
            case 49:
                {
                alt18=2;
                }
                break;
            case 50:
                {
                alt18=3;
                }
                break;
            case 51:
                {
                alt18=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }

            switch (alt18) {
                case 1 :
                    // InternalBESS.g:2033:3: (enumLiteral_0= 'DC' )
                    {
                    // InternalBESS.g:2033:3: (enumLiteral_0= 'DC' )
                    // InternalBESS.g:2034:4: enumLiteral_0= 'DC'
                    {
                    enumLiteral_0=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getDCEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getConnectionTypeAccess().getDCEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:2041:3: (enumLiteral_1= 'AC' )
                    {
                    // InternalBESS.g:2041:3: (enumLiteral_1= 'AC' )
                    // InternalBESS.g:2042:4: enumLiteral_1= 'AC'
                    {
                    enumLiteral_1=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getACEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getConnectionTypeAccess().getACEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalBESS.g:2049:3: (enumLiteral_2= 'COMMUNICATION' )
                    {
                    // InternalBESS.g:2049:3: (enumLiteral_2= 'COMMUNICATION' )
                    // InternalBESS.g:2050:4: enumLiteral_2= 'COMMUNICATION'
                    {
                    enumLiteral_2=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getCOMMUNICATIONEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getConnectionTypeAccess().getCOMMUNICATIONEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalBESS.g:2057:3: (enumLiteral_3= 'CONTROL' )
                    {
                    // InternalBESS.g:2057:3: (enumLiteral_3= 'CONTROL' )
                    // InternalBESS.g:2058:4: enumLiteral_3= 'CONTROL'
                    {
                    enumLiteral_3=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getCONTROLEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getConnectionTypeAccess().getCONTROLEnumLiteralDeclaration_3());
                    			

                    }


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
    // $ANTLR end "ruleConnectionType"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000001E80002000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000001140A000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000030000000040L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000300000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000C00000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000100001000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x000F000000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000020000000040L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x00000C0000000002L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000010000000040L});

}