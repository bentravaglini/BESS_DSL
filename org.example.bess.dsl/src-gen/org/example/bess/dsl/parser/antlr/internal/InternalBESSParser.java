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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'container'", "'{'", "'}'", "'connection'", "'connectionType'", "'source'", "'target'", "'batteryRack'", "'manufacturer'", "'model'", "'capacityKWh'", "'minVoltage'", "'chemistry'", "'maxVoltage'", "'bms'", "'protocol'", "'inverter'", "'ratedPowerKW'", "'minDCVoltage'", "'maxDCVoltage'", "'hvac'", "'coolingCapacityKW'", "'coolingType'", "'-'", "'.'", "'E'", "'e'", "'LFP'", "'NMC'", "'AIR'", "'LIQUID'", "'DC'", "'AC'", "'COMMUNICATION'", "'CONTROL'"
    };
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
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
    public static final int T__44=44;
    public static final int T__45=45;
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
        	return "BESSContainer";
       	}

       	@Override
       	protected BESSGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleBESSContainer"
    // InternalBESS.g:65:1: entryRuleBESSContainer returns [EObject current=null] : iv_ruleBESSContainer= ruleBESSContainer EOF ;
    public final EObject entryRuleBESSContainer() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBESSContainer = null;


        try {
            // InternalBESS.g:65:54: (iv_ruleBESSContainer= ruleBESSContainer EOF )
            // InternalBESS.g:66:2: iv_ruleBESSContainer= ruleBESSContainer EOF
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
    // InternalBESS.g:72:1: ruleBESSContainer returns [EObject current=null] : ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' ) ;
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
            // InternalBESS.g:78:2: ( ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' ) )
            // InternalBESS.g:79:2: ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' )
            {
            // InternalBESS.g:79:2: ( () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}' )
            // InternalBESS.g:80:3: () otherlv_1= 'container' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )* otherlv_6= '}'
            {
            // InternalBESS.g:80:3: ()
            // InternalBESS.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getBESSContainerAccess().getBESSContainerAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getBESSContainerAccess().getContainerKeyword_1());
            		
            // InternalBESS.g:91:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalBESS.g:92:4: (lv_name_2_0= RULE_ID )
            {
            // InternalBESS.g:92:4: (lv_name_2_0= RULE_ID )
            // InternalBESS.g:93:5: lv_name_2_0= RULE_ID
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
            		
            // InternalBESS.g:113:3: ( ( (lv_equipment_4_0= ruleEquipment ) ) | ( (lv_connections_5_0= ruleConnection ) ) )*
            loop1:
            do {
                int alt1=3;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==18||LA1_0==25||LA1_0==27||LA1_0==31) ) {
                    alt1=1;
                }
                else if ( (LA1_0==14) ) {
                    alt1=2;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalBESS.g:114:4: ( (lv_equipment_4_0= ruleEquipment ) )
            	    {
            	    // InternalBESS.g:114:4: ( (lv_equipment_4_0= ruleEquipment ) )
            	    // InternalBESS.g:115:5: (lv_equipment_4_0= ruleEquipment )
            	    {
            	    // InternalBESS.g:115:5: (lv_equipment_4_0= ruleEquipment )
            	    // InternalBESS.g:116:6: lv_equipment_4_0= ruleEquipment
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
            	    // InternalBESS.g:134:4: ( (lv_connections_5_0= ruleConnection ) )
            	    {
            	    // InternalBESS.g:134:4: ( (lv_connections_5_0= ruleConnection ) )
            	    // InternalBESS.g:135:5: (lv_connections_5_0= ruleConnection )
            	    {
            	    // InternalBESS.g:135:5: (lv_connections_5_0= ruleConnection )
            	    // InternalBESS.g:136:6: lv_connections_5_0= ruleConnection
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
            	    break loop1;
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


    // $ANTLR start "entryRuleEquipment"
    // InternalBESS.g:162:1: entryRuleEquipment returns [EObject current=null] : iv_ruleEquipment= ruleEquipment EOF ;
    public final EObject entryRuleEquipment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipment = null;


        try {
            // InternalBESS.g:162:50: (iv_ruleEquipment= ruleEquipment EOF )
            // InternalBESS.g:163:2: iv_ruleEquipment= ruleEquipment EOF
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
    // InternalBESS.g:169:1: ruleEquipment returns [EObject current=null] : (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC ) ;
    public final EObject ruleEquipment() throws RecognitionException {
        EObject current = null;

        EObject this_BatteryRack_0 = null;

        EObject this_BMS_1 = null;

        EObject this_Inverter_2 = null;

        EObject this_HVAC_3 = null;



        	enterRule();

        try {
            // InternalBESS.g:175:2: ( (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC ) )
            // InternalBESS.g:176:2: (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC )
            {
            // InternalBESS.g:176:2: (this_BatteryRack_0= ruleBatteryRack | this_BMS_1= ruleBMS | this_Inverter_2= ruleInverter | this_HVAC_3= ruleHVAC )
            int alt2=4;
            switch ( input.LA(1) ) {
            case 18:
                {
                alt2=1;
                }
                break;
            case 25:
                {
                alt2=2;
                }
                break;
            case 27:
                {
                alt2=3;
                }
                break;
            case 31:
                {
                alt2=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalBESS.g:177:3: this_BatteryRack_0= ruleBatteryRack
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
                    // InternalBESS.g:186:3: this_BMS_1= ruleBMS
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
                    // InternalBESS.g:195:3: this_Inverter_2= ruleInverter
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
                    // InternalBESS.g:204:3: this_HVAC_3= ruleHVAC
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


    // $ANTLR start "entryRuleEString"
    // InternalBESS.g:216:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalBESS.g:216:47: (iv_ruleEString= ruleEString EOF )
            // InternalBESS.g:217:2: iv_ruleEString= ruleEString EOF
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
    // InternalBESS.g:223:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalBESS.g:229:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalBESS.g:230:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalBESS.g:230:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==RULE_STRING) ) {
                alt3=1;
            }
            else if ( (LA3_0==RULE_ID) ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalBESS.g:231:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalBESS.g:239:3: this_ID_1= RULE_ID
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


    // $ANTLR start "entryRuleConnection"
    // InternalBESS.g:250:1: entryRuleConnection returns [EObject current=null] : iv_ruleConnection= ruleConnection EOF ;
    public final EObject entryRuleConnection() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConnection = null;


        try {
            // InternalBESS.g:250:51: (iv_ruleConnection= ruleConnection EOF )
            // InternalBESS.g:251:2: iv_ruleConnection= ruleConnection EOF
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
    // InternalBESS.g:257:1: ruleConnection returns [EObject current=null] : (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' ) ;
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
            // InternalBESS.g:263:2: ( (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' ) )
            // InternalBESS.g:264:2: (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' )
            {
            // InternalBESS.g:264:2: (otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}' )
            // InternalBESS.g:265:3: otherlv_0= 'connection' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'connectionType' ( (lv_connectionType_4_0= ruleConnectionType ) ) otherlv_5= 'source' ( ( ruleEString ) ) otherlv_7= 'target' ( ( ruleEString ) ) otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,14,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getConnectionAccess().getConnectionKeyword_0());
            		
            // InternalBESS.g:269:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:270:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:270:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:271:5: lv_id_1_0= RULE_ID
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

            otherlv_2=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getConnectionAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getConnectionAccess().getConnectionTypeKeyword_3());
            		
            // InternalBESS.g:295:3: ( (lv_connectionType_4_0= ruleConnectionType ) )
            // InternalBESS.g:296:4: (lv_connectionType_4_0= ruleConnectionType )
            {
            // InternalBESS.g:296:4: (lv_connectionType_4_0= ruleConnectionType )
            // InternalBESS.g:297:5: lv_connectionType_4_0= ruleConnectionType
            {

            					newCompositeNode(grammarAccess.getConnectionAccess().getConnectionTypeConnectionTypeEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_8);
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

            otherlv_5=(Token)match(input,16,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getConnectionAccess().getSourceKeyword_5());
            		
            // InternalBESS.g:318:3: ( ( ruleEString ) )
            // InternalBESS.g:319:4: ( ruleEString )
            {
            // InternalBESS.g:319:4: ( ruleEString )
            // InternalBESS.g:320:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConnectionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getConnectionAccess().getSourceEquipmentCrossReference_6_0());
            				
            pushFollow(FOLLOW_10);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,17,FOLLOW_9); 

            			newLeafNode(otherlv_7, grammarAccess.getConnectionAccess().getTargetKeyword_7());
            		
            // InternalBESS.g:338:3: ( ( ruleEString ) )
            // InternalBESS.g:339:4: ( ruleEString )
            {
            // InternalBESS.g:339:4: ( ruleEString )
            // InternalBESS.g:340:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConnectionRule());
            					}
            				

            					newCompositeNode(grammarAccess.getConnectionAccess().getTargetEquipmentCrossReference_8_0());
            				
            pushFollow(FOLLOW_11);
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


    // $ANTLR start "entryRuleBatteryRack"
    // InternalBESS.g:362:1: entryRuleBatteryRack returns [EObject current=null] : iv_ruleBatteryRack= ruleBatteryRack EOF ;
    public final EObject entryRuleBatteryRack() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBatteryRack = null;


        try {
            // InternalBESS.g:362:52: (iv_ruleBatteryRack= ruleBatteryRack EOF )
            // InternalBESS.g:363:2: iv_ruleBatteryRack= ruleBatteryRack EOF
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
    // InternalBESS.g:369:1: ruleBatteryRack returns [EObject current=null] : (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= 'bms' ( ( ruleEString ) ) otherlv_17= '}' ) ;
    public final EObject ruleBatteryRack() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_17=null;
        AntlrDatatypeRuleToken lv_manufacturer_4_0 = null;

        AntlrDatatypeRuleToken lv_model_6_0 = null;

        AntlrDatatypeRuleToken lv_capacityKWh_8_0 = null;

        AntlrDatatypeRuleToken lv_minVoltage_10_0 = null;

        Enumerator lv_chemistry_12_0 = null;

        AntlrDatatypeRuleToken lv_maxVoltage_14_0 = null;



        	enterRule();

        try {
            // InternalBESS.g:375:2: ( (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= 'bms' ( ( ruleEString ) ) otherlv_17= '}' ) )
            // InternalBESS.g:376:2: (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= 'bms' ( ( ruleEString ) ) otherlv_17= '}' )
            {
            // InternalBESS.g:376:2: (otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= 'bms' ( ( ruleEString ) ) otherlv_17= '}' )
            // InternalBESS.g:377:3: otherlv_0= 'batteryRack' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'capacityKWh' ( (lv_capacityKWh_8_0= ruleEDouble ) ) otherlv_9= 'minVoltage' ( (lv_minVoltage_10_0= ruleEDouble ) ) otherlv_11= 'chemistry' ( (lv_chemistry_12_0= ruleBatteryChemistry ) ) otherlv_13= 'maxVoltage' ( (lv_maxVoltage_14_0= ruleEDouble ) ) otherlv_15= 'bms' ( ( ruleEString ) ) otherlv_17= '}'
            {
            otherlv_0=(Token)match(input,18,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBatteryRackAccess().getBatteryRackKeyword_0());
            		
            // InternalBESS.g:381:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:382:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:382:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:383:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getBatteryRackAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,19,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getBatteryRackAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:407:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:408:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:408:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:409:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_13);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,20,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getBatteryRackAccess().getModelKeyword_5());
            		
            // InternalBESS.g:430:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:431:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:431:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:432:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_14);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,21,FOLLOW_15); 

            			newLeafNode(otherlv_7, grammarAccess.getBatteryRackAccess().getCapacityKWhKeyword_7());
            		
            // InternalBESS.g:453:3: ( (lv_capacityKWh_8_0= ruleEDouble ) )
            // InternalBESS.g:454:4: (lv_capacityKWh_8_0= ruleEDouble )
            {
            // InternalBESS.g:454:4: (lv_capacityKWh_8_0= ruleEDouble )
            // InternalBESS.g:455:5: lv_capacityKWh_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getCapacityKWhEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_16);
            lv_capacityKWh_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"capacityKWh",
            						lv_capacityKWh_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,22,FOLLOW_15); 

            			newLeafNode(otherlv_9, grammarAccess.getBatteryRackAccess().getMinVoltageKeyword_9());
            		
            // InternalBESS.g:476:3: ( (lv_minVoltage_10_0= ruleEDouble ) )
            // InternalBESS.g:477:4: (lv_minVoltage_10_0= ruleEDouble )
            {
            // InternalBESS.g:477:4: (lv_minVoltage_10_0= ruleEDouble )
            // InternalBESS.g:478:5: lv_minVoltage_10_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getMinVoltageEDoubleParserRuleCall_10_0());
            				
            pushFollow(FOLLOW_17);
            lv_minVoltage_10_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"minVoltage",
            						lv_minVoltage_10_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_11=(Token)match(input,23,FOLLOW_18); 

            			newLeafNode(otherlv_11, grammarAccess.getBatteryRackAccess().getChemistryKeyword_11());
            		
            // InternalBESS.g:499:3: ( (lv_chemistry_12_0= ruleBatteryChemistry ) )
            // InternalBESS.g:500:4: (lv_chemistry_12_0= ruleBatteryChemistry )
            {
            // InternalBESS.g:500:4: (lv_chemistry_12_0= ruleBatteryChemistry )
            // InternalBESS.g:501:5: lv_chemistry_12_0= ruleBatteryChemistry
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getChemistryBatteryChemistryEnumRuleCall_12_0());
            				
            pushFollow(FOLLOW_19);
            lv_chemistry_12_0=ruleBatteryChemistry();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"chemistry",
            						lv_chemistry_12_0,
            						"org.example.bess.dsl.BESS.BatteryChemistry");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_13=(Token)match(input,24,FOLLOW_15); 

            			newLeafNode(otherlv_13, grammarAccess.getBatteryRackAccess().getMaxVoltageKeyword_13());
            		
            // InternalBESS.g:522:3: ( (lv_maxVoltage_14_0= ruleEDouble ) )
            // InternalBESS.g:523:4: (lv_maxVoltage_14_0= ruleEDouble )
            {
            // InternalBESS.g:523:4: (lv_maxVoltage_14_0= ruleEDouble )
            // InternalBESS.g:524:5: lv_maxVoltage_14_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getMaxVoltageEDoubleParserRuleCall_14_0());
            				
            pushFollow(FOLLOW_20);
            lv_maxVoltage_14_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBatteryRackRule());
            					}
            					set(
            						current,
            						"maxVoltage",
            						lv_maxVoltage_14_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_15=(Token)match(input,25,FOLLOW_9); 

            			newLeafNode(otherlv_15, grammarAccess.getBatteryRackAccess().getBmsKeyword_15());
            		
            // InternalBESS.g:545:3: ( ( ruleEString ) )
            // InternalBESS.g:546:4: ( ruleEString )
            {
            // InternalBESS.g:546:4: ( ruleEString )
            // InternalBESS.g:547:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBatteryRackRule());
            					}
            				

            					newCompositeNode(grammarAccess.getBatteryRackAccess().getBmsBMSCrossReference_16_0());
            				
            pushFollow(FOLLOW_11);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_17=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_17, grammarAccess.getBatteryRackAccess().getRightCurlyBracketKeyword_17());
            		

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
    // InternalBESS.g:569:1: entryRuleBMS returns [EObject current=null] : iv_ruleBMS= ruleBMS EOF ;
    public final EObject entryRuleBMS() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBMS = null;


        try {
            // InternalBESS.g:569:44: (iv_ruleBMS= ruleBMS EOF )
            // InternalBESS.g:570:2: iv_ruleBMS= ruleBMS EOF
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
    // InternalBESS.g:576:1: ruleBMS returns [EObject current=null] : (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' ) ;
    public final EObject ruleBMS() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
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
            // InternalBESS.g:582:2: ( (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' ) )
            // InternalBESS.g:583:2: (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' )
            {
            // InternalBESS.g:583:2: (otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}' )
            // InternalBESS.g:584:3: otherlv_0= 'bms' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'protocol' ( (lv_protocol_8_0= ruleEString ) ) otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getBMSAccess().getBmsKeyword_0());
            		
            // InternalBESS.g:588:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:589:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:589:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:590:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getBMSAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,19,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getBMSAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:614:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:615:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:615:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:616:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_13);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,20,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getBMSAccess().getModelKeyword_5());
            		
            // InternalBESS.g:637:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:638:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:638:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:639:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_21);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,26,FOLLOW_9); 

            			newLeafNode(otherlv_7, grammarAccess.getBMSAccess().getProtocolKeyword_7());
            		
            // InternalBESS.g:660:3: ( (lv_protocol_8_0= ruleEString ) )
            // InternalBESS.g:661:4: (lv_protocol_8_0= ruleEString )
            {
            // InternalBESS.g:661:4: (lv_protocol_8_0= ruleEString )
            // InternalBESS.g:662:5: lv_protocol_8_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getBMSAccess().getProtocolEStringParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_11);
            lv_protocol_8_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBMSRule());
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

            			newLeafNode(otherlv_9, grammarAccess.getBMSAccess().getRightCurlyBracketKeyword_9());
            		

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
    // InternalBESS.g:687:1: entryRuleInverter returns [EObject current=null] : iv_ruleInverter= ruleInverter EOF ;
    public final EObject entryRuleInverter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleInverter = null;


        try {
            // InternalBESS.g:687:49: (iv_ruleInverter= ruleInverter EOF )
            // InternalBESS.g:688:2: iv_ruleInverter= ruleInverter EOF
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
    // InternalBESS.g:694:1: ruleInverter returns [EObject current=null] : (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' ) ;
    public final EObject ruleInverter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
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
            // InternalBESS.g:700:2: ( (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' ) )
            // InternalBESS.g:701:2: (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' )
            {
            // InternalBESS.g:701:2: (otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}' )
            // InternalBESS.g:702:3: otherlv_0= 'inverter' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'ratedPowerKW' ( (lv_ratedPowerKW_8_0= ruleEDouble ) ) otherlv_9= 'minDCVoltage' ( (lv_minDCVoltage_10_0= ruleEDouble ) ) otherlv_11= 'maxDCVoltage' ( (lv_maxDCVoltage_12_0= ruleEDouble ) ) otherlv_13= '}'
            {
            otherlv_0=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getInverterAccess().getInverterKeyword_0());
            		
            // InternalBESS.g:706:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:707:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:707:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:708:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getInverterAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,19,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getInverterAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:732:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:733:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:733:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:734:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getInverterAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_13);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,20,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getInverterAccess().getModelKeyword_5());
            		
            // InternalBESS.g:755:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:756:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:756:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:757:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getInverterAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_22);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,28,FOLLOW_15); 

            			newLeafNode(otherlv_7, grammarAccess.getInverterAccess().getRatedPowerKWKeyword_7());
            		
            // InternalBESS.g:778:3: ( (lv_ratedPowerKW_8_0= ruleEDouble ) )
            // InternalBESS.g:779:4: (lv_ratedPowerKW_8_0= ruleEDouble )
            {
            // InternalBESS.g:779:4: (lv_ratedPowerKW_8_0= ruleEDouble )
            // InternalBESS.g:780:5: lv_ratedPowerKW_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterAccess().getRatedPowerKWEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_23);
            lv_ratedPowerKW_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterRule());
            					}
            					set(
            						current,
            						"ratedPowerKW",
            						lv_ratedPowerKW_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,29,FOLLOW_15); 

            			newLeafNode(otherlv_9, grammarAccess.getInverterAccess().getMinDCVoltageKeyword_9());
            		
            // InternalBESS.g:801:3: ( (lv_minDCVoltage_10_0= ruleEDouble ) )
            // InternalBESS.g:802:4: (lv_minDCVoltage_10_0= ruleEDouble )
            {
            // InternalBESS.g:802:4: (lv_minDCVoltage_10_0= ruleEDouble )
            // InternalBESS.g:803:5: lv_minDCVoltage_10_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterAccess().getMinDCVoltageEDoubleParserRuleCall_10_0());
            				
            pushFollow(FOLLOW_24);
            lv_minDCVoltage_10_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterRule());
            					}
            					set(
            						current,
            						"minDCVoltage",
            						lv_minDCVoltage_10_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_11=(Token)match(input,30,FOLLOW_15); 

            			newLeafNode(otherlv_11, grammarAccess.getInverterAccess().getMaxDCVoltageKeyword_11());
            		
            // InternalBESS.g:824:3: ( (lv_maxDCVoltage_12_0= ruleEDouble ) )
            // InternalBESS.g:825:4: (lv_maxDCVoltage_12_0= ruleEDouble )
            {
            // InternalBESS.g:825:4: (lv_maxDCVoltage_12_0= ruleEDouble )
            // InternalBESS.g:826:5: lv_maxDCVoltage_12_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getInverterAccess().getMaxDCVoltageEDoubleParserRuleCall_12_0());
            				
            pushFollow(FOLLOW_11);
            lv_maxDCVoltage_12_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInverterRule());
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

            			newLeafNode(otherlv_13, grammarAccess.getInverterAccess().getRightCurlyBracketKeyword_13());
            		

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
    // InternalBESS.g:851:1: entryRuleHVAC returns [EObject current=null] : iv_ruleHVAC= ruleHVAC EOF ;
    public final EObject entryRuleHVAC() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHVAC = null;


        try {
            // InternalBESS.g:851:45: (iv_ruleHVAC= ruleHVAC EOF )
            // InternalBESS.g:852:2: iv_ruleHVAC= ruleHVAC EOF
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
    // InternalBESS.g:858:1: ruleHVAC returns [EObject current=null] : (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' ) ;
    public final EObject ruleHVAC() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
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
            // InternalBESS.g:864:2: ( (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' ) )
            // InternalBESS.g:865:2: (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' )
            {
            // InternalBESS.g:865:2: (otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}' )
            // InternalBESS.g:866:3: otherlv_0= 'hvac' ( (lv_id_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'manufacturer' ( (lv_manufacturer_4_0= ruleEString ) ) otherlv_5= 'model' ( (lv_model_6_0= ruleEString ) ) otherlv_7= 'coolingCapacityKW' ( (lv_coolingCapacityKW_8_0= ruleEDouble ) ) otherlv_9= 'coolingType' ( (lv_coolingType_10_0= ruleCoolingType ) ) otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,31,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getHVACAccess().getHvacKeyword_0());
            		
            // InternalBESS.g:870:3: ( (lv_id_1_0= RULE_ID ) )
            // InternalBESS.g:871:4: (lv_id_1_0= RULE_ID )
            {
            // InternalBESS.g:871:4: (lv_id_1_0= RULE_ID )
            // InternalBESS.g:872:5: lv_id_1_0= RULE_ID
            {
            lv_id_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getHVACAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,19,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getHVACAccess().getManufacturerKeyword_3());
            		
            // InternalBESS.g:896:3: ( (lv_manufacturer_4_0= ruleEString ) )
            // InternalBESS.g:897:4: (lv_manufacturer_4_0= ruleEString )
            {
            // InternalBESS.g:897:4: (lv_manufacturer_4_0= ruleEString )
            // InternalBESS.g:898:5: lv_manufacturer_4_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getManufacturerEStringParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_13);
            lv_manufacturer_4_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"manufacturer",
            						lv_manufacturer_4_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,20,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getHVACAccess().getModelKeyword_5());
            		
            // InternalBESS.g:919:3: ( (lv_model_6_0= ruleEString ) )
            // InternalBESS.g:920:4: (lv_model_6_0= ruleEString )
            {
            // InternalBESS.g:920:4: (lv_model_6_0= ruleEString )
            // InternalBESS.g:921:5: lv_model_6_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getModelEStringParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_25);
            lv_model_6_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"model",
            						lv_model_6_0,
            						"org.example.bess.dsl.BESS.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,32,FOLLOW_15); 

            			newLeafNode(otherlv_7, grammarAccess.getHVACAccess().getCoolingCapacityKWKeyword_7());
            		
            // InternalBESS.g:942:3: ( (lv_coolingCapacityKW_8_0= ruleEDouble ) )
            // InternalBESS.g:943:4: (lv_coolingCapacityKW_8_0= ruleEDouble )
            {
            // InternalBESS.g:943:4: (lv_coolingCapacityKW_8_0= ruleEDouble )
            // InternalBESS.g:944:5: lv_coolingCapacityKW_8_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getCoolingCapacityKWEDoubleParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_26);
            lv_coolingCapacityKW_8_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"coolingCapacityKW",
            						lv_coolingCapacityKW_8_0,
            						"org.example.bess.dsl.BESS.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,33,FOLLOW_27); 

            			newLeafNode(otherlv_9, grammarAccess.getHVACAccess().getCoolingTypeKeyword_9());
            		
            // InternalBESS.g:965:3: ( (lv_coolingType_10_0= ruleCoolingType ) )
            // InternalBESS.g:966:4: (lv_coolingType_10_0= ruleCoolingType )
            {
            // InternalBESS.g:966:4: (lv_coolingType_10_0= ruleCoolingType )
            // InternalBESS.g:967:5: lv_coolingType_10_0= ruleCoolingType
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getCoolingTypeCoolingTypeEnumRuleCall_10_0());
            				
            pushFollow(FOLLOW_11);
            lv_coolingType_10_0=ruleCoolingType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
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

            			newLeafNode(otherlv_11, grammarAccess.getHVACAccess().getRightCurlyBracketKeyword_11());
            		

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


    // $ANTLR start "entryRuleEDouble"
    // InternalBESS.g:992:1: entryRuleEDouble returns [String current=null] : iv_ruleEDouble= ruleEDouble EOF ;
    public final String entryRuleEDouble() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEDouble = null;


        try {
            // InternalBESS.g:992:47: (iv_ruleEDouble= ruleEDouble EOF )
            // InternalBESS.g:993:2: iv_ruleEDouble= ruleEDouble EOF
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
    // InternalBESS.g:999:1: ruleEDouble returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleEDouble() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;
        Token this_INT_7=null;


        	enterRule();

        try {
            // InternalBESS.g:1005:2: ( ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? ) )
            // InternalBESS.g:1006:2: ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? )
            {
            // InternalBESS.g:1006:2: ( (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )? )
            // InternalBESS.g:1007:3: (kw= '-' )? (this_INT_1= RULE_INT )? kw= '.' this_INT_3= RULE_INT ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )?
            {
            // InternalBESS.g:1007:3: (kw= '-' )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==34) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalBESS.g:1008:4: kw= '-'
                    {
                    kw=(Token)match(input,34,FOLLOW_28); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            // InternalBESS.g:1014:3: (this_INT_1= RULE_INT )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==RULE_INT) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalBESS.g:1015:4: this_INT_1= RULE_INT
                    {
                    this_INT_1=(Token)match(input,RULE_INT,FOLLOW_29); 

                    				current.merge(this_INT_1);
                    			

                    				newLeafNode(this_INT_1, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1());
                    			

                    }
                    break;

            }

            kw=(Token)match(input,35,FOLLOW_30); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getEDoubleAccess().getFullStopKeyword_2());
            		
            this_INT_3=(Token)match(input,RULE_INT,FOLLOW_31); 

            			current.merge(this_INT_3);
            		

            			newLeafNode(this_INT_3, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_3());
            		
            // InternalBESS.g:1035:3: ( (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( ((LA8_0>=36 && LA8_0<=37)) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalBESS.g:1036:4: (kw= 'E' | kw= 'e' ) (kw= '-' )? this_INT_7= RULE_INT
                    {
                    // InternalBESS.g:1036:4: (kw= 'E' | kw= 'e' )
                    int alt6=2;
                    int LA6_0 = input.LA(1);

                    if ( (LA6_0==36) ) {
                        alt6=1;
                    }
                    else if ( (LA6_0==37) ) {
                        alt6=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 6, 0, input);

                        throw nvae;
                    }
                    switch (alt6) {
                        case 1 :
                            // InternalBESS.g:1037:5: kw= 'E'
                            {
                            kw=(Token)match(input,36,FOLLOW_32); 

                            					current.merge(kw);
                            					newLeafNode(kw, grammarAccess.getEDoubleAccess().getEKeyword_4_0_0());
                            				

                            }
                            break;
                        case 2 :
                            // InternalBESS.g:1043:5: kw= 'e'
                            {
                            kw=(Token)match(input,37,FOLLOW_32); 

                            					current.merge(kw);
                            					newLeafNode(kw, grammarAccess.getEDoubleAccess().getEKeyword_4_0_1());
                            				

                            }
                            break;

                    }

                    // InternalBESS.g:1049:4: (kw= '-' )?
                    int alt7=2;
                    int LA7_0 = input.LA(1);

                    if ( (LA7_0==34) ) {
                        alt7=1;
                    }
                    switch (alt7) {
                        case 1 :
                            // InternalBESS.g:1050:5: kw= '-'
                            {
                            kw=(Token)match(input,34,FOLLOW_30); 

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
    // InternalBESS.g:1068:1: ruleBatteryChemistry returns [Enumerator current=null] : ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) ) ;
    public final Enumerator ruleBatteryChemistry() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalBESS.g:1074:2: ( ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) ) )
            // InternalBESS.g:1075:2: ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) )
            {
            // InternalBESS.g:1075:2: ( (enumLiteral_0= 'LFP' ) | (enumLiteral_1= 'NMC' ) )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==38) ) {
                alt9=1;
            }
            else if ( (LA9_0==39) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalBESS.g:1076:3: (enumLiteral_0= 'LFP' )
                    {
                    // InternalBESS.g:1076:3: (enumLiteral_0= 'LFP' )
                    // InternalBESS.g:1077:4: enumLiteral_0= 'LFP'
                    {
                    enumLiteral_0=(Token)match(input,38,FOLLOW_2); 

                    				current = grammarAccess.getBatteryChemistryAccess().getLFPEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getBatteryChemistryAccess().getLFPEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1084:3: (enumLiteral_1= 'NMC' )
                    {
                    // InternalBESS.g:1084:3: (enumLiteral_1= 'NMC' )
                    // InternalBESS.g:1085:4: enumLiteral_1= 'NMC'
                    {
                    enumLiteral_1=(Token)match(input,39,FOLLOW_2); 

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
    // InternalBESS.g:1095:1: ruleCoolingType returns [Enumerator current=null] : ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) ) ;
    public final Enumerator ruleCoolingType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalBESS.g:1101:2: ( ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) ) )
            // InternalBESS.g:1102:2: ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) )
            {
            // InternalBESS.g:1102:2: ( (enumLiteral_0= 'AIR' ) | (enumLiteral_1= 'LIQUID' ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==40) ) {
                alt10=1;
            }
            else if ( (LA10_0==41) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalBESS.g:1103:3: (enumLiteral_0= 'AIR' )
                    {
                    // InternalBESS.g:1103:3: (enumLiteral_0= 'AIR' )
                    // InternalBESS.g:1104:4: enumLiteral_0= 'AIR'
                    {
                    enumLiteral_0=(Token)match(input,40,FOLLOW_2); 

                    				current = grammarAccess.getCoolingTypeAccess().getAIREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getCoolingTypeAccess().getAIREnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1111:3: (enumLiteral_1= 'LIQUID' )
                    {
                    // InternalBESS.g:1111:3: (enumLiteral_1= 'LIQUID' )
                    // InternalBESS.g:1112:4: enumLiteral_1= 'LIQUID'
                    {
                    enumLiteral_1=(Token)match(input,41,FOLLOW_2); 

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
    // InternalBESS.g:1122:1: ruleConnectionType returns [Enumerator current=null] : ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) ) ;
    public final Enumerator ruleConnectionType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalBESS.g:1128:2: ( ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) ) )
            // InternalBESS.g:1129:2: ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) )
            {
            // InternalBESS.g:1129:2: ( (enumLiteral_0= 'DC' ) | (enumLiteral_1= 'AC' ) | (enumLiteral_2= 'COMMUNICATION' ) | (enumLiteral_3= 'CONTROL' ) )
            int alt11=4;
            switch ( input.LA(1) ) {
            case 42:
                {
                alt11=1;
                }
                break;
            case 43:
                {
                alt11=2;
                }
                break;
            case 44:
                {
                alt11=3;
                }
                break;
            case 45:
                {
                alt11=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }

            switch (alt11) {
                case 1 :
                    // InternalBESS.g:1130:3: (enumLiteral_0= 'DC' )
                    {
                    // InternalBESS.g:1130:3: (enumLiteral_0= 'DC' )
                    // InternalBESS.g:1131:4: enumLiteral_0= 'DC'
                    {
                    enumLiteral_0=(Token)match(input,42,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getDCEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getConnectionTypeAccess().getDCEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalBESS.g:1138:3: (enumLiteral_1= 'AC' )
                    {
                    // InternalBESS.g:1138:3: (enumLiteral_1= 'AC' )
                    // InternalBESS.g:1139:4: enumLiteral_1= 'AC'
                    {
                    enumLiteral_1=(Token)match(input,43,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getACEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getConnectionTypeAccess().getACEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalBESS.g:1146:3: (enumLiteral_2= 'COMMUNICATION' )
                    {
                    // InternalBESS.g:1146:3: (enumLiteral_2= 'COMMUNICATION' )
                    // InternalBESS.g:1147:4: enumLiteral_2= 'COMMUNICATION'
                    {
                    enumLiteral_2=(Token)match(input,44,FOLLOW_2); 

                    				current = grammarAccess.getConnectionTypeAccess().getCOMMUNICATIONEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getConnectionTypeAccess().getCOMMUNICATIONEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalBESS.g:1154:3: (enumLiteral_3= 'CONTROL' )
                    {
                    // InternalBESS.g:1154:3: (enumLiteral_3= 'CONTROL' )
                    // InternalBESS.g:1155:4: enumLiteral_3= 'CONTROL'
                    {
                    enumLiteral_3=(Token)match(input,45,FOLLOW_2); 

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
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x000000008A046000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x00003C0000000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000C00000040L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x000000C000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000030000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000800000040L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000003000000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000400000040L});

}