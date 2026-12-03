package eu.coresense.task.parser.antlr.internal;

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
import eu.coresense.task.services.TaskGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalTaskParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'import'", "';'", "'Meets'", "'Precedes'", "'Overlaps'", "'Starts'", "'Finishes'", "'During'", "'Equals'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int RULE_INT=6;
    public static final int RULE_ML_COMMENT=7;

    // delegates
    // delegators


        public InternalTaskParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalTaskParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalTaskParser.tokenNames; }
    public String getGrammarFileName() { return "InternalTask.g"; }



     	private TaskGrammarAccess grammarAccess;

        public InternalTaskParser(TokenStream input, TaskGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected TaskGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalTask.g:65:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalTask.g:65:46: (iv_ruleModel= ruleModel EOF )
            // InternalTask.g:66:2: iv_ruleModel= ruleModel EOF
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
    // InternalTask.g:72:1: ruleModel returns [EObject current=null] : ( ( (lv_imports_0_0= ruleImport ) )* ( (lv_tasks_1_0= ruleTask ) )* ) ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        EObject lv_imports_0_0 = null;

        EObject lv_tasks_1_0 = null;



        	enterRule();

        try {
            // InternalTask.g:78:2: ( ( ( (lv_imports_0_0= ruleImport ) )* ( (lv_tasks_1_0= ruleTask ) )* ) )
            // InternalTask.g:79:2: ( ( (lv_imports_0_0= ruleImport ) )* ( (lv_tasks_1_0= ruleTask ) )* )
            {
            // InternalTask.g:79:2: ( ( (lv_imports_0_0= ruleImport ) )* ( (lv_tasks_1_0= ruleTask ) )* )
            // InternalTask.g:80:3: ( (lv_imports_0_0= ruleImport ) )* ( (lv_tasks_1_0= ruleTask ) )*
            {
            // InternalTask.g:80:3: ( (lv_imports_0_0= ruleImport ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==11) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalTask.g:81:4: (lv_imports_0_0= ruleImport )
            	    {
            	    // InternalTask.g:81:4: (lv_imports_0_0= ruleImport )
            	    // InternalTask.g:82:5: lv_imports_0_0= ruleImport
            	    {

            	    					newCompositeNode(grammarAccess.getModelAccess().getImportsImportParserRuleCall_0_0());
            	    				
            	    pushFollow(FOLLOW_3);
            	    lv_imports_0_0=ruleImport();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"imports",
            	    						lv_imports_0_0,
            	    						"eu.coresense.task.Task.Import");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalTask.g:99:3: ( (lv_tasks_1_0= ruleTask ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==RULE_ID) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalTask.g:100:4: (lv_tasks_1_0= ruleTask )
            	    {
            	    // InternalTask.g:100:4: (lv_tasks_1_0= ruleTask )
            	    // InternalTask.g:101:5: lv_tasks_1_0= ruleTask
            	    {

            	    					newCompositeNode(grammarAccess.getModelAccess().getTasksTaskParserRuleCall_1_0());
            	    				
            	    pushFollow(FOLLOW_4);
            	    lv_tasks_1_0=ruleTask();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"tasks",
            	    						lv_tasks_1_0,
            	    						"eu.coresense.task.Task.Task");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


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


    // $ANTLR start "entryRuleTask"
    // InternalTask.g:122:1: entryRuleTask returns [EObject current=null] : iv_ruleTask= ruleTask EOF ;
    public final EObject entryRuleTask() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTask = null;


        try {
            // InternalTask.g:122:45: (iv_ruleTask= ruleTask EOF )
            // InternalTask.g:123:2: iv_ruleTask= ruleTask EOF
            {
             newCompositeNode(grammarAccess.getTaskRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTask=ruleTask();

            state._fsp--;

             current =iv_ruleTask; 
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
    // $ANTLR end "entryRuleTask"


    // $ANTLR start "ruleTask"
    // InternalTask.g:129:1: ruleTask returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) ( (otherlv_1= RULE_ID ) ) ( (otherlv_2= RULE_ID ) ) ( (lv_relation_3_0= ruleTemporalRelation ) )? ) ;
    public final EObject ruleTask() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        EObject lv_relation_3_0 = null;



        	enterRule();

        try {
            // InternalTask.g:135:2: ( ( ( (lv_name_0_0= RULE_ID ) ) ( (otherlv_1= RULE_ID ) ) ( (otherlv_2= RULE_ID ) ) ( (lv_relation_3_0= ruleTemporalRelation ) )? ) )
            // InternalTask.g:136:2: ( ( (lv_name_0_0= RULE_ID ) ) ( (otherlv_1= RULE_ID ) ) ( (otherlv_2= RULE_ID ) ) ( (lv_relation_3_0= ruleTemporalRelation ) )? )
            {
            // InternalTask.g:136:2: ( ( (lv_name_0_0= RULE_ID ) ) ( (otherlv_1= RULE_ID ) ) ( (otherlv_2= RULE_ID ) ) ( (lv_relation_3_0= ruleTemporalRelation ) )? )
            // InternalTask.g:137:3: ( (lv_name_0_0= RULE_ID ) ) ( (otherlv_1= RULE_ID ) ) ( (otherlv_2= RULE_ID ) ) ( (lv_relation_3_0= ruleTemporalRelation ) )?
            {
            // InternalTask.g:137:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalTask.g:138:4: (lv_name_0_0= RULE_ID )
            {
            // InternalTask.g:138:4: (lv_name_0_0= RULE_ID )
            // InternalTask.g:139:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_0_0, grammarAccess.getTaskAccess().getNameIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTaskRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalTask.g:155:3: ( (otherlv_1= RULE_ID ) )
            // InternalTask.g:156:4: (otherlv_1= RULE_ID )
            {
            // InternalTask.g:156:4: (otherlv_1= RULE_ID )
            // InternalTask.g:157:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTaskRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(otherlv_1, grammarAccess.getTaskAccess().getActionActionSpecCrossReference_1_0());
            				

            }


            }

            // InternalTask.g:168:3: ( (otherlv_2= RULE_ID ) )
            // InternalTask.g:169:4: (otherlv_2= RULE_ID )
            {
            // InternalTask.g:169:4: (otherlv_2= RULE_ID )
            // InternalTask.g:170:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTaskRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_6); 

            					newLeafNode(otherlv_2, grammarAccess.getTaskAccess().getVariantFeatureCrossReference_2_0());
            				

            }


            }

            // InternalTask.g:181:3: ( (lv_relation_3_0= ruleTemporalRelation ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( ((LA3_0>=13 && LA3_0<=19)) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalTask.g:182:4: (lv_relation_3_0= ruleTemporalRelation )
                    {
                    // InternalTask.g:182:4: (lv_relation_3_0= ruleTemporalRelation )
                    // InternalTask.g:183:5: lv_relation_3_0= ruleTemporalRelation
                    {

                    					newCompositeNode(grammarAccess.getTaskAccess().getRelationTemporalRelationParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_relation_3_0=ruleTemporalRelation();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTaskRule());
                    					}
                    					set(
                    						current,
                    						"relation",
                    						lv_relation_3_0,
                    						"eu.coresense.task.Task.TemporalRelation");
                    					afterParserOrEnumRuleCall();
                    				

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
    // $ANTLR end "ruleTask"


    // $ANTLR start "entryRuleTemporalRelation"
    // InternalTask.g:204:1: entryRuleTemporalRelation returns [EObject current=null] : iv_ruleTemporalRelation= ruleTemporalRelation EOF ;
    public final EObject entryRuleTemporalRelation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTemporalRelation = null;


        try {
            // InternalTask.g:204:57: (iv_ruleTemporalRelation= ruleTemporalRelation EOF )
            // InternalTask.g:205:2: iv_ruleTemporalRelation= ruleTemporalRelation EOF
            {
             newCompositeNode(grammarAccess.getTemporalRelationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTemporalRelation=ruleTemporalRelation();

            state._fsp--;

             current =iv_ruleTemporalRelation; 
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
    // $ANTLR end "entryRuleTemporalRelation"


    // $ANTLR start "ruleTemporalRelation"
    // InternalTask.g:211:1: ruleTemporalRelation returns [EObject current=null] : ( ( (lv_type_0_0= ruleTemporalType ) ) ( (otherlv_1= RULE_ID ) ) ) ;
    public final EObject ruleTemporalRelation() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Enumerator lv_type_0_0 = null;



        	enterRule();

        try {
            // InternalTask.g:217:2: ( ( ( (lv_type_0_0= ruleTemporalType ) ) ( (otherlv_1= RULE_ID ) ) ) )
            // InternalTask.g:218:2: ( ( (lv_type_0_0= ruleTemporalType ) ) ( (otherlv_1= RULE_ID ) ) )
            {
            // InternalTask.g:218:2: ( ( (lv_type_0_0= ruleTemporalType ) ) ( (otherlv_1= RULE_ID ) ) )
            // InternalTask.g:219:3: ( (lv_type_0_0= ruleTemporalType ) ) ( (otherlv_1= RULE_ID ) )
            {
            // InternalTask.g:219:3: ( (lv_type_0_0= ruleTemporalType ) )
            // InternalTask.g:220:4: (lv_type_0_0= ruleTemporalType )
            {
            // InternalTask.g:220:4: (lv_type_0_0= ruleTemporalType )
            // InternalTask.g:221:5: lv_type_0_0= ruleTemporalType
            {

            					newCompositeNode(grammarAccess.getTemporalRelationAccess().getTypeTemporalTypeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_5);
            lv_type_0_0=ruleTemporalType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getTemporalRelationRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_0_0,
            						"eu.coresense.task.Task.TemporalType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalTask.g:238:3: ( (otherlv_1= RULE_ID ) )
            // InternalTask.g:239:4: (otherlv_1= RULE_ID )
            {
            // InternalTask.g:239:4: (otherlv_1= RULE_ID )
            // InternalTask.g:240:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTemporalRelationRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_1, grammarAccess.getTemporalRelationAccess().getRelatedTaskTaskCrossReference_1_0());
            				

            }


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
    // $ANTLR end "ruleTemporalRelation"


    // $ANTLR start "entryRuleImport"
    // InternalTask.g:255:1: entryRuleImport returns [EObject current=null] : iv_ruleImport= ruleImport EOF ;
    public final EObject entryRuleImport() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImport = null;


        try {
            // InternalTask.g:255:47: (iv_ruleImport= ruleImport EOF )
            // InternalTask.g:256:2: iv_ruleImport= ruleImport EOF
            {
             newCompositeNode(grammarAccess.getImportRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleImport=ruleImport();

            state._fsp--;

             current =iv_ruleImport; 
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
    // $ANTLR end "entryRuleImport"


    // $ANTLR start "ruleImport"
    // InternalTask.g:262:1: ruleImport returns [EObject current=null] : (otherlv_0= 'import' ( (lv_importURI_1_0= RULE_STRING ) ) otherlv_2= ';' ) ;
    public final EObject ruleImport() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_importURI_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalTask.g:268:2: ( (otherlv_0= 'import' ( (lv_importURI_1_0= RULE_STRING ) ) otherlv_2= ';' ) )
            // InternalTask.g:269:2: (otherlv_0= 'import' ( (lv_importURI_1_0= RULE_STRING ) ) otherlv_2= ';' )
            {
            // InternalTask.g:269:2: (otherlv_0= 'import' ( (lv_importURI_1_0= RULE_STRING ) ) otherlv_2= ';' )
            // InternalTask.g:270:3: otherlv_0= 'import' ( (lv_importURI_1_0= RULE_STRING ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getImportAccess().getImportKeyword_0());
            		
            // InternalTask.g:274:3: ( (lv_importURI_1_0= RULE_STRING ) )
            // InternalTask.g:275:4: (lv_importURI_1_0= RULE_STRING )
            {
            // InternalTask.g:275:4: (lv_importURI_1_0= RULE_STRING )
            // InternalTask.g:276:5: lv_importURI_1_0= RULE_STRING
            {
            lv_importURI_1_0=(Token)match(input,RULE_STRING,FOLLOW_8); 

            					newLeafNode(lv_importURI_1_0, grammarAccess.getImportAccess().getImportURISTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getImportRule());
            					}
            					setWithLastConsumed(
            						current,
            						"importURI",
            						lv_importURI_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getImportAccess().getSemicolonKeyword_2());
            		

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
    // $ANTLR end "ruleImport"


    // $ANTLR start "ruleTemporalType"
    // InternalTask.g:300:1: ruleTemporalType returns [Enumerator current=null] : ( (enumLiteral_0= 'Meets' ) | (enumLiteral_1= 'Precedes' ) | (enumLiteral_2= 'Overlaps' ) | (enumLiteral_3= 'Starts' ) | (enumLiteral_4= 'Finishes' ) | (enumLiteral_5= 'During' ) | (enumLiteral_6= 'Equals' ) ) ;
    public final Enumerator ruleTemporalType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;


        	enterRule();

        try {
            // InternalTask.g:306:2: ( ( (enumLiteral_0= 'Meets' ) | (enumLiteral_1= 'Precedes' ) | (enumLiteral_2= 'Overlaps' ) | (enumLiteral_3= 'Starts' ) | (enumLiteral_4= 'Finishes' ) | (enumLiteral_5= 'During' ) | (enumLiteral_6= 'Equals' ) ) )
            // InternalTask.g:307:2: ( (enumLiteral_0= 'Meets' ) | (enumLiteral_1= 'Precedes' ) | (enumLiteral_2= 'Overlaps' ) | (enumLiteral_3= 'Starts' ) | (enumLiteral_4= 'Finishes' ) | (enumLiteral_5= 'During' ) | (enumLiteral_6= 'Equals' ) )
            {
            // InternalTask.g:307:2: ( (enumLiteral_0= 'Meets' ) | (enumLiteral_1= 'Precedes' ) | (enumLiteral_2= 'Overlaps' ) | (enumLiteral_3= 'Starts' ) | (enumLiteral_4= 'Finishes' ) | (enumLiteral_5= 'During' ) | (enumLiteral_6= 'Equals' ) )
            int alt4=7;
            switch ( input.LA(1) ) {
            case 13:
                {
                alt4=1;
                }
                break;
            case 14:
                {
                alt4=2;
                }
                break;
            case 15:
                {
                alt4=3;
                }
                break;
            case 16:
                {
                alt4=4;
                }
                break;
            case 17:
                {
                alt4=5;
                }
                break;
            case 18:
                {
                alt4=6;
                }
                break;
            case 19:
                {
                alt4=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalTask.g:308:3: (enumLiteral_0= 'Meets' )
                    {
                    // InternalTask.g:308:3: (enumLiteral_0= 'Meets' )
                    // InternalTask.g:309:4: enumLiteral_0= 'Meets'
                    {
                    enumLiteral_0=(Token)match(input,13,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getMEETSEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getTemporalTypeAccess().getMEETSEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalTask.g:316:3: (enumLiteral_1= 'Precedes' )
                    {
                    // InternalTask.g:316:3: (enumLiteral_1= 'Precedes' )
                    // InternalTask.g:317:4: enumLiteral_1= 'Precedes'
                    {
                    enumLiteral_1=(Token)match(input,14,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getPRECEDESEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getTemporalTypeAccess().getPRECEDESEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalTask.g:324:3: (enumLiteral_2= 'Overlaps' )
                    {
                    // InternalTask.g:324:3: (enumLiteral_2= 'Overlaps' )
                    // InternalTask.g:325:4: enumLiteral_2= 'Overlaps'
                    {
                    enumLiteral_2=(Token)match(input,15,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getOVERLAPSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getTemporalTypeAccess().getOVERLAPSEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalTask.g:332:3: (enumLiteral_3= 'Starts' )
                    {
                    // InternalTask.g:332:3: (enumLiteral_3= 'Starts' )
                    // InternalTask.g:333:4: enumLiteral_3= 'Starts'
                    {
                    enumLiteral_3=(Token)match(input,16,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getSTARTSEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getTemporalTypeAccess().getSTARTSEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalTask.g:340:3: (enumLiteral_4= 'Finishes' )
                    {
                    // InternalTask.g:340:3: (enumLiteral_4= 'Finishes' )
                    // InternalTask.g:341:4: enumLiteral_4= 'Finishes'
                    {
                    enumLiteral_4=(Token)match(input,17,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getFINISHESEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getTemporalTypeAccess().getFINISHESEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalTask.g:348:3: (enumLiteral_5= 'During' )
                    {
                    // InternalTask.g:348:3: (enumLiteral_5= 'During' )
                    // InternalTask.g:349:4: enumLiteral_5= 'During'
                    {
                    enumLiteral_5=(Token)match(input,18,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getDURINGEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getTemporalTypeAccess().getDURINGEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalTask.g:356:3: (enumLiteral_6= 'Equals' )
                    {
                    // InternalTask.g:356:3: (enumLiteral_6= 'Equals' )
                    // InternalTask.g:357:4: enumLiteral_6= 'Equals'
                    {
                    enumLiteral_6=(Token)match(input,19,FOLLOW_2); 

                    				current = grammarAccess.getTemporalTypeAccess().getEQUALSEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getTemporalTypeAccess().getEQUALSEnumLiteralDeclaration_6());
                    			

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
    // $ANTLR end "ruleTemporalType"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000812L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x00000000000FE002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000001000L});

}