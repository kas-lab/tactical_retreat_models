package eu.coresense.task.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import eu.coresense.task.services.TaskGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalTaskParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Meets'", "'Precedes'", "'Overlaps'", "'Starts'", "'Finishes'", "'During'", "'Equals'", "'import'", "';'"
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

    	public void setGrammarAccess(TaskGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleModel"
    // InternalTask.g:53:1: entryRuleModel : ruleModel EOF ;
    public final void entryRuleModel() throws RecognitionException {
        try {
            // InternalTask.g:54:1: ( ruleModel EOF )
            // InternalTask.g:55:1: ruleModel EOF
            {
             before(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            ruleModel();

            state._fsp--;

             after(grammarAccess.getModelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalTask.g:62:1: ruleModel : ( ( rule__Model__Group__0 ) ) ;
    public final void ruleModel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:66:2: ( ( ( rule__Model__Group__0 ) ) )
            // InternalTask.g:67:2: ( ( rule__Model__Group__0 ) )
            {
            // InternalTask.g:67:2: ( ( rule__Model__Group__0 ) )
            // InternalTask.g:68:3: ( rule__Model__Group__0 )
            {
             before(grammarAccess.getModelAccess().getGroup()); 
            // InternalTask.g:69:3: ( rule__Model__Group__0 )
            // InternalTask.g:69:4: rule__Model__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Model__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getModelAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleTask"
    // InternalTask.g:78:1: entryRuleTask : ruleTask EOF ;
    public final void entryRuleTask() throws RecognitionException {
        try {
            // InternalTask.g:79:1: ( ruleTask EOF )
            // InternalTask.g:80:1: ruleTask EOF
            {
             before(grammarAccess.getTaskRule()); 
            pushFollow(FOLLOW_1);
            ruleTask();

            state._fsp--;

             after(grammarAccess.getTaskRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTask"


    // $ANTLR start "ruleTask"
    // InternalTask.g:87:1: ruleTask : ( ( rule__Task__Group__0 ) ) ;
    public final void ruleTask() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:91:2: ( ( ( rule__Task__Group__0 ) ) )
            // InternalTask.g:92:2: ( ( rule__Task__Group__0 ) )
            {
            // InternalTask.g:92:2: ( ( rule__Task__Group__0 ) )
            // InternalTask.g:93:3: ( rule__Task__Group__0 )
            {
             before(grammarAccess.getTaskAccess().getGroup()); 
            // InternalTask.g:94:3: ( rule__Task__Group__0 )
            // InternalTask.g:94:4: rule__Task__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTask"


    // $ANTLR start "entryRuleTemporalRelation"
    // InternalTask.g:103:1: entryRuleTemporalRelation : ruleTemporalRelation EOF ;
    public final void entryRuleTemporalRelation() throws RecognitionException {
        try {
            // InternalTask.g:104:1: ( ruleTemporalRelation EOF )
            // InternalTask.g:105:1: ruleTemporalRelation EOF
            {
             before(grammarAccess.getTemporalRelationRule()); 
            pushFollow(FOLLOW_1);
            ruleTemporalRelation();

            state._fsp--;

             after(grammarAccess.getTemporalRelationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTemporalRelation"


    // $ANTLR start "ruleTemporalRelation"
    // InternalTask.g:112:1: ruleTemporalRelation : ( ( rule__TemporalRelation__Group__0 ) ) ;
    public final void ruleTemporalRelation() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:116:2: ( ( ( rule__TemporalRelation__Group__0 ) ) )
            // InternalTask.g:117:2: ( ( rule__TemporalRelation__Group__0 ) )
            {
            // InternalTask.g:117:2: ( ( rule__TemporalRelation__Group__0 ) )
            // InternalTask.g:118:3: ( rule__TemporalRelation__Group__0 )
            {
             before(grammarAccess.getTemporalRelationAccess().getGroup()); 
            // InternalTask.g:119:3: ( rule__TemporalRelation__Group__0 )
            // InternalTask.g:119:4: rule__TemporalRelation__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TemporalRelation__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTemporalRelationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTemporalRelation"


    // $ANTLR start "entryRuleImport"
    // InternalTask.g:128:1: entryRuleImport : ruleImport EOF ;
    public final void entryRuleImport() throws RecognitionException {
        try {
            // InternalTask.g:129:1: ( ruleImport EOF )
            // InternalTask.g:130:1: ruleImport EOF
            {
             before(grammarAccess.getImportRule()); 
            pushFollow(FOLLOW_1);
            ruleImport();

            state._fsp--;

             after(grammarAccess.getImportRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleImport"


    // $ANTLR start "ruleImport"
    // InternalTask.g:137:1: ruleImport : ( ( rule__Import__Group__0 ) ) ;
    public final void ruleImport() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:141:2: ( ( ( rule__Import__Group__0 ) ) )
            // InternalTask.g:142:2: ( ( rule__Import__Group__0 ) )
            {
            // InternalTask.g:142:2: ( ( rule__Import__Group__0 ) )
            // InternalTask.g:143:3: ( rule__Import__Group__0 )
            {
             before(grammarAccess.getImportAccess().getGroup()); 
            // InternalTask.g:144:3: ( rule__Import__Group__0 )
            // InternalTask.g:144:4: rule__Import__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Import__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getImportAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleImport"


    // $ANTLR start "ruleTemporalType"
    // InternalTask.g:153:1: ruleTemporalType : ( ( rule__TemporalType__Alternatives ) ) ;
    public final void ruleTemporalType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:157:1: ( ( ( rule__TemporalType__Alternatives ) ) )
            // InternalTask.g:158:2: ( ( rule__TemporalType__Alternatives ) )
            {
            // InternalTask.g:158:2: ( ( rule__TemporalType__Alternatives ) )
            // InternalTask.g:159:3: ( rule__TemporalType__Alternatives )
            {
             before(grammarAccess.getTemporalTypeAccess().getAlternatives()); 
            // InternalTask.g:160:3: ( rule__TemporalType__Alternatives )
            // InternalTask.g:160:4: rule__TemporalType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TemporalType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTemporalTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTemporalType"


    // $ANTLR start "rule__TemporalType__Alternatives"
    // InternalTask.g:168:1: rule__TemporalType__Alternatives : ( ( ( 'Meets' ) ) | ( ( 'Precedes' ) ) | ( ( 'Overlaps' ) ) | ( ( 'Starts' ) ) | ( ( 'Finishes' ) ) | ( ( 'During' ) ) | ( ( 'Equals' ) ) );
    public final void rule__TemporalType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:172:1: ( ( ( 'Meets' ) ) | ( ( 'Precedes' ) ) | ( ( 'Overlaps' ) ) | ( ( 'Starts' ) ) | ( ( 'Finishes' ) ) | ( ( 'During' ) ) | ( ( 'Equals' ) ) )
            int alt1=7;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt1=1;
                }
                break;
            case 12:
                {
                alt1=2;
                }
                break;
            case 13:
                {
                alt1=3;
                }
                break;
            case 14:
                {
                alt1=4;
                }
                break;
            case 15:
                {
                alt1=5;
                }
                break;
            case 16:
                {
                alt1=6;
                }
                break;
            case 17:
                {
                alt1=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalTask.g:173:2: ( ( 'Meets' ) )
                    {
                    // InternalTask.g:173:2: ( ( 'Meets' ) )
                    // InternalTask.g:174:3: ( 'Meets' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getMEETSEnumLiteralDeclaration_0()); 
                    // InternalTask.g:175:3: ( 'Meets' )
                    // InternalTask.g:175:4: 'Meets'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getMEETSEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalTask.g:179:2: ( ( 'Precedes' ) )
                    {
                    // InternalTask.g:179:2: ( ( 'Precedes' ) )
                    // InternalTask.g:180:3: ( 'Precedes' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getPRECEDESEnumLiteralDeclaration_1()); 
                    // InternalTask.g:181:3: ( 'Precedes' )
                    // InternalTask.g:181:4: 'Precedes'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getPRECEDESEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalTask.g:185:2: ( ( 'Overlaps' ) )
                    {
                    // InternalTask.g:185:2: ( ( 'Overlaps' ) )
                    // InternalTask.g:186:3: ( 'Overlaps' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getOVERLAPSEnumLiteralDeclaration_2()); 
                    // InternalTask.g:187:3: ( 'Overlaps' )
                    // InternalTask.g:187:4: 'Overlaps'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getOVERLAPSEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalTask.g:191:2: ( ( 'Starts' ) )
                    {
                    // InternalTask.g:191:2: ( ( 'Starts' ) )
                    // InternalTask.g:192:3: ( 'Starts' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getSTARTSEnumLiteralDeclaration_3()); 
                    // InternalTask.g:193:3: ( 'Starts' )
                    // InternalTask.g:193:4: 'Starts'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getSTARTSEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalTask.g:197:2: ( ( 'Finishes' ) )
                    {
                    // InternalTask.g:197:2: ( ( 'Finishes' ) )
                    // InternalTask.g:198:3: ( 'Finishes' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getFINISHESEnumLiteralDeclaration_4()); 
                    // InternalTask.g:199:3: ( 'Finishes' )
                    // InternalTask.g:199:4: 'Finishes'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getFINISHESEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalTask.g:203:2: ( ( 'During' ) )
                    {
                    // InternalTask.g:203:2: ( ( 'During' ) )
                    // InternalTask.g:204:3: ( 'During' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getDURINGEnumLiteralDeclaration_5()); 
                    // InternalTask.g:205:3: ( 'During' )
                    // InternalTask.g:205:4: 'During'
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getDURINGEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalTask.g:209:2: ( ( 'Equals' ) )
                    {
                    // InternalTask.g:209:2: ( ( 'Equals' ) )
                    // InternalTask.g:210:3: ( 'Equals' )
                    {
                     before(grammarAccess.getTemporalTypeAccess().getEQUALSEnumLiteralDeclaration_6()); 
                    // InternalTask.g:211:3: ( 'Equals' )
                    // InternalTask.g:211:4: 'Equals'
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getTemporalTypeAccess().getEQUALSEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalType__Alternatives"


    // $ANTLR start "rule__Model__Group__0"
    // InternalTask.g:219:1: rule__Model__Group__0 : rule__Model__Group__0__Impl rule__Model__Group__1 ;
    public final void rule__Model__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:223:1: ( rule__Model__Group__0__Impl rule__Model__Group__1 )
            // InternalTask.g:224:2: rule__Model__Group__0__Impl rule__Model__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Model__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Model__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__Group__0"


    // $ANTLR start "rule__Model__Group__0__Impl"
    // InternalTask.g:231:1: rule__Model__Group__0__Impl : ( ( rule__Model__ImportsAssignment_0 )* ) ;
    public final void rule__Model__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:235:1: ( ( ( rule__Model__ImportsAssignment_0 )* ) )
            // InternalTask.g:236:1: ( ( rule__Model__ImportsAssignment_0 )* )
            {
            // InternalTask.g:236:1: ( ( rule__Model__ImportsAssignment_0 )* )
            // InternalTask.g:237:2: ( rule__Model__ImportsAssignment_0 )*
            {
             before(grammarAccess.getModelAccess().getImportsAssignment_0()); 
            // InternalTask.g:238:2: ( rule__Model__ImportsAssignment_0 )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==18) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalTask.g:238:3: rule__Model__ImportsAssignment_0
            	    {
            	    pushFollow(FOLLOW_4);
            	    rule__Model__ImportsAssignment_0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

             after(grammarAccess.getModelAccess().getImportsAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__Group__0__Impl"


    // $ANTLR start "rule__Model__Group__1"
    // InternalTask.g:246:1: rule__Model__Group__1 : rule__Model__Group__1__Impl ;
    public final void rule__Model__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:250:1: ( rule__Model__Group__1__Impl )
            // InternalTask.g:251:2: rule__Model__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Model__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__Group__1"


    // $ANTLR start "rule__Model__Group__1__Impl"
    // InternalTask.g:257:1: rule__Model__Group__1__Impl : ( ( rule__Model__TasksAssignment_1 )* ) ;
    public final void rule__Model__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:261:1: ( ( ( rule__Model__TasksAssignment_1 )* ) )
            // InternalTask.g:262:1: ( ( rule__Model__TasksAssignment_1 )* )
            {
            // InternalTask.g:262:1: ( ( rule__Model__TasksAssignment_1 )* )
            // InternalTask.g:263:2: ( rule__Model__TasksAssignment_1 )*
            {
             before(grammarAccess.getModelAccess().getTasksAssignment_1()); 
            // InternalTask.g:264:2: ( rule__Model__TasksAssignment_1 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==RULE_ID) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalTask.g:264:3: rule__Model__TasksAssignment_1
            	    {
            	    pushFollow(FOLLOW_5);
            	    rule__Model__TasksAssignment_1();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getModelAccess().getTasksAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__Group__1__Impl"


    // $ANTLR start "rule__Task__Group__0"
    // InternalTask.g:273:1: rule__Task__Group__0 : rule__Task__Group__0__Impl rule__Task__Group__1 ;
    public final void rule__Task__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:277:1: ( rule__Task__Group__0__Impl rule__Task__Group__1 )
            // InternalTask.g:278:2: rule__Task__Group__0__Impl rule__Task__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Task__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__0"


    // $ANTLR start "rule__Task__Group__0__Impl"
    // InternalTask.g:285:1: rule__Task__Group__0__Impl : ( ( rule__Task__NameAssignment_0 ) ) ;
    public final void rule__Task__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:289:1: ( ( ( rule__Task__NameAssignment_0 ) ) )
            // InternalTask.g:290:1: ( ( rule__Task__NameAssignment_0 ) )
            {
            // InternalTask.g:290:1: ( ( rule__Task__NameAssignment_0 ) )
            // InternalTask.g:291:2: ( rule__Task__NameAssignment_0 )
            {
             before(grammarAccess.getTaskAccess().getNameAssignment_0()); 
            // InternalTask.g:292:2: ( rule__Task__NameAssignment_0 )
            // InternalTask.g:292:3: rule__Task__NameAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Task__NameAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getNameAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__0__Impl"


    // $ANTLR start "rule__Task__Group__1"
    // InternalTask.g:300:1: rule__Task__Group__1 : rule__Task__Group__1__Impl rule__Task__Group__2 ;
    public final void rule__Task__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:304:1: ( rule__Task__Group__1__Impl rule__Task__Group__2 )
            // InternalTask.g:305:2: rule__Task__Group__1__Impl rule__Task__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__Task__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__1"


    // $ANTLR start "rule__Task__Group__1__Impl"
    // InternalTask.g:312:1: rule__Task__Group__1__Impl : ( ( rule__Task__ActionAssignment_1 ) ) ;
    public final void rule__Task__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:316:1: ( ( ( rule__Task__ActionAssignment_1 ) ) )
            // InternalTask.g:317:1: ( ( rule__Task__ActionAssignment_1 ) )
            {
            // InternalTask.g:317:1: ( ( rule__Task__ActionAssignment_1 ) )
            // InternalTask.g:318:2: ( rule__Task__ActionAssignment_1 )
            {
             before(grammarAccess.getTaskAccess().getActionAssignment_1()); 
            // InternalTask.g:319:2: ( rule__Task__ActionAssignment_1 )
            // InternalTask.g:319:3: rule__Task__ActionAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Task__ActionAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getActionAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__1__Impl"


    // $ANTLR start "rule__Task__Group__2"
    // InternalTask.g:327:1: rule__Task__Group__2 : rule__Task__Group__2__Impl rule__Task__Group__3 ;
    public final void rule__Task__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:331:1: ( rule__Task__Group__2__Impl rule__Task__Group__3 )
            // InternalTask.g:332:2: rule__Task__Group__2__Impl rule__Task__Group__3
            {
            pushFollow(FOLLOW_6);
            rule__Task__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__2"


    // $ANTLR start "rule__Task__Group__2__Impl"
    // InternalTask.g:339:1: rule__Task__Group__2__Impl : ( ( rule__Task__VariantAssignment_2 ) ) ;
    public final void rule__Task__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:343:1: ( ( ( rule__Task__VariantAssignment_2 ) ) )
            // InternalTask.g:344:1: ( ( rule__Task__VariantAssignment_2 ) )
            {
            // InternalTask.g:344:1: ( ( rule__Task__VariantAssignment_2 ) )
            // InternalTask.g:345:2: ( rule__Task__VariantAssignment_2 )
            {
             before(grammarAccess.getTaskAccess().getVariantAssignment_2()); 
            // InternalTask.g:346:2: ( rule__Task__VariantAssignment_2 )
            // InternalTask.g:346:3: rule__Task__VariantAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__VariantAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getVariantAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__2__Impl"


    // $ANTLR start "rule__Task__Group__3"
    // InternalTask.g:354:1: rule__Task__Group__3 : rule__Task__Group__3__Impl ;
    public final void rule__Task__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:358:1: ( rule__Task__Group__3__Impl )
            // InternalTask.g:359:2: rule__Task__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__3"


    // $ANTLR start "rule__Task__Group__3__Impl"
    // InternalTask.g:365:1: rule__Task__Group__3__Impl : ( ( rule__Task__RelationAssignment_3 )? ) ;
    public final void rule__Task__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:369:1: ( ( ( rule__Task__RelationAssignment_3 )? ) )
            // InternalTask.g:370:1: ( ( rule__Task__RelationAssignment_3 )? )
            {
            // InternalTask.g:370:1: ( ( rule__Task__RelationAssignment_3 )? )
            // InternalTask.g:371:2: ( rule__Task__RelationAssignment_3 )?
            {
             before(grammarAccess.getTaskAccess().getRelationAssignment_3()); 
            // InternalTask.g:372:2: ( rule__Task__RelationAssignment_3 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( ((LA4_0>=11 && LA4_0<=17)) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalTask.g:372:3: rule__Task__RelationAssignment_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__RelationAssignment_3();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getRelationAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__3__Impl"


    // $ANTLR start "rule__TemporalRelation__Group__0"
    // InternalTask.g:381:1: rule__TemporalRelation__Group__0 : rule__TemporalRelation__Group__0__Impl rule__TemporalRelation__Group__1 ;
    public final void rule__TemporalRelation__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:385:1: ( rule__TemporalRelation__Group__0__Impl rule__TemporalRelation__Group__1 )
            // InternalTask.g:386:2: rule__TemporalRelation__Group__0__Impl rule__TemporalRelation__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__TemporalRelation__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TemporalRelation__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__Group__0"


    // $ANTLR start "rule__TemporalRelation__Group__0__Impl"
    // InternalTask.g:393:1: rule__TemporalRelation__Group__0__Impl : ( ( rule__TemporalRelation__TypeAssignment_0 ) ) ;
    public final void rule__TemporalRelation__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:397:1: ( ( ( rule__TemporalRelation__TypeAssignment_0 ) ) )
            // InternalTask.g:398:1: ( ( rule__TemporalRelation__TypeAssignment_0 ) )
            {
            // InternalTask.g:398:1: ( ( rule__TemporalRelation__TypeAssignment_0 ) )
            // InternalTask.g:399:2: ( rule__TemporalRelation__TypeAssignment_0 )
            {
             before(grammarAccess.getTemporalRelationAccess().getTypeAssignment_0()); 
            // InternalTask.g:400:2: ( rule__TemporalRelation__TypeAssignment_0 )
            // InternalTask.g:400:3: rule__TemporalRelation__TypeAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__TemporalRelation__TypeAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getTemporalRelationAccess().getTypeAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__Group__0__Impl"


    // $ANTLR start "rule__TemporalRelation__Group__1"
    // InternalTask.g:408:1: rule__TemporalRelation__Group__1 : rule__TemporalRelation__Group__1__Impl ;
    public final void rule__TemporalRelation__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:412:1: ( rule__TemporalRelation__Group__1__Impl )
            // InternalTask.g:413:2: rule__TemporalRelation__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TemporalRelation__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__Group__1"


    // $ANTLR start "rule__TemporalRelation__Group__1__Impl"
    // InternalTask.g:419:1: rule__TemporalRelation__Group__1__Impl : ( ( rule__TemporalRelation__RelatedTaskAssignment_1 ) ) ;
    public final void rule__TemporalRelation__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:423:1: ( ( ( rule__TemporalRelation__RelatedTaskAssignment_1 ) ) )
            // InternalTask.g:424:1: ( ( rule__TemporalRelation__RelatedTaskAssignment_1 ) )
            {
            // InternalTask.g:424:1: ( ( rule__TemporalRelation__RelatedTaskAssignment_1 ) )
            // InternalTask.g:425:2: ( rule__TemporalRelation__RelatedTaskAssignment_1 )
            {
             before(grammarAccess.getTemporalRelationAccess().getRelatedTaskAssignment_1()); 
            // InternalTask.g:426:2: ( rule__TemporalRelation__RelatedTaskAssignment_1 )
            // InternalTask.g:426:3: rule__TemporalRelation__RelatedTaskAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__TemporalRelation__RelatedTaskAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTemporalRelationAccess().getRelatedTaskAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__Group__1__Impl"


    // $ANTLR start "rule__Import__Group__0"
    // InternalTask.g:435:1: rule__Import__Group__0 : rule__Import__Group__0__Impl rule__Import__Group__1 ;
    public final void rule__Import__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:439:1: ( rule__Import__Group__0__Impl rule__Import__Group__1 )
            // InternalTask.g:440:2: rule__Import__Group__0__Impl rule__Import__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Import__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Import__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__0"


    // $ANTLR start "rule__Import__Group__0__Impl"
    // InternalTask.g:447:1: rule__Import__Group__0__Impl : ( 'import' ) ;
    public final void rule__Import__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:451:1: ( ( 'import' ) )
            // InternalTask.g:452:1: ( 'import' )
            {
            // InternalTask.g:452:1: ( 'import' )
            // InternalTask.g:453:2: 'import'
            {
             before(grammarAccess.getImportAccess().getImportKeyword_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getImportAccess().getImportKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__0__Impl"


    // $ANTLR start "rule__Import__Group__1"
    // InternalTask.g:462:1: rule__Import__Group__1 : rule__Import__Group__1__Impl rule__Import__Group__2 ;
    public final void rule__Import__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:466:1: ( rule__Import__Group__1__Impl rule__Import__Group__2 )
            // InternalTask.g:467:2: rule__Import__Group__1__Impl rule__Import__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__Import__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Import__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__1"


    // $ANTLR start "rule__Import__Group__1__Impl"
    // InternalTask.g:474:1: rule__Import__Group__1__Impl : ( ( rule__Import__ImportURIAssignment_1 ) ) ;
    public final void rule__Import__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:478:1: ( ( ( rule__Import__ImportURIAssignment_1 ) ) )
            // InternalTask.g:479:1: ( ( rule__Import__ImportURIAssignment_1 ) )
            {
            // InternalTask.g:479:1: ( ( rule__Import__ImportURIAssignment_1 ) )
            // InternalTask.g:480:2: ( rule__Import__ImportURIAssignment_1 )
            {
             before(grammarAccess.getImportAccess().getImportURIAssignment_1()); 
            // InternalTask.g:481:2: ( rule__Import__ImportURIAssignment_1 )
            // InternalTask.g:481:3: rule__Import__ImportURIAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Import__ImportURIAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getImportAccess().getImportURIAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__1__Impl"


    // $ANTLR start "rule__Import__Group__2"
    // InternalTask.g:489:1: rule__Import__Group__2 : rule__Import__Group__2__Impl ;
    public final void rule__Import__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:493:1: ( rule__Import__Group__2__Impl )
            // InternalTask.g:494:2: rule__Import__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Import__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__2"


    // $ANTLR start "rule__Import__Group__2__Impl"
    // InternalTask.g:500:1: rule__Import__Group__2__Impl : ( ';' ) ;
    public final void rule__Import__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:504:1: ( ( ';' ) )
            // InternalTask.g:505:1: ( ';' )
            {
            // InternalTask.g:505:1: ( ';' )
            // InternalTask.g:506:2: ';'
            {
             before(grammarAccess.getImportAccess().getSemicolonKeyword_2()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getImportAccess().getSemicolonKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__Group__2__Impl"


    // $ANTLR start "rule__Model__ImportsAssignment_0"
    // InternalTask.g:516:1: rule__Model__ImportsAssignment_0 : ( ruleImport ) ;
    public final void rule__Model__ImportsAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:520:1: ( ( ruleImport ) )
            // InternalTask.g:521:2: ( ruleImport )
            {
            // InternalTask.g:521:2: ( ruleImport )
            // InternalTask.g:522:3: ruleImport
            {
             before(grammarAccess.getModelAccess().getImportsImportParserRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleImport();

            state._fsp--;

             after(grammarAccess.getModelAccess().getImportsImportParserRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__ImportsAssignment_0"


    // $ANTLR start "rule__Model__TasksAssignment_1"
    // InternalTask.g:531:1: rule__Model__TasksAssignment_1 : ( ruleTask ) ;
    public final void rule__Model__TasksAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:535:1: ( ( ruleTask ) )
            // InternalTask.g:536:2: ( ruleTask )
            {
            // InternalTask.g:536:2: ( ruleTask )
            // InternalTask.g:537:3: ruleTask
            {
             before(grammarAccess.getModelAccess().getTasksTaskParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleTask();

            state._fsp--;

             after(grammarAccess.getModelAccess().getTasksTaskParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__TasksAssignment_1"


    // $ANTLR start "rule__Task__NameAssignment_0"
    // InternalTask.g:546:1: rule__Task__NameAssignment_0 : ( RULE_ID ) ;
    public final void rule__Task__NameAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:550:1: ( ( RULE_ID ) )
            // InternalTask.g:551:2: ( RULE_ID )
            {
            // InternalTask.g:551:2: ( RULE_ID )
            // InternalTask.g:552:3: RULE_ID
            {
             before(grammarAccess.getTaskAccess().getNameIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getNameIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__NameAssignment_0"


    // $ANTLR start "rule__Task__ActionAssignment_1"
    // InternalTask.g:561:1: rule__Task__ActionAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__Task__ActionAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:565:1: ( ( ( RULE_ID ) ) )
            // InternalTask.g:566:2: ( ( RULE_ID ) )
            {
            // InternalTask.g:566:2: ( ( RULE_ID ) )
            // InternalTask.g:567:3: ( RULE_ID )
            {
             before(grammarAccess.getTaskAccess().getActionActionSpecCrossReference_1_0()); 
            // InternalTask.g:568:3: ( RULE_ID )
            // InternalTask.g:569:4: RULE_ID
            {
             before(grammarAccess.getTaskAccess().getActionActionSpecIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getActionActionSpecIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getTaskAccess().getActionActionSpecCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__ActionAssignment_1"


    // $ANTLR start "rule__Task__VariantAssignment_2"
    // InternalTask.g:580:1: rule__Task__VariantAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__Task__VariantAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:584:1: ( ( ( RULE_ID ) ) )
            // InternalTask.g:585:2: ( ( RULE_ID ) )
            {
            // InternalTask.g:585:2: ( ( RULE_ID ) )
            // InternalTask.g:586:3: ( RULE_ID )
            {
             before(grammarAccess.getTaskAccess().getVariantFeatureCrossReference_2_0()); 
            // InternalTask.g:587:3: ( RULE_ID )
            // InternalTask.g:588:4: RULE_ID
            {
             before(grammarAccess.getTaskAccess().getVariantFeatureIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getVariantFeatureIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getTaskAccess().getVariantFeatureCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__VariantAssignment_2"


    // $ANTLR start "rule__Task__RelationAssignment_3"
    // InternalTask.g:599:1: rule__Task__RelationAssignment_3 : ( ruleTemporalRelation ) ;
    public final void rule__Task__RelationAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:603:1: ( ( ruleTemporalRelation ) )
            // InternalTask.g:604:2: ( ruleTemporalRelation )
            {
            // InternalTask.g:604:2: ( ruleTemporalRelation )
            // InternalTask.g:605:3: ruleTemporalRelation
            {
             before(grammarAccess.getTaskAccess().getRelationTemporalRelationParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleTemporalRelation();

            state._fsp--;

             after(grammarAccess.getTaskAccess().getRelationTemporalRelationParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__RelationAssignment_3"


    // $ANTLR start "rule__TemporalRelation__TypeAssignment_0"
    // InternalTask.g:614:1: rule__TemporalRelation__TypeAssignment_0 : ( ruleTemporalType ) ;
    public final void rule__TemporalRelation__TypeAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:618:1: ( ( ruleTemporalType ) )
            // InternalTask.g:619:2: ( ruleTemporalType )
            {
            // InternalTask.g:619:2: ( ruleTemporalType )
            // InternalTask.g:620:3: ruleTemporalType
            {
             before(grammarAccess.getTemporalRelationAccess().getTypeTemporalTypeEnumRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleTemporalType();

            state._fsp--;

             after(grammarAccess.getTemporalRelationAccess().getTypeTemporalTypeEnumRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__TypeAssignment_0"


    // $ANTLR start "rule__TemporalRelation__RelatedTaskAssignment_1"
    // InternalTask.g:629:1: rule__TemporalRelation__RelatedTaskAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__TemporalRelation__RelatedTaskAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:633:1: ( ( ( RULE_ID ) ) )
            // InternalTask.g:634:2: ( ( RULE_ID ) )
            {
            // InternalTask.g:634:2: ( ( RULE_ID ) )
            // InternalTask.g:635:3: ( RULE_ID )
            {
             before(grammarAccess.getTemporalRelationAccess().getRelatedTaskTaskCrossReference_1_0()); 
            // InternalTask.g:636:3: ( RULE_ID )
            // InternalTask.g:637:4: RULE_ID
            {
             before(grammarAccess.getTemporalRelationAccess().getRelatedTaskTaskIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTemporalRelationAccess().getRelatedTaskTaskIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getTemporalRelationAccess().getRelatedTaskTaskCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TemporalRelation__RelatedTaskAssignment_1"


    // $ANTLR start "rule__Import__ImportURIAssignment_1"
    // InternalTask.g:648:1: rule__Import__ImportURIAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Import__ImportURIAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTask.g:652:1: ( ( RULE_STRING ) )
            // InternalTask.g:653:2: ( RULE_STRING )
            {
            // InternalTask.g:653:2: ( RULE_STRING )
            // InternalTask.g:654:3: RULE_STRING
            {
             before(grammarAccess.getImportAccess().getImportURISTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getImportAccess().getImportURISTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Import__ImportURIAssignment_1"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000040002L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000000003F800L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000080000L});

}