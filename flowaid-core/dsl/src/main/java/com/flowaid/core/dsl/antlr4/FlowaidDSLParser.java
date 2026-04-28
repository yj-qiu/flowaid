package com.flowaid.core.dsl.antlr4;// Generated from E:/Code/flowaid/flowaid-core/dsl/src/main/antlr4/FlowaidDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class FlowaidDSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		MODULE=1, SERVICES=2, CONTROLLERS=3, ENTITIES=4, SERVICE=5, CONTROLLER=6, 
		ENTITY=7, ENUM=8, UTIL=9, COMPONENT=10, METHOD=11, ENDPOINT=12, DESCRIPTION=13, 
		BUSINESS=14, DELEGATES=15, BASEPATH=16, SUPER=17, EXTENDS=18, LIST=19, 
		SET=20, MAP=21, VOID=22, CALLS=23, TRUE=24, FALSE=25, NULL=26, PATH_VARIABLE=27, 
		REQUEST_PARAM=28, REQUEST_BODY=29, REQUEST_HEADER=30, HTTP_METHOD=31, 
		GET=32, POST=33, PUT=34, DELETE=35, PATCH=36, LBRACE=37, RBRACE=38, LBRACKET=39, 
		RBRACKET=40, LPAREN=41, RPAREN=42, LT=43, GT=44, COLON=45, SEMICOLON=46, 
		ASSIGN=47, COMMA=48, VLINE=49, DOT=50, QUESTION=51, SLASH=52, TSTRING=53, 
		TLONG=54, TINTEGER=55, TBOOLEAN=56, TDOUBLE=57, TFLOAT=58, TBIGDECIMAL=59, 
		TLOCALDATE=60, TLOCALDATETIME=61, TLOCALTIME=62, TDATE=63, TOBJECT=64, 
		Identifier=65, StringLiteral=66, NumberLiteral=67, IntegerLiteral=68, 
		DecimalLiteral=69, ChineseChar=70, EnglishWord=71, COMMENT_LINE=72, COMMENT_BLOCK=73, 
		Whitespace=74;
	public static final int
		RULE_flowaidFile = 0, RULE_moduleFile = 1, RULE_moduleBody = 2, RULE_moduleProperty = 3, 
		RULE_identifierList = 4, RULE_serviceFile = 5, RULE_serviceBody = 6, RULE_serviceProperty = 7, 
		RULE_servicePropertyContent = 8, RULE_controllerFile = 9, RULE_controllerBody = 10, 
		RULE_controllerProperty = 11, RULE_controllerPropertyContent = 12, RULE_basePathProperty = 13, 
		RULE_endpointDeclaration = 14, RULE_endpointBlock = 15, RULE_endpointBody = 16, 
		RULE_endpointProperty = 17, RULE_delegatesProperty = 18, RULE_delegateReference = 19, 
		RULE_entityFile = 20, RULE_enumFile = 21, RULE_utilFile = 22, RULE_utilBody = 23, 
		RULE_utilProperty = 24, RULE_utilPropertyContent = 25, RULE_componentFile = 26, 
		RULE_componentBody = 27, RULE_componentProperty = 28, RULE_componentPropertyContent = 29, 
		RULE_methodDeclaration = 30, RULE_methodBlock = 31, RULE_methodBody = 32, 
		RULE_methodProperty = 33, RULE_parameterList = 34, RULE_parameter = 35, 
		RULE_parameterAnnotation = 36, RULE_parameterType = 37, RULE_returnType = 38, 
		RULE_primitiveType = 39, RULE_entityType = 40, RULE_genericType = 41, 
		RULE_listSetGeneric = 42, RULE_mapGeneric = 43, RULE_typeArgument = 44, 
		RULE_wildcard = 45, RULE_arrayType = 46, RULE_inlineEntity = 47, RULE_inlineEnum = 48, 
		RULE_enumValueList = 49, RULE_fieldDeclarationList = 50, RULE_fieldDeclaration = 51, 
		RULE_fieldType = 52, RULE_type = 53, RULE_descriptionProperty = 54, RULE_businessProperty = 55, 
		RULE_callsProperty = 56, RULE_callReferenceList = 57, RULE_path = 58, 
		RULE_pathSegment = 59, RULE_literal = 60, RULE_booleanLiteral = 61, RULE_nullLiteral = 62;
	private static String[] makeRuleNames() {
		return new String[] {
			"flowaidFile", "moduleFile", "moduleBody", "moduleProperty", "identifierList", 
			"serviceFile", "serviceBody", "serviceProperty", "servicePropertyContent", 
			"controllerFile", "controllerBody", "controllerProperty", "controllerPropertyContent", 
			"basePathProperty", "endpointDeclaration", "endpointBlock", "endpointBody", 
			"endpointProperty", "delegatesProperty", "delegateReference", "entityFile", 
			"enumFile", "utilFile", "utilBody", "utilProperty", "utilPropertyContent", 
			"componentFile", "componentBody", "componentProperty", "componentPropertyContent", 
			"methodDeclaration", "methodBlock", "methodBody", "methodProperty", "parameterList", 
			"parameter", "parameterAnnotation", "parameterType", "returnType", "primitiveType", 
			"entityType", "genericType", "listSetGeneric", "mapGeneric", "typeArgument", 
			"wildcard", "arrayType", "inlineEntity", "inlineEnum", "enumValueList", 
			"fieldDeclarationList", "fieldDeclaration", "fieldType", "type", "descriptionProperty", 
			"businessProperty", "callsProperty", "callReferenceList", "path", "pathSegment", 
			"literal", "booleanLiteral", "nullLiteral"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'module'", "'services'", "'controllers'", "'entities'", "'service'", 
			"'controller'", "'entity'", "'enum'", "'util'", "'component'", "'method'", 
			"'endpoint'", "'description'", "'business'", "'delegates'", "'basePath'", 
			"'super'", "'extends'", "'List'", "'Set'", "'Map'", "'void'", "'calls'", 
			"'true'", "'false'", "'null'", "'@PathVariable'", "'@RequestParam'", 
			"'@RequestBody'", "'@RequestHeader'", null, "'GET'", "'POST'", "'PUT'", 
			"'DELETE'", "'PATCH'", "'{'", "'}'", "'['", "']'", "'('", "')'", "'<'", 
			"'>'", "':'", "';'", "'='", "','", "'|'", "'.'", "'?'", "'/'", "'String'", 
			"'Long'", "'Integer'", "'Boolean'", "'Double'", "'Float'", "'BigDecimal'", 
			"'LocalDate'", "'LocalDateTime'", "'LocalTime'", "'Date'", "'Object'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "MODULE", "SERVICES", "CONTROLLERS", "ENTITIES", "SERVICE", "CONTROLLER", 
			"ENTITY", "ENUM", "UTIL", "COMPONENT", "METHOD", "ENDPOINT", "DESCRIPTION", 
			"BUSINESS", "DELEGATES", "BASEPATH", "SUPER", "EXTENDS", "LIST", "SET", 
			"MAP", "VOID", "CALLS", "TRUE", "FALSE", "NULL", "PATH_VARIABLE", "REQUEST_PARAM", 
			"REQUEST_BODY", "REQUEST_HEADER", "HTTP_METHOD", "GET", "POST", "PUT", 
			"DELETE", "PATCH", "LBRACE", "RBRACE", "LBRACKET", "RBRACKET", "LPAREN", 
			"RPAREN", "LT", "GT", "COLON", "SEMICOLON", "ASSIGN", "COMMA", "VLINE", 
			"DOT", "QUESTION", "SLASH", "TSTRING", "TLONG", "TINTEGER", "TBOOLEAN", 
			"TDOUBLE", "TFLOAT", "TBIGDECIMAL", "TLOCALDATE", "TLOCALDATETIME", "TLOCALTIME", 
			"TDATE", "TOBJECT", "Identifier", "StringLiteral", "NumberLiteral", "IntegerLiteral", 
			"DecimalLiteral", "ChineseChar", "EnglishWord", "COMMENT_LINE", "COMMENT_BLOCK", 
			"Whitespace"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "FlowaidDSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FlowaidDSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FlowaidFileContext extends ParserRuleContext {
		public ModuleFileContext moduleFile() {
			return getRuleContext(ModuleFileContext.class,0);
		}
		public ServiceFileContext serviceFile() {
			return getRuleContext(ServiceFileContext.class,0);
		}
		public ControllerFileContext controllerFile() {
			return getRuleContext(ControllerFileContext.class,0);
		}
		public EntityFileContext entityFile() {
			return getRuleContext(EntityFileContext.class,0);
		}
		public EnumFileContext enumFile() {
			return getRuleContext(EnumFileContext.class,0);
		}
		public UtilFileContext utilFile() {
			return getRuleContext(UtilFileContext.class,0);
		}
		public ComponentFileContext componentFile() {
			return getRuleContext(ComponentFileContext.class,0);
		}
		public FlowaidFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_flowaidFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterFlowaidFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitFlowaidFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitFlowaidFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FlowaidFileContext flowaidFile() throws RecognitionException {
		FlowaidFileContext _localctx = new FlowaidFileContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_flowaidFile);
		try {
			setState(133);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MODULE:
				enterOuterAlt(_localctx, 1);
				{
				setState(126);
				moduleFile();
				}
				break;
			case SERVICE:
				enterOuterAlt(_localctx, 2);
				{
				setState(127);
				serviceFile();
				}
				break;
			case CONTROLLER:
				enterOuterAlt(_localctx, 3);
				{
				setState(128);
				controllerFile();
				}
				break;
			case ENTITY:
				enterOuterAlt(_localctx, 4);
				{
				setState(129);
				entityFile();
				}
				break;
			case ENUM:
				enterOuterAlt(_localctx, 5);
				{
				setState(130);
				enumFile();
				}
				break;
			case UTIL:
				enterOuterAlt(_localctx, 6);
				{
				setState(131);
				utilFile();
				}
				break;
			case COMPONENT:
				enterOuterAlt(_localctx, 7);
				{
				setState(132);
				componentFile();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModuleFileContext extends ParserRuleContext {
		public TerminalNode MODULE() { return getToken(FlowaidDSLParser.MODULE, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public ModuleBodyContext moduleBody() {
			return getRuleContext(ModuleBodyContext.class,0);
		}
		public ModuleFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterModuleFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitModuleFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitModuleFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleFileContext moduleFile() throws RecognitionException {
		ModuleFileContext _localctx = new ModuleFileContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_moduleFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(MODULE);
			setState(136);
			match(Identifier);
			setState(137);
			match(LBRACE);
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8220L) != 0)) {
				{
				setState(138);
				moduleBody();
				}
			}

			setState(141);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModuleBodyContext extends ParserRuleContext {
		public List<ModulePropertyContext> moduleProperty() {
			return getRuleContexts(ModulePropertyContext.class);
		}
		public ModulePropertyContext moduleProperty(int i) {
			return getRuleContext(ModulePropertyContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(FlowaidDSLParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(FlowaidDSLParser.SEMICOLON, i);
		}
		public ModuleBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterModuleBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitModuleBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitModuleBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleBodyContext moduleBody() throws RecognitionException {
		ModuleBodyContext _localctx = new ModuleBodyContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_moduleBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(143);
				moduleProperty();
				setState(144);
				match(SEMICOLON);
				}
				}
				setState(148); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 8220L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModulePropertyContext extends ParserRuleContext {
		public TerminalNode DESCRIPTION() { return getToken(FlowaidDSLParser.DESCRIPTION, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public TerminalNode StringLiteral() { return getToken(FlowaidDSLParser.StringLiteral, 0); }
		public TerminalNode SERVICES() { return getToken(FlowaidDSLParser.SERVICES, 0); }
		public TerminalNode LBRACKET() { return getToken(FlowaidDSLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(FlowaidDSLParser.RBRACKET, 0); }
		public IdentifierListContext identifierList() {
			return getRuleContext(IdentifierListContext.class,0);
		}
		public TerminalNode CONTROLLERS() { return getToken(FlowaidDSLParser.CONTROLLERS, 0); }
		public TerminalNode ENTITIES() { return getToken(FlowaidDSLParser.ENTITIES, 0); }
		public ModulePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterModuleProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitModuleProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitModuleProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModulePropertyContext moduleProperty() throws RecognitionException {
		ModulePropertyContext _localctx = new ModulePropertyContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_moduleProperty);
		int _la;
		try {
			setState(174);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DESCRIPTION:
				enterOuterAlt(_localctx, 1);
				{
				setState(150);
				match(DESCRIPTION);
				setState(151);
				match(COLON);
				setState(152);
				match(StringLiteral);
				}
				break;
			case SERVICES:
				enterOuterAlt(_localctx, 2);
				{
				setState(153);
				match(SERVICES);
				setState(154);
				match(COLON);
				setState(155);
				match(LBRACKET);
				setState(157);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(156);
					identifierList();
					}
				}

				setState(159);
				match(RBRACKET);
				}
				break;
			case CONTROLLERS:
				enterOuterAlt(_localctx, 3);
				{
				setState(160);
				match(CONTROLLERS);
				setState(161);
				match(COLON);
				setState(162);
				match(LBRACKET);
				setState(164);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(163);
					identifierList();
					}
				}

				setState(166);
				match(RBRACKET);
				}
				break;
			case ENTITIES:
				enterOuterAlt(_localctx, 4);
				{
				setState(167);
				match(ENTITIES);
				setState(168);
				match(COLON);
				setState(169);
				match(LBRACKET);
				setState(171);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(170);
					identifierList();
					}
				}

				setState(173);
				match(RBRACKET);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierListContext extends ParserRuleContext {
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlowaidDSLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlowaidDSLParser.COMMA, i);
		}
		public IdentifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterIdentifierList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitIdentifierList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitIdentifierList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierListContext identifierList() throws RecognitionException {
		IdentifierListContext _localctx = new IdentifierListContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_identifierList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(176);
			match(Identifier);
			setState(181);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(177);
					match(COMMA);
					setState(178);
					match(Identifier);
					}
					} 
				}
				setState(183);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			setState(185);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(184);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceFileContext extends ParserRuleContext {
		public TerminalNode SERVICE() { return getToken(FlowaidDSLParser.SERVICE, 0); }
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(FlowaidDSLParser.EXTENDS, 0); }
		public ServiceBodyContext serviceBody() {
			return getRuleContext(ServiceBodyContext.class,0);
		}
		public ServiceFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterServiceFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitServiceFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitServiceFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceFileContext serviceFile() throws RecognitionException {
		ServiceFileContext _localctx = new ServiceFileContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_serviceFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			match(SERVICE);
			setState(188);
			match(Identifier);
			setState(191);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(189);
				match(EXTENDS);
				setState(190);
				match(Identifier);
				}
			}

			setState(193);
			match(LBRACE);
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==METHOD || _la==DESCRIPTION) {
				{
				setState(194);
				serviceBody();
				}
			}

			setState(197);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceBodyContext extends ParserRuleContext {
		public List<ServicePropertyContext> serviceProperty() {
			return getRuleContexts(ServicePropertyContext.class);
		}
		public ServicePropertyContext serviceProperty(int i) {
			return getRuleContext(ServicePropertyContext.class,i);
		}
		public List<MethodDeclarationContext> methodDeclaration() {
			return getRuleContexts(MethodDeclarationContext.class);
		}
		public MethodDeclarationContext methodDeclaration(int i) {
			return getRuleContext(MethodDeclarationContext.class,i);
		}
		public ServiceBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterServiceBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitServiceBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitServiceBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceBodyContext serviceBody() throws RecognitionException {
		ServiceBodyContext _localctx = new ServiceBodyContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_serviceBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(201); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(201);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DESCRIPTION:
					{
					setState(199);
					serviceProperty();
					}
					break;
				case METHOD:
					{
					setState(200);
					methodDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(203); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==METHOD || _la==DESCRIPTION );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServicePropertyContext extends ParserRuleContext {
		public ServicePropertyContentContext servicePropertyContent() {
			return getRuleContext(ServicePropertyContentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public ServicePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterServiceProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitServiceProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitServiceProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServicePropertyContext serviceProperty() throws RecognitionException {
		ServicePropertyContext _localctx = new ServicePropertyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_serviceProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(205);
			servicePropertyContent();
			setState(206);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServicePropertyContentContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public ServicePropertyContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_servicePropertyContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterServicePropertyContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitServicePropertyContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitServicePropertyContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServicePropertyContentContext servicePropertyContent() throws RecognitionException {
		ServicePropertyContentContext _localctx = new ServicePropertyContentContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_servicePropertyContent);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(208);
			descriptionProperty();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ControllerFileContext extends ParserRuleContext {
		public TerminalNode CONTROLLER() { return getToken(FlowaidDSLParser.CONTROLLER, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public ControllerBodyContext controllerBody() {
			return getRuleContext(ControllerBodyContext.class,0);
		}
		public ControllerFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_controllerFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterControllerFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitControllerFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitControllerFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ControllerFileContext controllerFile() throws RecognitionException {
		ControllerFileContext _localctx = new ControllerFileContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_controllerFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			match(CONTROLLER);
			setState(211);
			match(Identifier);
			setState(212);
			match(LBRACE);
			setState(214);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 77824L) != 0)) {
				{
				setState(213);
				controllerBody();
				}
			}

			setState(216);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ControllerBodyContext extends ParserRuleContext {
		public List<ControllerPropertyContext> controllerProperty() {
			return getRuleContexts(ControllerPropertyContext.class);
		}
		public ControllerPropertyContext controllerProperty(int i) {
			return getRuleContext(ControllerPropertyContext.class,i);
		}
		public List<EndpointDeclarationContext> endpointDeclaration() {
			return getRuleContexts(EndpointDeclarationContext.class);
		}
		public EndpointDeclarationContext endpointDeclaration(int i) {
			return getRuleContext(EndpointDeclarationContext.class,i);
		}
		public ControllerBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_controllerBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterControllerBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitControllerBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitControllerBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ControllerBodyContext controllerBody() throws RecognitionException {
		ControllerBodyContext _localctx = new ControllerBodyContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_controllerBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(220); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(220);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DESCRIPTION:
				case BASEPATH:
					{
					setState(218);
					controllerProperty();
					}
					break;
				case ENDPOINT:
					{
					setState(219);
					endpointDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(222); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 77824L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ControllerPropertyContext extends ParserRuleContext {
		public ControllerPropertyContentContext controllerPropertyContent() {
			return getRuleContext(ControllerPropertyContentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public ControllerPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_controllerProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterControllerProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitControllerProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitControllerProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ControllerPropertyContext controllerProperty() throws RecognitionException {
		ControllerPropertyContext _localctx = new ControllerPropertyContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_controllerProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(224);
			controllerPropertyContent();
			setState(225);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ControllerPropertyContentContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public BasePathPropertyContext basePathProperty() {
			return getRuleContext(BasePathPropertyContext.class,0);
		}
		public ControllerPropertyContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_controllerPropertyContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterControllerPropertyContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitControllerPropertyContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitControllerPropertyContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ControllerPropertyContentContext controllerPropertyContent() throws RecognitionException {
		ControllerPropertyContentContext _localctx = new ControllerPropertyContentContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_controllerPropertyContent);
		try {
			setState(229);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DESCRIPTION:
				enterOuterAlt(_localctx, 1);
				{
				setState(227);
				descriptionProperty();
				}
				break;
			case BASEPATH:
				enterOuterAlt(_localctx, 2);
				{
				setState(228);
				basePathProperty();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BasePathPropertyContext extends ParserRuleContext {
		public TerminalNode BASEPATH() { return getToken(FlowaidDSLParser.BASEPATH, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public TerminalNode StringLiteral() { return getToken(FlowaidDSLParser.StringLiteral, 0); }
		public BasePathPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_basePathProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterBasePathProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitBasePathProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitBasePathProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BasePathPropertyContext basePathProperty() throws RecognitionException {
		BasePathPropertyContext _localctx = new BasePathPropertyContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_basePathProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(231);
			match(BASEPATH);
			setState(232);
			match(COLON);
			setState(233);
			match(StringLiteral);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndpointDeclarationContext extends ParserRuleContext {
		public TerminalNode ENDPOINT() { return getToken(FlowaidDSLParser.ENDPOINT, 0); }
		public TerminalNode HTTP_METHOD() { return getToken(FlowaidDSLParser.HTTP_METHOD, 0); }
		public PathContext path() {
			return getRuleContext(PathContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(FlowaidDSLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(FlowaidDSLParser.RPAREN, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public ReturnTypeContext returnType() {
			return getRuleContext(ReturnTypeContext.class,0);
		}
		public EndpointBlockContext endpointBlock() {
			return getRuleContext(EndpointBlockContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public EndpointDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endpointDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEndpointDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEndpointDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEndpointDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndpointDeclarationContext endpointDeclaration() throws RecognitionException {
		EndpointDeclarationContext _localctx = new EndpointDeclarationContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_endpointDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(235);
			match(ENDPOINT);
			setState(236);
			match(HTTP_METHOD);
			setState(237);
			path();
			setState(238);
			match(LPAREN);
			setState(240);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 27)) & ~0x3f) == 0 && ((1L << (_la - 27)) & 274877906959L) != 0)) {
				{
				setState(239);
				parameterList();
				}
			}

			setState(242);
			match(RPAREN);
			setState(243);
			match(COLON);
			setState(244);
			returnType();
			setState(247);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACE:
				{
				setState(245);
				endpointBlock();
				}
				break;
			case SEMICOLON:
				{
				setState(246);
				match(SEMICOLON);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndpointBlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public EndpointBodyContext endpointBody() {
			return getRuleContext(EndpointBodyContext.class,0);
		}
		public EndpointBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endpointBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEndpointBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEndpointBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEndpointBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndpointBlockContext endpointBlock() throws RecognitionException {
		EndpointBlockContext _localctx = new EndpointBlockContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_endpointBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(LBRACE);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DESCRIPTION || _la==DELEGATES) {
				{
				setState(250);
				endpointBody();
				}
			}

			setState(253);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndpointBodyContext extends ParserRuleContext {
		public List<EndpointPropertyContext> endpointProperty() {
			return getRuleContexts(EndpointPropertyContext.class);
		}
		public EndpointPropertyContext endpointProperty(int i) {
			return getRuleContext(EndpointPropertyContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(FlowaidDSLParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(FlowaidDSLParser.SEMICOLON, i);
		}
		public EndpointBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endpointBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEndpointBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEndpointBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEndpointBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndpointBodyContext endpointBody() throws RecognitionException {
		EndpointBodyContext _localctx = new EndpointBodyContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_endpointBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(258); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(255);
				endpointProperty();
				setState(256);
				match(SEMICOLON);
				}
				}
				setState(260); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==DESCRIPTION || _la==DELEGATES );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndpointPropertyContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public DelegatesPropertyContext delegatesProperty() {
			return getRuleContext(DelegatesPropertyContext.class,0);
		}
		public EndpointPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endpointProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEndpointProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEndpointProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEndpointProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndpointPropertyContext endpointProperty() throws RecognitionException {
		EndpointPropertyContext _localctx = new EndpointPropertyContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_endpointProperty);
		try {
			setState(264);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DESCRIPTION:
				enterOuterAlt(_localctx, 1);
				{
				setState(262);
				descriptionProperty();
				}
				break;
			case DELEGATES:
				enterOuterAlt(_localctx, 2);
				{
				setState(263);
				delegatesProperty();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DelegatesPropertyContext extends ParserRuleContext {
		public TerminalNode DELEGATES() { return getToken(FlowaidDSLParser.DELEGATES, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public DelegateReferenceContext delegateReference() {
			return getRuleContext(DelegateReferenceContext.class,0);
		}
		public DelegatesPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_delegatesProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterDelegatesProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitDelegatesProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitDelegatesProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DelegatesPropertyContext delegatesProperty() throws RecognitionException {
		DelegatesPropertyContext _localctx = new DelegatesPropertyContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_delegatesProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(266);
			match(DELEGATES);
			setState(267);
			match(COLON);
			setState(268);
			delegateReference();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DelegateReferenceContext extends ParserRuleContext {
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public TerminalNode DOT() { return getToken(FlowaidDSLParser.DOT, 0); }
		public DelegateReferenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_delegateReference; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterDelegateReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitDelegateReference(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitDelegateReference(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DelegateReferenceContext delegateReference() throws RecognitionException {
		DelegateReferenceContext _localctx = new DelegateReferenceContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_delegateReference);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			match(Identifier);
			setState(271);
			match(DOT);
			setState(272);
			match(Identifier);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EntityFileContext extends ParserRuleContext {
		public TerminalNode ENTITY() { return getToken(FlowaidDSLParser.ENTITY, 0); }
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public InlineEntityContext inlineEntity() {
			return getRuleContext(InlineEntityContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(FlowaidDSLParser.EXTENDS, 0); }
		public EntityFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_entityFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEntityFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEntityFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEntityFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EntityFileContext entityFile() throws RecognitionException {
		EntityFileContext _localctx = new EntityFileContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_entityFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(274);
			match(ENTITY);
			setState(275);
			match(Identifier);
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(276);
				match(EXTENDS);
				setState(277);
				match(Identifier);
				}
			}

			setState(280);
			inlineEntity();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumFileContext extends ParserRuleContext {
		public TerminalNode ENUM() { return getToken(FlowaidDSLParser.ENUM, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public InlineEnumContext inlineEnum() {
			return getRuleContext(InlineEnumContext.class,0);
		}
		public EnumFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEnumFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEnumFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEnumFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumFileContext enumFile() throws RecognitionException {
		EnumFileContext _localctx = new EnumFileContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_enumFile);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(282);
			match(ENUM);
			setState(283);
			match(Identifier);
			setState(284);
			inlineEnum();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UtilFileContext extends ParserRuleContext {
		public TerminalNode UTIL() { return getToken(FlowaidDSLParser.UTIL, 0); }
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(FlowaidDSLParser.EXTENDS, 0); }
		public UtilBodyContext utilBody() {
			return getRuleContext(UtilBodyContext.class,0);
		}
		public UtilFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_utilFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterUtilFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitUtilFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitUtilFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UtilFileContext utilFile() throws RecognitionException {
		UtilFileContext _localctx = new UtilFileContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_utilFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(286);
			match(UTIL);
			setState(287);
			match(Identifier);
			setState(290);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(288);
				match(EXTENDS);
				setState(289);
				match(Identifier);
				}
			}

			setState(292);
			match(LBRACE);
			setState(294);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==METHOD || _la==DESCRIPTION) {
				{
				setState(293);
				utilBody();
				}
			}

			setState(296);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UtilBodyContext extends ParserRuleContext {
		public List<UtilPropertyContext> utilProperty() {
			return getRuleContexts(UtilPropertyContext.class);
		}
		public UtilPropertyContext utilProperty(int i) {
			return getRuleContext(UtilPropertyContext.class,i);
		}
		public List<MethodDeclarationContext> methodDeclaration() {
			return getRuleContexts(MethodDeclarationContext.class);
		}
		public MethodDeclarationContext methodDeclaration(int i) {
			return getRuleContext(MethodDeclarationContext.class,i);
		}
		public UtilBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_utilBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterUtilBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitUtilBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitUtilBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UtilBodyContext utilBody() throws RecognitionException {
		UtilBodyContext _localctx = new UtilBodyContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_utilBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(300); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(300);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DESCRIPTION:
					{
					setState(298);
					utilProperty();
					}
					break;
				case METHOD:
					{
					setState(299);
					methodDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(302); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==METHOD || _la==DESCRIPTION );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UtilPropertyContext extends ParserRuleContext {
		public UtilPropertyContentContext utilPropertyContent() {
			return getRuleContext(UtilPropertyContentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public UtilPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_utilProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterUtilProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitUtilProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitUtilProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UtilPropertyContext utilProperty() throws RecognitionException {
		UtilPropertyContext _localctx = new UtilPropertyContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_utilProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(304);
			utilPropertyContent();
			setState(305);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UtilPropertyContentContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public UtilPropertyContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_utilPropertyContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterUtilPropertyContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitUtilPropertyContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitUtilPropertyContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UtilPropertyContentContext utilPropertyContent() throws RecognitionException {
		UtilPropertyContentContext _localctx = new UtilPropertyContentContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_utilPropertyContent);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(307);
			descriptionProperty();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentFileContext extends ParserRuleContext {
		public TerminalNode COMPONENT() { return getToken(FlowaidDSLParser.COMPONENT, 0); }
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(FlowaidDSLParser.EXTENDS, 0); }
		public ComponentBodyContext componentBody() {
			return getRuleContext(ComponentBodyContext.class,0);
		}
		public ComponentFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentFile; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterComponentFile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitComponentFile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitComponentFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentFileContext componentFile() throws RecognitionException {
		ComponentFileContext _localctx = new ComponentFileContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_componentFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			match(COMPONENT);
			setState(310);
			match(Identifier);
			setState(313);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(311);
				match(EXTENDS);
				setState(312);
				match(Identifier);
				}
			}

			setState(315);
			match(LBRACE);
			setState(317);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==METHOD || _la==DESCRIPTION) {
				{
				setState(316);
				componentBody();
				}
			}

			setState(319);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyContext extends ParserRuleContext {
		public List<ComponentPropertyContext> componentProperty() {
			return getRuleContexts(ComponentPropertyContext.class);
		}
		public ComponentPropertyContext componentProperty(int i) {
			return getRuleContext(ComponentPropertyContext.class,i);
		}
		public List<MethodDeclarationContext> methodDeclaration() {
			return getRuleContexts(MethodDeclarationContext.class);
		}
		public MethodDeclarationContext methodDeclaration(int i) {
			return getRuleContext(MethodDeclarationContext.class,i);
		}
		public ComponentBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterComponentBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitComponentBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitComponentBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentBodyContext componentBody() throws RecognitionException {
		ComponentBodyContext _localctx = new ComponentBodyContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_componentBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(323); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(323);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DESCRIPTION:
					{
					setState(321);
					componentProperty();
					}
					break;
				case METHOD:
					{
					setState(322);
					methodDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(325); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==METHOD || _la==DESCRIPTION );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentPropertyContext extends ParserRuleContext {
		public ComponentPropertyContentContext componentPropertyContent() {
			return getRuleContext(ComponentPropertyContentContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public ComponentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterComponentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitComponentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitComponentProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropertyContext componentProperty() throws RecognitionException {
		ComponentPropertyContext _localctx = new ComponentPropertyContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_componentProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			componentPropertyContent();
			setState(328);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentPropertyContentContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public ComponentPropertyContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentPropertyContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterComponentPropertyContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitComponentPropertyContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitComponentPropertyContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropertyContentContext componentPropertyContent() throws RecognitionException {
		ComponentPropertyContentContext _localctx = new ComponentPropertyContentContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_componentPropertyContent);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(330);
			descriptionProperty();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclarationContext extends ParserRuleContext {
		public TerminalNode METHOD() { return getToken(FlowaidDSLParser.METHOD, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode LPAREN() { return getToken(FlowaidDSLParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(FlowaidDSLParser.RPAREN, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public ReturnTypeContext returnType() {
			return getRuleContext(ReturnTypeContext.class,0);
		}
		public MethodBlockContext methodBlock() {
			return getRuleContext(MethodBlockContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(FlowaidDSLParser.SEMICOLON, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public MethodDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterMethodDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitMethodDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitMethodDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDeclarationContext methodDeclaration() throws RecognitionException {
		MethodDeclarationContext _localctx = new MethodDeclarationContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_methodDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(332);
			match(METHOD);
			setState(333);
			match(Identifier);
			setState(334);
			match(LPAREN);
			setState(336);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 27)) & ~0x3f) == 0 && ((1L << (_la - 27)) & 274877906959L) != 0)) {
				{
				setState(335);
				parameterList();
				}
			}

			setState(338);
			match(RPAREN);
			setState(339);
			match(COLON);
			setState(340);
			returnType();
			setState(343);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACE:
				{
				setState(341);
				methodBlock();
				}
				break;
			case SEMICOLON:
				{
				setState(342);
				match(SEMICOLON);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodBlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public MethodBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterMethodBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitMethodBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitMethodBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodBlockContext methodBlock() throws RecognitionException {
		MethodBlockContext _localctx = new MethodBlockContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_methodBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(345);
			match(LBRACE);
			setState(347);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8413184L) != 0)) {
				{
				setState(346);
				methodBody();
				}
			}

			setState(349);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodBodyContext extends ParserRuleContext {
		public List<MethodPropertyContext> methodProperty() {
			return getRuleContexts(MethodPropertyContext.class);
		}
		public MethodPropertyContext methodProperty(int i) {
			return getRuleContext(MethodPropertyContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(FlowaidDSLParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(FlowaidDSLParser.SEMICOLON, i);
		}
		public MethodBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterMethodBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitMethodBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitMethodBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodBodyContext methodBody() throws RecognitionException {
		MethodBodyContext _localctx = new MethodBodyContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_methodBody);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(351);
			methodProperty();
			setState(356);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(352);
					match(SEMICOLON);
					setState(353);
					methodProperty();
					}
					} 
				}
				setState(358);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
			}
			setState(360);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMICOLON) {
				{
				setState(359);
				match(SEMICOLON);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodPropertyContext extends ParserRuleContext {
		public DescriptionPropertyContext descriptionProperty() {
			return getRuleContext(DescriptionPropertyContext.class,0);
		}
		public BusinessPropertyContext businessProperty() {
			return getRuleContext(BusinessPropertyContext.class,0);
		}
		public CallsPropertyContext callsProperty() {
			return getRuleContext(CallsPropertyContext.class,0);
		}
		public MethodPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterMethodProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitMethodProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitMethodProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodPropertyContext methodProperty() throws RecognitionException {
		MethodPropertyContext _localctx = new MethodPropertyContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_methodProperty);
		try {
			setState(365);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DESCRIPTION:
				enterOuterAlt(_localctx, 1);
				{
				setState(362);
				descriptionProperty();
				}
				break;
			case BUSINESS:
				enterOuterAlt(_localctx, 2);
				{
				setState(363);
				businessProperty();
				}
				break;
			case CALLS:
				enterOuterAlt(_localctx, 3);
				{
				setState(364);
				callsProperty();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlowaidDSLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlowaidDSLParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_parameterList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			parameter();
			setState(372);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(368);
					match(COMMA);
					setState(369);
					parameter();
					}
					} 
				}
				setState(374);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			}
			setState(376);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(375);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public ParameterTypeContext parameterType() {
			return getRuleContext(ParameterTypeContext.class,0);
		}
		public ParameterAnnotationContext parameterAnnotation() {
			return getRuleContext(ParameterAnnotationContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(FlowaidDSLParser.ASSIGN, 0); }
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(379);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013265920L) != 0)) {
				{
				setState(378);
				parameterAnnotation();
				}
			}

			setState(381);
			match(Identifier);
			setState(382);
			match(COLON);
			setState(383);
			parameterType();
			setState(386);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(384);
				match(ASSIGN);
				setState(385);
				literal();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterAnnotationContext extends ParserRuleContext {
		public TerminalNode PATH_VARIABLE() { return getToken(FlowaidDSLParser.PATH_VARIABLE, 0); }
		public TerminalNode REQUEST_PARAM() { return getToken(FlowaidDSLParser.REQUEST_PARAM, 0); }
		public TerminalNode REQUEST_BODY() { return getToken(FlowaidDSLParser.REQUEST_BODY, 0); }
		public TerminalNode REQUEST_HEADER() { return getToken(FlowaidDSLParser.REQUEST_HEADER, 0); }
		public ParameterAnnotationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterAnnotation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterParameterAnnotation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitParameterAnnotation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitParameterAnnotation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterAnnotationContext parameterAnnotation() throws RecognitionException {
		ParameterAnnotationContext _localctx = new ParameterAnnotationContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_parameterAnnotation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(388);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013265920L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterTypeContext extends ParserRuleContext {
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public EntityTypeContext entityType() {
			return getRuleContext(EntityTypeContext.class,0);
		}
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public ArrayTypeContext arrayType() {
			return getRuleContext(ArrayTypeContext.class,0);
		}
		public InlineEntityContext inlineEntity() {
			return getRuleContext(InlineEntityContext.class,0);
		}
		public InlineEnumContext inlineEnum() {
			return getRuleContext(InlineEnumContext.class,0);
		}
		public ParameterTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterParameterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitParameterType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitParameterType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterTypeContext parameterType() throws RecognitionException {
		ParameterTypeContext _localctx = new ParameterTypeContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_parameterType);
		try {
			setState(396);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(390);
				primitiveType();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(391);
				entityType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(392);
				genericType();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(393);
				arrayType();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(394);
				inlineEntity();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(395);
				inlineEnum();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnTypeContext extends ParserRuleContext {
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public EntityTypeContext entityType() {
			return getRuleContext(EntityTypeContext.class,0);
		}
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public ArrayTypeContext arrayType() {
			return getRuleContext(ArrayTypeContext.class,0);
		}
		public InlineEntityContext inlineEntity() {
			return getRuleContext(InlineEntityContext.class,0);
		}
		public InlineEnumContext inlineEnum() {
			return getRuleContext(InlineEnumContext.class,0);
		}
		public TerminalNode VOID() { return getToken(FlowaidDSLParser.VOID, 0); }
		public ReturnTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterReturnType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitReturnType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitReturnType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnTypeContext returnType() throws RecognitionException {
		ReturnTypeContext _localctx = new ReturnTypeContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_returnType);
		try {
			setState(405);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(398);
				primitiveType();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(399);
				entityType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(400);
				genericType();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(401);
				arrayType();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(402);
				inlineEntity();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(403);
				inlineEnum();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(404);
				match(VOID);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimitiveTypeContext extends ParserRuleContext {
		public TerminalNode TSTRING() { return getToken(FlowaidDSLParser.TSTRING, 0); }
		public TerminalNode TLONG() { return getToken(FlowaidDSLParser.TLONG, 0); }
		public TerminalNode TINTEGER() { return getToken(FlowaidDSLParser.TINTEGER, 0); }
		public TerminalNode TBOOLEAN() { return getToken(FlowaidDSLParser.TBOOLEAN, 0); }
		public TerminalNode TDOUBLE() { return getToken(FlowaidDSLParser.TDOUBLE, 0); }
		public TerminalNode TFLOAT() { return getToken(FlowaidDSLParser.TFLOAT, 0); }
		public TerminalNode TBIGDECIMAL() { return getToken(FlowaidDSLParser.TBIGDECIMAL, 0); }
		public TerminalNode TLOCALDATE() { return getToken(FlowaidDSLParser.TLOCALDATE, 0); }
		public TerminalNode TLOCALDATETIME() { return getToken(FlowaidDSLParser.TLOCALDATETIME, 0); }
		public TerminalNode TLOCALTIME() { return getToken(FlowaidDSLParser.TLOCALTIME, 0); }
		public TerminalNode TDATE() { return getToken(FlowaidDSLParser.TDATE, 0); }
		public TerminalNode TOBJECT() { return getToken(FlowaidDSLParser.TOBJECT, 0); }
		public PrimitiveTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primitiveType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterPrimitiveType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitPrimitiveType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitPrimitiveType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimitiveTypeContext primitiveType() throws RecognitionException {
		PrimitiveTypeContext _localctx = new PrimitiveTypeContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_primitiveType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(407);
			_la = _input.LA(1);
			if ( !(((((_la - 53)) & ~0x3f) == 0 && ((1L << (_la - 53)) & 4095L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EntityTypeContext extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public EntityTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_entityType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEntityType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEntityType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEntityType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EntityTypeContext entityType() throws RecognitionException {
		EntityTypeContext _localctx = new EntityTypeContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_entityType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409);
			match(Identifier);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GenericTypeContext extends ParserRuleContext {
		public ListSetGenericContext listSetGeneric() {
			return getRuleContext(ListSetGenericContext.class,0);
		}
		public MapGenericContext mapGeneric() {
			return getRuleContext(MapGenericContext.class,0);
		}
		public WildcardContext wildcard() {
			return getRuleContext(WildcardContext.class,0);
		}
		public GenericTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_genericType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterGenericType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitGenericType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitGenericType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GenericTypeContext genericType() throws RecognitionException {
		GenericTypeContext _localctx = new GenericTypeContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_genericType);
		try {
			setState(414);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LIST:
			case SET:
				enterOuterAlt(_localctx, 1);
				{
				setState(411);
				listSetGeneric();
				}
				break;
			case MAP:
				enterOuterAlt(_localctx, 2);
				{
				setState(412);
				mapGeneric();
				}
				break;
			case QUESTION:
				enterOuterAlt(_localctx, 3);
				{
				setState(413);
				wildcard();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListSetGenericContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(FlowaidDSLParser.LT, 0); }
		public TypeArgumentContext typeArgument() {
			return getRuleContext(TypeArgumentContext.class,0);
		}
		public TerminalNode GT() { return getToken(FlowaidDSLParser.GT, 0); }
		public TerminalNode LIST() { return getToken(FlowaidDSLParser.LIST, 0); }
		public TerminalNode SET() { return getToken(FlowaidDSLParser.SET, 0); }
		public ListSetGenericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listSetGeneric; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterListSetGeneric(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitListSetGeneric(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitListSetGeneric(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListSetGenericContext listSetGeneric() throws RecognitionException {
		ListSetGenericContext _localctx = new ListSetGenericContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_listSetGeneric);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(416);
			_la = _input.LA(1);
			if ( !(_la==LIST || _la==SET) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(417);
			match(LT);
			setState(418);
			typeArgument();
			setState(419);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MapGenericContext extends ParserRuleContext {
		public TerminalNode MAP() { return getToken(FlowaidDSLParser.MAP, 0); }
		public TerminalNode LT() { return getToken(FlowaidDSLParser.LT, 0); }
		public List<TypeArgumentContext> typeArgument() {
			return getRuleContexts(TypeArgumentContext.class);
		}
		public TypeArgumentContext typeArgument(int i) {
			return getRuleContext(TypeArgumentContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(FlowaidDSLParser.COMMA, 0); }
		public TerminalNode GT() { return getToken(FlowaidDSLParser.GT, 0); }
		public MapGenericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mapGeneric; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterMapGeneric(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitMapGeneric(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitMapGeneric(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MapGenericContext mapGeneric() throws RecognitionException {
		MapGenericContext _localctx = new MapGenericContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_mapGeneric);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(421);
			match(MAP);
			setState(422);
			match(LT);
			setState(423);
			typeArgument();
			setState(424);
			match(COMMA);
			setState(425);
			typeArgument();
			setState(426);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeArgumentContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public WildcardContext wildcard() {
			return getRuleContext(WildcardContext.class,0);
		}
		public TypeArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeArgument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterTypeArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitTypeArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitTypeArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeArgumentContext typeArgument() throws RecognitionException {
		TypeArgumentContext _localctx = new TypeArgumentContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_typeArgument);
		try {
			setState(430);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(428);
				type();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(429);
				wildcard();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WildcardContext extends ParserRuleContext {
		public TerminalNode QUESTION() { return getToken(FlowaidDSLParser.QUESTION, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(FlowaidDSLParser.EXTENDS, 0); }
		public TerminalNode SUPER() { return getToken(FlowaidDSLParser.SUPER, 0); }
		public WildcardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_wildcard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterWildcard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitWildcard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitWildcard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WildcardContext wildcard() throws RecognitionException {
		WildcardContext _localctx = new WildcardContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_wildcard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(432);
			match(QUESTION);
			setState(434);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SUPER || _la==EXTENDS) {
				{
				setState(433);
				_la = _input.LA(1);
				if ( !(_la==SUPER || _la==EXTENDS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(436);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayTypeContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(FlowaidDSLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(FlowaidDSLParser.RBRACKET, 0); }
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public EntityTypeContext entityType() {
			return getRuleContext(EntityTypeContext.class,0);
		}
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public ArrayTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterArrayType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitArrayType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitArrayType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayTypeContext arrayType() throws RecognitionException {
		ArrayTypeContext _localctx = new ArrayTypeContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_arrayType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(441);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				{
				setState(438);
				primitiveType();
				}
				break;
			case 2:
				{
				setState(439);
				entityType();
				}
				break;
			case 3:
				{
				setState(440);
				match(Identifier);
				}
				break;
			}
			setState(443);
			match(LBRACKET);
			setState(444);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InlineEntityContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public FieldDeclarationListContext fieldDeclarationList() {
			return getRuleContext(FieldDeclarationListContext.class,0);
		}
		public InlineEntityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inlineEntity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterInlineEntity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitInlineEntity(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitInlineEntity(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InlineEntityContext inlineEntity() throws RecognitionException {
		InlineEntityContext _localctx = new InlineEntityContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_inlineEntity);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(447);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(446);
				match(Identifier);
				}
			}

			setState(449);
			match(LBRACE);
			setState(451);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(450);
				fieldDeclarationList();
				}
			}

			setState(453);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InlineEnumContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(FlowaidDSLParser.LBRACKET, 0); }
		public EnumValueListContext enumValueList() {
			return getRuleContext(EnumValueListContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(FlowaidDSLParser.RBRACKET, 0); }
		public InlineEnumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inlineEnum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterInlineEnum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitInlineEnum(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitInlineEnum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InlineEnumContext inlineEnum() throws RecognitionException {
		InlineEnumContext _localctx = new InlineEnumContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_inlineEnum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(455);
			match(LBRACKET);
			setState(456);
			enumValueList();
			setState(457);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumValueListContext extends ParserRuleContext {
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlowaidDSLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlowaidDSLParser.COMMA, i);
		}
		public EnumValueListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumValueList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterEnumValueList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitEnumValueList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitEnumValueList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumValueListContext enumValueList() throws RecognitionException {
		EnumValueListContext _localctx = new EnumValueListContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_enumValueList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(459);
			match(Identifier);
			setState(464);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(460);
					match(COMMA);
					setState(461);
					match(Identifier);
					}
					} 
				}
				setState(466);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			}
			setState(468);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(467);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldDeclarationListContext extends ParserRuleContext {
		public List<FieldDeclarationContext> fieldDeclaration() {
			return getRuleContexts(FieldDeclarationContext.class);
		}
		public FieldDeclarationContext fieldDeclaration(int i) {
			return getRuleContext(FieldDeclarationContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(FlowaidDSLParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(FlowaidDSLParser.SEMICOLON, i);
		}
		public FieldDeclarationListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldDeclarationList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterFieldDeclarationList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitFieldDeclarationList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitFieldDeclarationList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldDeclarationListContext fieldDeclarationList() throws RecognitionException {
		FieldDeclarationListContext _localctx = new FieldDeclarationListContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_fieldDeclarationList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(473); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(470);
				fieldDeclaration();
				setState(471);
				match(SEMICOLON);
				}
				}
				setState(475); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Identifier );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldDeclarationContext extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public FieldTypeContext fieldType() {
			return getRuleContext(FieldTypeContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(FlowaidDSLParser.ASSIGN, 0); }
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public FieldDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterFieldDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitFieldDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitFieldDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldDeclarationContext fieldDeclaration() throws RecognitionException {
		FieldDeclarationContext _localctx = new FieldDeclarationContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_fieldDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(477);
			match(Identifier);
			setState(478);
			match(COLON);
			setState(479);
			fieldType();
			setState(482);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(480);
				match(ASSIGN);
				setState(481);
				literal();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldTypeContext extends ParserRuleContext {
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public EntityTypeContext entityType() {
			return getRuleContext(EntityTypeContext.class,0);
		}
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public ArrayTypeContext arrayType() {
			return getRuleContext(ArrayTypeContext.class,0);
		}
		public InlineEntityContext inlineEntity() {
			return getRuleContext(InlineEntityContext.class,0);
		}
		public InlineEnumContext inlineEnum() {
			return getRuleContext(InlineEnumContext.class,0);
		}
		public FieldTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterFieldType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitFieldType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitFieldType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldTypeContext fieldType() throws RecognitionException {
		FieldTypeContext _localctx = new FieldTypeContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_fieldType);
		try {
			setState(490);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,53,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(484);
				primitiveType();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(485);
				entityType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(486);
				genericType();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(487);
				arrayType();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(488);
				inlineEntity();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(489);
				inlineEnum();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public EntityTypeContext entityType() {
			return getRuleContext(EntityTypeContext.class,0);
		}
		public GenericTypeContext genericType() {
			return getRuleContext(GenericTypeContext.class,0);
		}
		public ArrayTypeContext arrayType() {
			return getRuleContext(ArrayTypeContext.class,0);
		}
		public InlineEntityContext inlineEntity() {
			return getRuleContext(InlineEntityContext.class,0);
		}
		public InlineEnumContext inlineEnum() {
			return getRuleContext(InlineEnumContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_type);
		try {
			setState(498);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,54,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(492);
				primitiveType();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(493);
				entityType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(494);
				genericType();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(495);
				arrayType();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(496);
				inlineEntity();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(497);
				inlineEnum();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DescriptionPropertyContext extends ParserRuleContext {
		public TerminalNode DESCRIPTION() { return getToken(FlowaidDSLParser.DESCRIPTION, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public TerminalNode StringLiteral() { return getToken(FlowaidDSLParser.StringLiteral, 0); }
		public DescriptionPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_descriptionProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterDescriptionProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitDescriptionProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitDescriptionProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DescriptionPropertyContext descriptionProperty() throws RecognitionException {
		DescriptionPropertyContext _localctx = new DescriptionPropertyContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_descriptionProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			match(DESCRIPTION);
			setState(501);
			match(COLON);
			setState(502);
			match(StringLiteral);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BusinessPropertyContext extends ParserRuleContext {
		public TerminalNode BUSINESS() { return getToken(FlowaidDSLParser.BUSINESS, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public TerminalNode StringLiteral() { return getToken(FlowaidDSLParser.StringLiteral, 0); }
		public BusinessPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_businessProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterBusinessProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitBusinessProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitBusinessProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BusinessPropertyContext businessProperty() throws RecognitionException {
		BusinessPropertyContext _localctx = new BusinessPropertyContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_businessProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(504);
			match(BUSINESS);
			setState(505);
			match(COLON);
			setState(506);
			match(StringLiteral);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallsPropertyContext extends ParserRuleContext {
		public TerminalNode CALLS() { return getToken(FlowaidDSLParser.CALLS, 0); }
		public TerminalNode COLON() { return getToken(FlowaidDSLParser.COLON, 0); }
		public TerminalNode LBRACKET() { return getToken(FlowaidDSLParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(FlowaidDSLParser.RBRACKET, 0); }
		public CallReferenceListContext callReferenceList() {
			return getRuleContext(CallReferenceListContext.class,0);
		}
		public CallsPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callsProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterCallsProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitCallsProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitCallsProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CallsPropertyContext callsProperty() throws RecognitionException {
		CallsPropertyContext _localctx = new CallsPropertyContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_callsProperty);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(508);
			match(CALLS);
			setState(509);
			match(COLON);
			setState(510);
			match(LBRACKET);
			setState(512);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(511);
				callReferenceList();
				}
			}

			setState(514);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallReferenceListContext extends ParserRuleContext {
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(FlowaidDSLParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(FlowaidDSLParser.COMMA, i);
		}
		public CallReferenceListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callReferenceList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterCallReferenceList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitCallReferenceList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitCallReferenceList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CallReferenceListContext callReferenceList() throws RecognitionException {
		CallReferenceListContext _localctx = new CallReferenceListContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_callReferenceList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(516);
			match(Identifier);
			setState(521);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,56,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(517);
					match(COMMA);
					setState(518);
					match(Identifier);
					}
					} 
				}
				setState(523);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,56,_ctx);
			}
			setState(525);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(524);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PathContext extends ParserRuleContext {
		public List<TerminalNode> SLASH() { return getTokens(FlowaidDSLParser.SLASH); }
		public TerminalNode SLASH(int i) {
			return getToken(FlowaidDSLParser.SLASH, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(FlowaidDSLParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(FlowaidDSLParser.Identifier, i);
		}
		public List<PathSegmentContext> pathSegment() {
			return getRuleContexts(PathSegmentContext.class);
		}
		public PathSegmentContext pathSegment(int i) {
			return getRuleContext(PathSegmentContext.class,i);
		}
		public PathContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_path; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterPath(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitPath(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitPath(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PathContext path() throws RecognitionException {
		PathContext _localctx = new PathContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_path);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(527);
			match(SLASH);
			setState(530);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				{
				setState(528);
				match(Identifier);
				}
				break;
			case LBRACE:
				{
				setState(529);
				pathSegment();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(539);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SLASH) {
				{
				{
				setState(532);
				match(SLASH);
				setState(535);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Identifier:
					{
					setState(533);
					match(Identifier);
					}
					break;
				case LBRACE:
					{
					setState(534);
					pathSegment();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				}
				setState(541);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PathSegmentContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(FlowaidDSLParser.LBRACE, 0); }
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public TerminalNode RBRACE() { return getToken(FlowaidDSLParser.RBRACE, 0); }
		public PathSegmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pathSegment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterPathSegment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitPathSegment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitPathSegment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PathSegmentContext pathSegment() throws RecognitionException {
		PathSegmentContext _localctx = new PathSegmentContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_pathSegment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(542);
			match(LBRACE);
			setState(543);
			match(Identifier);
			setState(544);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode StringLiteral() { return getToken(FlowaidDSLParser.StringLiteral, 0); }
		public TerminalNode NumberLiteral() { return getToken(FlowaidDSLParser.NumberLiteral, 0); }
		public BooleanLiteralContext booleanLiteral() {
			return getRuleContext(BooleanLiteralContext.class,0);
		}
		public NullLiteralContext nullLiteral() {
			return getRuleContext(NullLiteralContext.class,0);
		}
		public TerminalNode Identifier() { return getToken(FlowaidDSLParser.Identifier, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_literal);
		try {
			setState(551);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case StringLiteral:
				enterOuterAlt(_localctx, 1);
				{
				setState(546);
				match(StringLiteral);
				}
				break;
			case NumberLiteral:
				enterOuterAlt(_localctx, 2);
				{
				setState(547);
				match(NumberLiteral);
				}
				break;
			case TRUE:
			case FALSE:
				enterOuterAlt(_localctx, 3);
				{
				setState(548);
				booleanLiteral();
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 4);
				{
				setState(549);
				nullLiteral();
				}
				break;
			case Identifier:
				enterOuterAlt(_localctx, 5);
				{
				setState(550);
				match(Identifier);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BooleanLiteralContext extends ParserRuleContext {
		public TerminalNode TRUE() { return getToken(FlowaidDSLParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(FlowaidDSLParser.FALSE, 0); }
		public BooleanLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_booleanLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterBooleanLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitBooleanLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitBooleanLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BooleanLiteralContext booleanLiteral() throws RecognitionException {
		BooleanLiteralContext _localctx = new BooleanLiteralContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_booleanLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(553);
			_la = _input.LA(1);
			if ( !(_la==TRUE || _la==FALSE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NullLiteralContext extends ParserRuleContext {
		public TerminalNode NULL() { return getToken(FlowaidDSLParser.NULL, 0); }
		public NullLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nullLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).enterNullLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FlowaidDSLListener ) ((FlowaidDSLListener)listener).exitNullLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FlowaidDSLVisitor ) return ((FlowaidDSLVisitor<? extends T>)visitor).visitNullLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NullLiteralContext nullLiteral() throws RecognitionException {
		NullLiteralContext _localctx = new NullLiteralContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_nullLiteral);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(555);
			match(NULL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001J\u022e\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0003\u0000\u0086\b\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u008c\b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0004\u0002"+
		"\u0093\b\u0002\u000b\u0002\f\u0002\u0094\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003\u009e"+
		"\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003"+
		"\u0003\u00a5\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0003\u0003\u00ac\b\u0003\u0001\u0003\u0003\u0003\u00af\b\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u00b4\b\u0004\n\u0004"+
		"\f\u0004\u00b7\t\u0004\u0001\u0004\u0003\u0004\u00ba\b\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00c0\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0003\u0005\u00c4\b\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0004\u0006\u00ca\b\u0006\u000b\u0006\f\u0006\u00cb\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0003\t\u00d7\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0004\n\u00dd"+
		"\b\n\u000b\n\f\n\u00de\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0003\f\u00e6\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00f1\b\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00f8"+
		"\b\u000e\u0001\u000f\u0001\u000f\u0003\u000f\u00fc\b\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0004\u0010\u0103\b\u0010"+
		"\u000b\u0010\f\u0010\u0104\u0001\u0011\u0001\u0011\u0003\u0011\u0109\b"+
		"\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0003\u0014\u0117\b\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0003\u0016\u0123\b\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u0127"+
		"\b\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0004\u0017\u012d"+
		"\b\u0017\u000b\u0017\f\u0017\u012e\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0003\u001a\u013a\b\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u013e\b"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0004\u001b\u0144"+
		"\b\u001b\u000b\u001b\f\u001b\u0145\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0003\u001e\u0151\b\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0003\u001e\u0158\b\u001e\u0001\u001f\u0001\u001f\u0003\u001f"+
		"\u015c\b\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0005 \u0163"+
		"\b \n \f \u0166\t \u0001 \u0003 \u0169\b \u0001!\u0001!\u0001!\u0003!"+
		"\u016e\b!\u0001\"\u0001\"\u0001\"\u0005\"\u0173\b\"\n\"\f\"\u0176\t\""+
		"\u0001\"\u0003\"\u0179\b\"\u0001#\u0003#\u017c\b#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0003#\u0183\b#\u0001$\u0001$\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0003%\u018d\b%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0003&\u0196\b&\u0001\'\u0001\'\u0001(\u0001(\u0001)\u0001)\u0001"+
		")\u0003)\u019f\b)\u0001*\u0001*\u0001*\u0001*\u0001*\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001,\u0001,\u0003,\u01af\b,\u0001-\u0001"+
		"-\u0003-\u01b3\b-\u0001-\u0001-\u0001.\u0001.\u0001.\u0003.\u01ba\b.\u0001"+
		".\u0001.\u0001.\u0001/\u0003/\u01c0\b/\u0001/\u0001/\u0003/\u01c4\b/\u0001"+
		"/\u0001/\u00010\u00010\u00010\u00010\u00011\u00011\u00011\u00051\u01cf"+
		"\b1\n1\f1\u01d2\t1\u00011\u00031\u01d5\b1\u00012\u00012\u00012\u00042"+
		"\u01da\b2\u000b2\f2\u01db\u00013\u00013\u00013\u00013\u00013\u00033\u01e3"+
		"\b3\u00014\u00014\u00014\u00014\u00014\u00014\u00034\u01eb\b4\u00015\u0001"+
		"5\u00015\u00015\u00015\u00015\u00035\u01f3\b5\u00016\u00016\u00016\u0001"+
		"6\u00017\u00017\u00017\u00017\u00018\u00018\u00018\u00018\u00038\u0201"+
		"\b8\u00018\u00018\u00019\u00019\u00019\u00059\u0208\b9\n9\f9\u020b\t9"+
		"\u00019\u00039\u020e\b9\u0001:\u0001:\u0001:\u0003:\u0213\b:\u0001:\u0001"+
		":\u0001:\u0003:\u0218\b:\u0005:\u021a\b:\n:\f:\u021d\t:\u0001;\u0001;"+
		"\u0001;\u0001;\u0001<\u0001<\u0001<\u0001<\u0001<\u0003<\u0228\b<\u0001"+
		"=\u0001=\u0001>\u0001>\u0001>\u0000\u0000?\u0000\u0002\u0004\u0006\b\n"+
		"\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.0246"+
		"8:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|\u0000\u0005\u0001\u0000\u001b\u001e"+
		"\u0001\u00005@\u0001\u0000\u0013\u0014\u0001\u0000\u0011\u0012\u0001\u0000"+
		"\u0018\u0019\u024a\u0000\u0085\u0001\u0000\u0000\u0000\u0002\u0087\u0001"+
		"\u0000\u0000\u0000\u0004\u0092\u0001\u0000\u0000\u0000\u0006\u00ae\u0001"+
		"\u0000\u0000\u0000\b\u00b0\u0001\u0000\u0000\u0000\n\u00bb\u0001\u0000"+
		"\u0000\u0000\f\u00c9\u0001\u0000\u0000\u0000\u000e\u00cd\u0001\u0000\u0000"+
		"\u0000\u0010\u00d0\u0001\u0000\u0000\u0000\u0012\u00d2\u0001\u0000\u0000"+
		"\u0000\u0014\u00dc\u0001\u0000\u0000\u0000\u0016\u00e0\u0001\u0000\u0000"+
		"\u0000\u0018\u00e5\u0001\u0000\u0000\u0000\u001a\u00e7\u0001\u0000\u0000"+
		"\u0000\u001c\u00eb\u0001\u0000\u0000\u0000\u001e\u00f9\u0001\u0000\u0000"+
		"\u0000 \u0102\u0001\u0000\u0000\u0000\"\u0108\u0001\u0000\u0000\u0000"+
		"$\u010a\u0001\u0000\u0000\u0000&\u010e\u0001\u0000\u0000\u0000(\u0112"+
		"\u0001\u0000\u0000\u0000*\u011a\u0001\u0000\u0000\u0000,\u011e\u0001\u0000"+
		"\u0000\u0000.\u012c\u0001\u0000\u0000\u00000\u0130\u0001\u0000\u0000\u0000"+
		"2\u0133\u0001\u0000\u0000\u00004\u0135\u0001\u0000\u0000\u00006\u0143"+
		"\u0001\u0000\u0000\u00008\u0147\u0001\u0000\u0000\u0000:\u014a\u0001\u0000"+
		"\u0000\u0000<\u014c\u0001\u0000\u0000\u0000>\u0159\u0001\u0000\u0000\u0000"+
		"@\u015f\u0001\u0000\u0000\u0000B\u016d\u0001\u0000\u0000\u0000D\u016f"+
		"\u0001\u0000\u0000\u0000F\u017b\u0001\u0000\u0000\u0000H\u0184\u0001\u0000"+
		"\u0000\u0000J\u018c\u0001\u0000\u0000\u0000L\u0195\u0001\u0000\u0000\u0000"+
		"N\u0197\u0001\u0000\u0000\u0000P\u0199\u0001\u0000\u0000\u0000R\u019e"+
		"\u0001\u0000\u0000\u0000T\u01a0\u0001\u0000\u0000\u0000V\u01a5\u0001\u0000"+
		"\u0000\u0000X\u01ae\u0001\u0000\u0000\u0000Z\u01b0\u0001\u0000\u0000\u0000"+
		"\\\u01b9\u0001\u0000\u0000\u0000^\u01bf\u0001\u0000\u0000\u0000`\u01c7"+
		"\u0001\u0000\u0000\u0000b\u01cb\u0001\u0000\u0000\u0000d\u01d9\u0001\u0000"+
		"\u0000\u0000f\u01dd\u0001\u0000\u0000\u0000h\u01ea\u0001\u0000\u0000\u0000"+
		"j\u01f2\u0001\u0000\u0000\u0000l\u01f4\u0001\u0000\u0000\u0000n\u01f8"+
		"\u0001\u0000\u0000\u0000p\u01fc\u0001\u0000\u0000\u0000r\u0204\u0001\u0000"+
		"\u0000\u0000t\u020f\u0001\u0000\u0000\u0000v\u021e\u0001\u0000\u0000\u0000"+
		"x\u0227\u0001\u0000\u0000\u0000z\u0229\u0001\u0000\u0000\u0000|\u022b"+
		"\u0001\u0000\u0000\u0000~\u0086\u0003\u0002\u0001\u0000\u007f\u0086\u0003"+
		"\n\u0005\u0000\u0080\u0086\u0003\u0012\t\u0000\u0081\u0086\u0003(\u0014"+
		"\u0000\u0082\u0086\u0003*\u0015\u0000\u0083\u0086\u0003,\u0016\u0000\u0084"+
		"\u0086\u00034\u001a\u0000\u0085~\u0001\u0000\u0000\u0000\u0085\u007f\u0001"+
		"\u0000\u0000\u0000\u0085\u0080\u0001\u0000\u0000\u0000\u0085\u0081\u0001"+
		"\u0000\u0000\u0000\u0085\u0082\u0001\u0000\u0000\u0000\u0085\u0083\u0001"+
		"\u0000\u0000\u0000\u0085\u0084\u0001\u0000\u0000\u0000\u0086\u0001\u0001"+
		"\u0000\u0000\u0000\u0087\u0088\u0005\u0001\u0000\u0000\u0088\u0089\u0005"+
		"A\u0000\u0000\u0089\u008b\u0005%\u0000\u0000\u008a\u008c\u0003\u0004\u0002"+
		"\u0000\u008b\u008a\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0001\u0000\u0000\u0000\u008d\u008e\u0005&\u0000\u0000"+
		"\u008e\u0003\u0001\u0000\u0000\u0000\u008f\u0090\u0003\u0006\u0003\u0000"+
		"\u0090\u0091\u0005.\u0000\u0000\u0091\u0093\u0001\u0000\u0000\u0000\u0092"+
		"\u008f\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094"+
		"\u0092\u0001\u0000\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095"+
		"\u0005\u0001\u0000\u0000\u0000\u0096\u0097\u0005\r\u0000\u0000\u0097\u0098"+
		"\u0005-\u0000\u0000\u0098\u00af\u0005B\u0000\u0000\u0099\u009a\u0005\u0002"+
		"\u0000\u0000\u009a\u009b\u0005-\u0000\u0000\u009b\u009d\u0005\'\u0000"+
		"\u0000\u009c\u009e\u0003\b\u0004\u0000\u009d\u009c\u0001\u0000\u0000\u0000"+
		"\u009d\u009e\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000"+
		"\u009f\u00af\u0005(\u0000\u0000\u00a0\u00a1\u0005\u0003\u0000\u0000\u00a1"+
		"\u00a2\u0005-\u0000\u0000\u00a2\u00a4\u0005\'\u0000\u0000\u00a3\u00a5"+
		"\u0003\b\u0004\u0000\u00a4\u00a3\u0001\u0000\u0000\u0000\u00a4\u00a5\u0001"+
		"\u0000\u0000\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u00af\u0005"+
		"(\u0000\u0000\u00a7\u00a8\u0005\u0004\u0000\u0000\u00a8\u00a9\u0005-\u0000"+
		"\u0000\u00a9\u00ab\u0005\'\u0000\u0000\u00aa\u00ac\u0003\b\u0004\u0000"+
		"\u00ab\u00aa\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000"+
		"\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00af\u0005(\u0000\u0000\u00ae"+
		"\u0096\u0001\u0000\u0000\u0000\u00ae\u0099\u0001\u0000\u0000\u0000\u00ae"+
		"\u00a0\u0001\u0000\u0000\u0000\u00ae\u00a7\u0001\u0000\u0000\u0000\u00af"+
		"\u0007\u0001\u0000\u0000\u0000\u00b0\u00b5\u0005A\u0000\u0000\u00b1\u00b2"+
		"\u00050\u0000\u0000\u00b2\u00b4\u0005A\u0000\u0000\u00b3\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b7\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u00b9\u0001\u0000"+
		"\u0000\u0000\u00b7\u00b5\u0001\u0000\u0000\u0000\u00b8\u00ba\u00050\u0000"+
		"\u0000\u00b9\u00b8\u0001\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000"+
		"\u0000\u00ba\t\u0001\u0000\u0000\u0000\u00bb\u00bc\u0005\u0005\u0000\u0000"+
		"\u00bc\u00bf\u0005A\u0000\u0000\u00bd\u00be\u0005\u0012\u0000\u0000\u00be"+
		"\u00c0\u0005A\u0000\u0000\u00bf\u00bd\u0001\u0000\u0000\u0000\u00bf\u00c0"+
		"\u0001\u0000\u0000\u0000\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1\u00c3"+
		"\u0005%\u0000\u0000\u00c2\u00c4\u0003\f\u0006\u0000\u00c3\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001"+
		"\u0000\u0000\u0000\u00c5\u00c6\u0005&\u0000\u0000\u00c6\u000b\u0001\u0000"+
		"\u0000\u0000\u00c7\u00ca\u0003\u000e\u0007\u0000\u00c8\u00ca\u0003<\u001e"+
		"\u0000\u00c9\u00c7\u0001\u0000\u0000\u0000\u00c9\u00c8\u0001\u0000\u0000"+
		"\u0000\u00ca\u00cb\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000"+
		"\u0000\u00cb\u00cc\u0001\u0000\u0000\u0000\u00cc\r\u0001\u0000\u0000\u0000"+
		"\u00cd\u00ce\u0003\u0010\b\u0000\u00ce\u00cf\u0005.\u0000\u0000\u00cf"+
		"\u000f\u0001\u0000\u0000\u0000\u00d0\u00d1\u0003l6\u0000\u00d1\u0011\u0001"+
		"\u0000\u0000\u0000\u00d2\u00d3\u0005\u0006\u0000\u0000\u00d3\u00d4\u0005"+
		"A\u0000\u0000\u00d4\u00d6\u0005%\u0000\u0000\u00d5\u00d7\u0003\u0014\n"+
		"\u0000\u00d6\u00d5\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000"+
		"\u0000\u00d7\u00d8\u0001\u0000\u0000\u0000\u00d8\u00d9\u0005&\u0000\u0000"+
		"\u00d9\u0013\u0001\u0000\u0000\u0000\u00da\u00dd\u0003\u0016\u000b\u0000"+
		"\u00db\u00dd\u0003\u001c\u000e\u0000\u00dc\u00da\u0001\u0000\u0000\u0000"+
		"\u00dc\u00db\u0001\u0000\u0000\u0000\u00dd\u00de\u0001\u0000\u0000\u0000"+
		"\u00de\u00dc\u0001\u0000\u0000\u0000\u00de\u00df\u0001\u0000\u0000\u0000"+
		"\u00df\u0015\u0001\u0000\u0000\u0000\u00e0\u00e1\u0003\u0018\f\u0000\u00e1"+
		"\u00e2\u0005.\u0000\u0000\u00e2\u0017\u0001\u0000\u0000\u0000\u00e3\u00e6"+
		"\u0003l6\u0000\u00e4\u00e6\u0003\u001a\r\u0000\u00e5\u00e3\u0001\u0000"+
		"\u0000\u0000\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e6\u0019\u0001\u0000"+
		"\u0000\u0000\u00e7\u00e8\u0005\u0010\u0000\u0000\u00e8\u00e9\u0005-\u0000"+
		"\u0000\u00e9\u00ea\u0005B\u0000\u0000\u00ea\u001b\u0001\u0000\u0000\u0000"+
		"\u00eb\u00ec\u0005\f\u0000\u0000\u00ec\u00ed\u0005\u001f\u0000\u0000\u00ed"+
		"\u00ee\u0003t:\u0000\u00ee\u00f0\u0005)\u0000\u0000\u00ef\u00f1\u0003"+
		"D\"\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001\u0000"+
		"\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000\u0000\u00f2\u00f3\u0005*\u0000"+
		"\u0000\u00f3\u00f4\u0005-\u0000\u0000\u00f4\u00f7\u0003L&\u0000\u00f5"+
		"\u00f8\u0003\u001e\u000f\u0000\u00f6\u00f8\u0005.\u0000\u0000\u00f7\u00f5"+
		"\u0001\u0000\u0000\u0000\u00f7\u00f6\u0001\u0000\u0000\u0000\u00f8\u001d"+
		"\u0001\u0000\u0000\u0000\u00f9\u00fb\u0005%\u0000\u0000\u00fa\u00fc\u0003"+
		" \u0010\u0000\u00fb\u00fa\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001\u0000"+
		"\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u00fe\u0005&\u0000"+
		"\u0000\u00fe\u001f\u0001\u0000\u0000\u0000\u00ff\u0100\u0003\"\u0011\u0000"+
		"\u0100\u0101\u0005.\u0000\u0000\u0101\u0103\u0001\u0000\u0000\u0000\u0102"+
		"\u00ff\u0001\u0000\u0000\u0000\u0103\u0104\u0001\u0000\u0000\u0000\u0104"+
		"\u0102\u0001\u0000\u0000\u0000\u0104\u0105\u0001\u0000\u0000\u0000\u0105"+
		"!\u0001\u0000\u0000\u0000\u0106\u0109\u0003l6\u0000\u0107\u0109\u0003"+
		"$\u0012\u0000\u0108\u0106\u0001\u0000\u0000\u0000\u0108\u0107\u0001\u0000"+
		"\u0000\u0000\u0109#\u0001\u0000\u0000\u0000\u010a\u010b\u0005\u000f\u0000"+
		"\u0000\u010b\u010c\u0005-\u0000\u0000\u010c\u010d\u0003&\u0013\u0000\u010d"+
		"%\u0001\u0000\u0000\u0000\u010e\u010f\u0005A\u0000\u0000\u010f\u0110\u0005"+
		"2\u0000\u0000\u0110\u0111\u0005A\u0000\u0000\u0111\'\u0001\u0000\u0000"+
		"\u0000\u0112\u0113\u0005\u0007\u0000\u0000\u0113\u0116\u0005A\u0000\u0000"+
		"\u0114\u0115\u0005\u0012\u0000\u0000\u0115\u0117\u0005A\u0000\u0000\u0116"+
		"\u0114\u0001\u0000\u0000\u0000\u0116\u0117\u0001\u0000\u0000\u0000\u0117"+
		"\u0118\u0001\u0000\u0000\u0000\u0118\u0119\u0003^/\u0000\u0119)\u0001"+
		"\u0000\u0000\u0000\u011a\u011b\u0005\b\u0000\u0000\u011b\u011c\u0005A"+
		"\u0000\u0000\u011c\u011d\u0003`0\u0000\u011d+\u0001\u0000\u0000\u0000"+
		"\u011e\u011f\u0005\t\u0000\u0000\u011f\u0122\u0005A\u0000\u0000\u0120"+
		"\u0121\u0005\u0012\u0000\u0000\u0121\u0123\u0005A\u0000\u0000\u0122\u0120"+
		"\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000\u0000\u0000\u0123\u0124"+
		"\u0001\u0000\u0000\u0000\u0124\u0126\u0005%\u0000\u0000\u0125\u0127\u0003"+
		".\u0017\u0000\u0126\u0125\u0001\u0000\u0000\u0000\u0126\u0127\u0001\u0000"+
		"\u0000\u0000\u0127\u0128\u0001\u0000\u0000\u0000\u0128\u0129\u0005&\u0000"+
		"\u0000\u0129-\u0001\u0000\u0000\u0000\u012a\u012d\u00030\u0018\u0000\u012b"+
		"\u012d\u0003<\u001e\u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012c\u012b"+
		"\u0001\u0000\u0000\u0000\u012d\u012e\u0001\u0000\u0000\u0000\u012e\u012c"+
		"\u0001\u0000\u0000\u0000\u012e\u012f\u0001\u0000\u0000\u0000\u012f/\u0001"+
		"\u0000\u0000\u0000\u0130\u0131\u00032\u0019\u0000\u0131\u0132\u0005.\u0000"+
		"\u0000\u01321\u0001\u0000\u0000\u0000\u0133\u0134\u0003l6\u0000\u0134"+
		"3\u0001\u0000\u0000\u0000\u0135\u0136\u0005\n\u0000\u0000\u0136\u0139"+
		"\u0005A\u0000\u0000\u0137\u0138\u0005\u0012\u0000\u0000\u0138\u013a\u0005"+
		"A\u0000\u0000\u0139\u0137\u0001\u0000\u0000\u0000\u0139\u013a\u0001\u0000"+
		"\u0000\u0000\u013a\u013b\u0001\u0000\u0000\u0000\u013b\u013d\u0005%\u0000"+
		"\u0000\u013c\u013e\u00036\u001b\u0000\u013d\u013c\u0001\u0000\u0000\u0000"+
		"\u013d\u013e\u0001\u0000\u0000\u0000\u013e\u013f\u0001\u0000\u0000\u0000"+
		"\u013f\u0140\u0005&\u0000\u0000\u01405\u0001\u0000\u0000\u0000\u0141\u0144"+
		"\u00038\u001c\u0000\u0142\u0144\u0003<\u001e\u0000\u0143\u0141\u0001\u0000"+
		"\u0000\u0000\u0143\u0142\u0001\u0000\u0000\u0000\u0144\u0145\u0001\u0000"+
		"\u0000\u0000\u0145\u0143\u0001\u0000\u0000\u0000\u0145\u0146\u0001\u0000"+
		"\u0000\u0000\u01467\u0001\u0000\u0000\u0000\u0147\u0148\u0003:\u001d\u0000"+
		"\u0148\u0149\u0005.\u0000\u0000\u01499\u0001\u0000\u0000\u0000\u014a\u014b"+
		"\u0003l6\u0000\u014b;\u0001\u0000\u0000\u0000\u014c\u014d\u0005\u000b"+
		"\u0000\u0000\u014d\u014e\u0005A\u0000\u0000\u014e\u0150\u0005)\u0000\u0000"+
		"\u014f\u0151\u0003D\"\u0000\u0150\u014f\u0001\u0000\u0000\u0000\u0150"+
		"\u0151\u0001\u0000\u0000\u0000\u0151\u0152\u0001\u0000\u0000\u0000\u0152"+
		"\u0153\u0005*\u0000\u0000\u0153\u0154\u0005-\u0000\u0000\u0154\u0157\u0003"+
		"L&\u0000\u0155\u0158\u0003>\u001f\u0000\u0156\u0158\u0005.\u0000\u0000"+
		"\u0157\u0155\u0001\u0000\u0000\u0000\u0157\u0156\u0001\u0000\u0000\u0000"+
		"\u0158=\u0001\u0000\u0000\u0000\u0159\u015b\u0005%\u0000\u0000\u015a\u015c"+
		"\u0003@ \u0000\u015b\u015a\u0001\u0000\u0000\u0000\u015b\u015c\u0001\u0000"+
		"\u0000\u0000\u015c\u015d\u0001\u0000\u0000\u0000\u015d\u015e\u0005&\u0000"+
		"\u0000\u015e?\u0001\u0000\u0000\u0000\u015f\u0164\u0003B!\u0000\u0160"+
		"\u0161\u0005.\u0000\u0000\u0161\u0163\u0003B!\u0000\u0162\u0160\u0001"+
		"\u0000\u0000\u0000\u0163\u0166\u0001\u0000\u0000\u0000\u0164\u0162\u0001"+
		"\u0000\u0000\u0000\u0164\u0165\u0001\u0000\u0000\u0000\u0165\u0168\u0001"+
		"\u0000\u0000\u0000\u0166\u0164\u0001\u0000\u0000\u0000\u0167\u0169\u0005"+
		".\u0000\u0000\u0168\u0167\u0001\u0000\u0000\u0000\u0168\u0169\u0001\u0000"+
		"\u0000\u0000\u0169A\u0001\u0000\u0000\u0000\u016a\u016e\u0003l6\u0000"+
		"\u016b\u016e\u0003n7\u0000\u016c\u016e\u0003p8\u0000\u016d\u016a\u0001"+
		"\u0000\u0000\u0000\u016d\u016b\u0001\u0000\u0000\u0000\u016d\u016c\u0001"+
		"\u0000\u0000\u0000\u016eC\u0001\u0000\u0000\u0000\u016f\u0174\u0003F#"+
		"\u0000\u0170\u0171\u00050\u0000\u0000\u0171\u0173\u0003F#\u0000\u0172"+
		"\u0170\u0001\u0000\u0000\u0000\u0173\u0176\u0001\u0000\u0000\u0000\u0174"+
		"\u0172\u0001\u0000\u0000\u0000\u0174\u0175\u0001\u0000\u0000\u0000\u0175"+
		"\u0178\u0001\u0000\u0000\u0000\u0176\u0174\u0001\u0000\u0000\u0000\u0177"+
		"\u0179\u00050\u0000\u0000\u0178\u0177\u0001\u0000\u0000\u0000\u0178\u0179"+
		"\u0001\u0000\u0000\u0000\u0179E\u0001\u0000\u0000\u0000\u017a\u017c\u0003"+
		"H$\u0000\u017b\u017a\u0001\u0000\u0000\u0000\u017b\u017c\u0001\u0000\u0000"+
		"\u0000\u017c\u017d\u0001\u0000\u0000\u0000\u017d\u017e\u0005A\u0000\u0000"+
		"\u017e\u017f\u0005-\u0000\u0000\u017f\u0182\u0003J%\u0000\u0180\u0181"+
		"\u0005/\u0000\u0000\u0181\u0183\u0003x<\u0000\u0182\u0180\u0001\u0000"+
		"\u0000\u0000\u0182\u0183\u0001\u0000\u0000\u0000\u0183G\u0001\u0000\u0000"+
		"\u0000\u0184\u0185\u0007\u0000\u0000\u0000\u0185I\u0001\u0000\u0000\u0000"+
		"\u0186\u018d\u0003N\'\u0000\u0187\u018d\u0003P(\u0000\u0188\u018d\u0003"+
		"R)\u0000\u0189\u018d\u0003\\.\u0000\u018a\u018d\u0003^/\u0000\u018b\u018d"+
		"\u0003`0\u0000\u018c\u0186\u0001\u0000\u0000\u0000\u018c\u0187\u0001\u0000"+
		"\u0000\u0000\u018c\u0188\u0001\u0000\u0000\u0000\u018c\u0189\u0001\u0000"+
		"\u0000\u0000\u018c\u018a\u0001\u0000\u0000\u0000\u018c\u018b\u0001\u0000"+
		"\u0000\u0000\u018dK\u0001\u0000\u0000\u0000\u018e\u0196\u0003N\'\u0000"+
		"\u018f\u0196\u0003P(\u0000\u0190\u0196\u0003R)\u0000\u0191\u0196\u0003"+
		"\\.\u0000\u0192\u0196\u0003^/\u0000\u0193\u0196\u0003`0\u0000\u0194\u0196"+
		"\u0005\u0016\u0000\u0000\u0195\u018e\u0001\u0000\u0000\u0000\u0195\u018f"+
		"\u0001\u0000\u0000\u0000\u0195\u0190\u0001\u0000\u0000\u0000\u0195\u0191"+
		"\u0001\u0000\u0000\u0000\u0195\u0192\u0001\u0000\u0000\u0000\u0195\u0193"+
		"\u0001\u0000\u0000\u0000\u0195\u0194\u0001\u0000\u0000\u0000\u0196M\u0001"+
		"\u0000\u0000\u0000\u0197\u0198\u0007\u0001\u0000\u0000\u0198O\u0001\u0000"+
		"\u0000\u0000\u0199\u019a\u0005A\u0000\u0000\u019aQ\u0001\u0000\u0000\u0000"+
		"\u019b\u019f\u0003T*\u0000\u019c\u019f\u0003V+\u0000\u019d\u019f\u0003"+
		"Z-\u0000\u019e\u019b\u0001\u0000\u0000\u0000\u019e\u019c\u0001\u0000\u0000"+
		"\u0000\u019e\u019d\u0001\u0000\u0000\u0000\u019fS\u0001\u0000\u0000\u0000"+
		"\u01a0\u01a1\u0007\u0002\u0000\u0000\u01a1\u01a2\u0005+\u0000\u0000\u01a2"+
		"\u01a3\u0003X,\u0000\u01a3\u01a4\u0005,\u0000\u0000\u01a4U\u0001\u0000"+
		"\u0000\u0000\u01a5\u01a6\u0005\u0015\u0000\u0000\u01a6\u01a7\u0005+\u0000"+
		"\u0000\u01a7\u01a8\u0003X,\u0000\u01a8\u01a9\u00050\u0000\u0000\u01a9"+
		"\u01aa\u0003X,\u0000\u01aa\u01ab\u0005,\u0000\u0000\u01abW\u0001\u0000"+
		"\u0000\u0000\u01ac\u01af\u0003j5\u0000\u01ad\u01af\u0003Z-\u0000\u01ae"+
		"\u01ac\u0001\u0000\u0000\u0000\u01ae\u01ad\u0001\u0000\u0000\u0000\u01af"+
		"Y\u0001\u0000\u0000\u0000\u01b0\u01b2\u00053\u0000\u0000\u01b1\u01b3\u0007"+
		"\u0003\u0000\u0000\u01b2\u01b1\u0001\u0000\u0000\u0000\u01b2\u01b3\u0001"+
		"\u0000\u0000\u0000\u01b3\u01b4\u0001\u0000\u0000\u0000\u01b4\u01b5\u0003"+
		"j5\u0000\u01b5[\u0001\u0000\u0000\u0000\u01b6\u01ba\u0003N\'\u0000\u01b7"+
		"\u01ba\u0003P(\u0000\u01b8\u01ba\u0005A\u0000\u0000\u01b9\u01b6\u0001"+
		"\u0000\u0000\u0000\u01b9\u01b7\u0001\u0000\u0000\u0000\u01b9\u01b8\u0001"+
		"\u0000\u0000\u0000\u01ba\u01bb\u0001\u0000\u0000\u0000\u01bb\u01bc\u0005"+
		"\'\u0000\u0000\u01bc\u01bd\u0005(\u0000\u0000\u01bd]\u0001\u0000\u0000"+
		"\u0000\u01be\u01c0\u0005A\u0000\u0000\u01bf\u01be\u0001\u0000\u0000\u0000"+
		"\u01bf\u01c0\u0001\u0000\u0000\u0000\u01c0\u01c1\u0001\u0000\u0000\u0000"+
		"\u01c1\u01c3\u0005%\u0000\u0000\u01c2\u01c4\u0003d2\u0000\u01c3\u01c2"+
		"\u0001\u0000\u0000\u0000\u01c3\u01c4\u0001\u0000\u0000\u0000\u01c4\u01c5"+
		"\u0001\u0000\u0000\u0000\u01c5\u01c6\u0005&\u0000\u0000\u01c6_\u0001\u0000"+
		"\u0000\u0000\u01c7\u01c8\u0005\'\u0000\u0000\u01c8\u01c9\u0003b1\u0000"+
		"\u01c9\u01ca\u0005(\u0000\u0000\u01caa\u0001\u0000\u0000\u0000\u01cb\u01d0"+
		"\u0005A\u0000\u0000\u01cc\u01cd\u00050\u0000\u0000\u01cd\u01cf\u0005A"+
		"\u0000\u0000\u01ce\u01cc\u0001\u0000\u0000\u0000\u01cf\u01d2\u0001\u0000"+
		"\u0000\u0000\u01d0\u01ce\u0001\u0000\u0000\u0000\u01d0\u01d1\u0001\u0000"+
		"\u0000\u0000\u01d1\u01d4\u0001\u0000\u0000\u0000\u01d2\u01d0\u0001\u0000"+
		"\u0000\u0000\u01d3\u01d5\u00050\u0000\u0000\u01d4\u01d3\u0001\u0000\u0000"+
		"\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000\u01d5c\u0001\u0000\u0000\u0000"+
		"\u01d6\u01d7\u0003f3\u0000\u01d7\u01d8\u0005.\u0000\u0000\u01d8\u01da"+
		"\u0001\u0000\u0000\u0000\u01d9\u01d6\u0001\u0000\u0000\u0000\u01da\u01db"+
		"\u0001\u0000\u0000\u0000\u01db\u01d9\u0001\u0000\u0000\u0000\u01db\u01dc"+
		"\u0001\u0000\u0000\u0000\u01dce\u0001\u0000\u0000\u0000\u01dd\u01de\u0005"+
		"A\u0000\u0000\u01de\u01df\u0005-\u0000\u0000\u01df\u01e2\u0003h4\u0000"+
		"\u01e0\u01e1\u0005/\u0000\u0000\u01e1\u01e3\u0003x<\u0000\u01e2\u01e0"+
		"\u0001\u0000\u0000\u0000\u01e2\u01e3\u0001\u0000\u0000\u0000\u01e3g\u0001"+
		"\u0000\u0000\u0000\u01e4\u01eb\u0003N\'\u0000\u01e5\u01eb\u0003P(\u0000"+
		"\u01e6\u01eb\u0003R)\u0000\u01e7\u01eb\u0003\\.\u0000\u01e8\u01eb\u0003"+
		"^/\u0000\u01e9\u01eb\u0003`0\u0000\u01ea\u01e4\u0001\u0000\u0000\u0000"+
		"\u01ea\u01e5\u0001\u0000\u0000\u0000\u01ea\u01e6\u0001\u0000\u0000\u0000"+
		"\u01ea\u01e7\u0001\u0000\u0000\u0000\u01ea\u01e8\u0001\u0000\u0000\u0000"+
		"\u01ea\u01e9\u0001\u0000\u0000\u0000\u01ebi\u0001\u0000\u0000\u0000\u01ec"+
		"\u01f3\u0003N\'\u0000\u01ed\u01f3\u0003P(\u0000\u01ee\u01f3\u0003R)\u0000"+
		"\u01ef\u01f3\u0003\\.\u0000\u01f0\u01f3\u0003^/\u0000\u01f1\u01f3\u0003"+
		"`0\u0000\u01f2\u01ec\u0001\u0000\u0000\u0000\u01f2\u01ed\u0001\u0000\u0000"+
		"\u0000\u01f2\u01ee\u0001\u0000\u0000\u0000\u01f2\u01ef\u0001\u0000\u0000"+
		"\u0000\u01f2\u01f0\u0001\u0000\u0000\u0000\u01f2\u01f1\u0001\u0000\u0000"+
		"\u0000\u01f3k\u0001\u0000\u0000\u0000\u01f4\u01f5\u0005\r\u0000\u0000"+
		"\u01f5\u01f6\u0005-\u0000\u0000\u01f6\u01f7\u0005B\u0000\u0000\u01f7m"+
		"\u0001\u0000\u0000\u0000\u01f8\u01f9\u0005\u000e\u0000\u0000\u01f9\u01fa"+
		"\u0005-\u0000\u0000\u01fa\u01fb\u0005B\u0000\u0000\u01fbo\u0001\u0000"+
		"\u0000\u0000\u01fc\u01fd\u0005\u0017\u0000\u0000\u01fd\u01fe\u0005-\u0000"+
		"\u0000\u01fe\u0200\u0005\'\u0000\u0000\u01ff\u0201\u0003r9\u0000\u0200"+
		"\u01ff\u0001\u0000\u0000\u0000\u0200\u0201\u0001\u0000\u0000\u0000\u0201"+
		"\u0202\u0001\u0000\u0000\u0000\u0202\u0203\u0005(\u0000\u0000\u0203q\u0001"+
		"\u0000\u0000\u0000\u0204\u0209\u0005A\u0000\u0000\u0205\u0206\u00050\u0000"+
		"\u0000\u0206\u0208\u0005A\u0000\u0000\u0207\u0205\u0001\u0000\u0000\u0000"+
		"\u0208\u020b\u0001\u0000\u0000\u0000\u0209\u0207\u0001\u0000\u0000\u0000"+
		"\u0209\u020a\u0001\u0000\u0000\u0000\u020a\u020d\u0001\u0000\u0000\u0000"+
		"\u020b\u0209\u0001\u0000\u0000\u0000\u020c\u020e\u00050\u0000\u0000\u020d"+
		"\u020c\u0001\u0000\u0000\u0000\u020d\u020e\u0001\u0000\u0000\u0000\u020e"+
		"s\u0001\u0000\u0000\u0000\u020f\u0212\u00054\u0000\u0000\u0210\u0213\u0005"+
		"A\u0000\u0000\u0211\u0213\u0003v;\u0000\u0212\u0210\u0001\u0000\u0000"+
		"\u0000\u0212\u0211\u0001\u0000\u0000\u0000\u0213\u021b\u0001\u0000\u0000"+
		"\u0000\u0214\u0217\u00054\u0000\u0000\u0215\u0218\u0005A\u0000\u0000\u0216"+
		"\u0218\u0003v;\u0000\u0217\u0215\u0001\u0000\u0000\u0000\u0217\u0216\u0001"+
		"\u0000\u0000\u0000\u0218\u021a\u0001\u0000\u0000\u0000\u0219\u0214\u0001"+
		"\u0000\u0000\u0000\u021a\u021d\u0001\u0000\u0000\u0000\u021b\u0219\u0001"+
		"\u0000\u0000\u0000\u021b\u021c\u0001\u0000\u0000\u0000\u021cu\u0001\u0000"+
		"\u0000\u0000\u021d\u021b\u0001\u0000\u0000\u0000\u021e\u021f\u0005%\u0000"+
		"\u0000\u021f\u0220\u0005A\u0000\u0000\u0220\u0221\u0005&\u0000\u0000\u0221"+
		"w\u0001\u0000\u0000\u0000\u0222\u0228\u0005B\u0000\u0000\u0223\u0228\u0005"+
		"C\u0000\u0000\u0224\u0228\u0003z=\u0000\u0225\u0228\u0003|>\u0000\u0226"+
		"\u0228\u0005A\u0000\u0000\u0227\u0222\u0001\u0000\u0000\u0000\u0227\u0223"+
		"\u0001\u0000\u0000\u0000\u0227\u0224\u0001\u0000\u0000\u0000\u0227\u0225"+
		"\u0001\u0000\u0000\u0000\u0227\u0226\u0001\u0000\u0000\u0000\u0228y\u0001"+
		"\u0000\u0000\u0000\u0229\u022a\u0007\u0004\u0000\u0000\u022a{\u0001\u0000"+
		"\u0000\u0000\u022b\u022c\u0005\u001a\u0000\u0000\u022c}\u0001\u0000\u0000"+
		"\u0000>\u0085\u008b\u0094\u009d\u00a4\u00ab\u00ae\u00b5\u00b9\u00bf\u00c3"+
		"\u00c9\u00cb\u00d6\u00dc\u00de\u00e5\u00f0\u00f7\u00fb\u0104\u0108\u0116"+
		"\u0122\u0126\u012c\u012e\u0139\u013d\u0143\u0145\u0150\u0157\u015b\u0164"+
		"\u0168\u016d\u0174\u0178\u017b\u0182\u018c\u0195\u019e\u01ae\u01b2\u01b9"+
		"\u01bf\u01c3\u01d0\u01d4\u01db\u01e2\u01ea\u01f2\u0200\u0209\u020d\u0212"+
		"\u0217\u021b\u0227";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}