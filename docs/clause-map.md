# Clause map for XQueryX 3.1

XML Syntax for XQuery 1.0 (XQueryX) 3.1, W3C Recommendation 21 March 2017, https://www.w3.org/TR/2017/REC-xqueryx-31-20170321/. No corrigendum is in force. The pinned copy is `references/REC-xqueryx-31-20170321.html`.

Earlier editions, cited and not imported: XQueryX 3.0, 08 April 2014, https://www.w3.org/TR/2014/REC-xqueryx-30-20140408/; XQueryX 1.0, W3C Recommendation 14 December 2010, https://www.w3.org/TR/2010/REC-xqueryx-20101214/.

Catalog edge: dependsOn gufo-xquery31. The XQuery language stays in that ontology. This ontology imports `https://hiltonroscoe.com/ns/gufo/xquery#language` only for the processor narrowing.

## Reference decisions, before any axiom

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | The spine |
| markup | Import. `markup:alignsWith` is not redeclared. The markup spine at ac634429519e0faaa2694a15ba7a7b34f2f21e51 names no dated specification edition, so none is invented here. | The spine |
| XQuery 3.1, same edition and date as the spine comment at c99fe3e18f7c6c388a0f9e24cd2f240938327009 | Import of the language module for the processor, because no `xquery31:XQueryProcessor` axiom is false. Elements are not subclasses. | Spine import. Alignment module. Citation module. |
| XQueryX 3.0, 08 April 2014 | Citation. Not an import. | `ontology/references.ttl` |
| XQueryX 1.0, 14 December 2010 | Citation. Not an import. | `ontology/references.ttl` |
| Functions and operators 3.1 | Citation. Missing owner `https://hiltonroscoe.com/ns/gufo/xpath-functions#`. Not imported and not redeclared. | `ontology/references.ttl` |
| Formal semantics, 14 December 2010 | Citation. Inference rules are not axiomatized. | `ontology/references.ttl` |
| XML Query Use Cases, 24 April 2014 | Citation. A Note. | `ontology/references.ttl` |
| RFC 2119 and RFC 3023 | Citation. | `ontology/references.ttl` |
| XML, Namespaces, XPath 1.0, serialization | Not cited as a dated edition this recommendation does not name, and not imported. | Spine comment |

## Owner axioms that are false of an element

An XQueryX element is a `gufo:FunctionalComplex`. It spells a construct. These owner axioms are false of that element, so the element is not a subclass:

- xpath31:Expression rdfs:subClassOf gufo:AbstractIndividual, skos:definition "An XPath 3.1 expression. Its value is one sequence.", and the class comment says this class is not an element and not a node-set.
- xquery31:Query rdfs:subClassOf gufo:AbstractIndividual, skos:definition "A main module: a prolog together with one query body. The text is what a run executes. The text is a separate individual from the run.", and the class comment says the query is not an event, not an expression, and not the element that spells it.
- xquery31:FunctionDeclaration rdfs:subClassOf xquery31:PrologComponent, skos:definition "A prolog declaration that names a function, its parameters, and either a body expression or an external implementation. The function item is the XDM class.", and the class comment says the declaration is not a function item and not the element that spells it.
- xpath31:SequenceType rdfs:subClassOf gufo:Type, skos:definition "A type of sequence. It categorizes sequences. It is not itself a sequence." gufo:Individual is owl:disjointWith gufo:Type. An XQueryX element is a functional complex, so it is an individual and not that type.

xquery31:QueryRun rdfs:subClassOf gufo:Event, skos:definition "An event in which a processor executes one query against one dynamic context and obtains one sequence." That axiom is false of the translation event, which produces text and does not obtain a sequence. `xqueryx:XQueryXTranslation` is not a subclass of `xquery31:QueryRun`.

`xquery31:XQueryProcessor`, skos:definition "A processor that analyzes a query and runs it. It also analyzes and evaluates the XPath 3.1 expressions the query embeds." No owner axiom there is false of an XQueryX processor. `xqueryx:XQueryXProcessor` subclasses it.

`xquery31:QueryRun` obtains one sequence. An XQueryX run does that. `xqueryx:XQueryXRun` subclasses it. The translation event does not.

No clause was stopped. Each false axiom above is named.

## Part alignments

An element aligns with the construct it spells. A wrapper aligns with the expression it wraps. A list aligns with the list. A binding aligns with the binding. The container element keeps the container's class. Where the 2017 ontology has no class for the production, the comment on the alignment triple says so and names the closest class of that element's own construct. The false owner axiom is that comment. None of these rows is a subclass.

| Element | Spelled construct | Aligns with |
|---|---|---|
| functionItem | The filterExpr group. The left-hand filter expression. | xpath31:FilterExpression |
| dynamicFunctionInvocationExpr | The call. | xpath31:DynamicFunctionCall |
| occurrenceIndicator | The marker ?, *, or +. No occurrence-indicator class. Not the sequence type. | xpath31:SequenceTypeExpression |
| sequenceType | The sequence type. | xpath31:SequenceType |
| forClauseItem | One binding. ForBinding has no separate class. | xpath31:VariableBinding |
| forClause | The clause. | xquery31:ForClause |
| letClauseItem | One binding. LetBinding has no separate class. | xpath31:VariableBinding |
| letClause | The clause. | xquery31:LetClause |
| windowStartCondition | The start condition. No window-start class. Not the window clause. | xpath31:Predicate |
| windowEndCondition | The end condition. No window-end class. Not the window clause. | xpath31:Predicate |
| windowClause | The window clause. | xquery31:WindowClause |
| groupingSpec | One grouping specification. No grouping-spec class. Not the group-by clause. | xpath31:VariableBinding |
| groupByClause | The clause. | xquery31:GroupByClause |
| orderBySpec | One ordering specification. No order-spec class. Not the order-by clause. | xpath31:Expression |
| orderByClause | The clause. | xquery31:OrderByClause |
| ifClause, thenClause, elseClause | Each is an exprWrapper. | xpath31:Expression |
| ifThenElseExpr | The conditional. | xpath31:ConditionalExpression |
| quantifiedExprInClause | One binding. Not the quantified expression. | xpath31:VariableBinding |
| quantifiedExpr | The quantified expression. | xpath31:QuantifiedExpression |
| switchExprCaseClause | One case clause. SwitchCaseClause has no 2017 class. | xpath31:Expression |
| switchExprDefaultClause | The default clause. That clause has no 2017 class. | xpath31:Expression |
| switchExpr | The switch. | xquery31:SwitchExpression |
| typeswitchExprCaseClause | One case clause. CaseClause has no 2017 class. | xpath31:Expression |
| typeswitchExprDefaultClause | The default clause. That clause has no 2017 class. | xpath31:Expression |
| typeswitchExpr | The typeswitch. | xquery31:TypeswitchExpression |
| tryClause | An exprWrapper for the try target. | xpath31:Expression |
| catchClause | The catch. CatchClause has no 2017 class. | xpath31:DynamicError |
| tryCatchExpr | The try/catch expression. | xquery31:TryCatchExpression |
| mapConstructorEntry | One entry. MapConstructorEntry has no 2017 class. Not the constructor. | xpath31:Expression |
| mapConstructor | The constructor. | xpath31:MapConstructor |
| arrayElem | An exprWrapper. | xpath31:Expression |
| squareArray, curlyArray | The constructors. | xpath31:ArrayConstructor |
| arguments | An exprOrPlaceholderList. ArgumentList has no 2017 class. Not one expression. | xpath31:SequenceExpression |
| predicates | An exprList. PredicateList has no 2017 class. Not one predicate. | xpath31:SequenceExpression |
| predicate | One predicate. | xpath31:Predicate |

## Modules

| Module | Role |
|---|---|
| `ontology/foundational.ttl` | Spine. Imports gUFO, markup, and the XQuery language module. No domain class. |
| `ontology/foundational-abox.ttl` | Empty spine examples. |
| `ontology/grammar.ttl` | Element classes, the processor, the run, and the translation. |
| `ontology/grammar-abox.ttl` | Sample individuals. |
| `ontology/alignment.ttl` | `markup:alignsWith` only. Not a subclass. |
| `ontology/references.ttl` | Citations. Imports the citation vocabulary. Not reasoned. |
| `ontology/clauses.ttl` | Leaf manifest. Not reasoned. |
| `ontology/coverage.ttl` | One entry per leaf. Not reasoned. |
| `cq/foundational-cq.ttl` | Competency questions. |

## Leaves

| Clause | Status | Addressed by or rationale |
|---|---|---|
| `w3c-recommendation-21-march-2017` W3C Recommendation 21 March 2017 | encoded | xqueryx:XQueryXRecommendation |
| `abstract` Abstract | encoded | xqueryx:XQueryXLanguage |
| `status-of-this-document` Status of this Document | recorded | The status section is the W3C process notice for this recommendation. OWL 2 DL has no axiom for the process state of a publication. |
| `toc` Table of Contents | recorded | A table of contents is editorial navigation among headings. OWL 2 DL has no class whose instances are heading offsets. |
| `1-introduction` 1 Introduction | encoded | xqueryx:XQueryXLanguage |
| `2-mapping-the-xquery-syntax` 2 Mapping the XQuery Syntax | encoded | xqueryx:XQueryXElementType, xqueryx:XQueryXTranslation |
| `3-1-1-xquery-solution-in-xquery-use-cases` 3.1.1 XQuery solution in XQuery Use Cases: | recorded | The example query text is an XQuery query. Its class is xquery31:Query, owned by https://hiltonroscoe.com/ns/gufo/xquery#. This module does not redeclare that class. OWL 2 DL has no axiom that stores the example character sequence as the identity of that query. |
| `3-1-2-a-solution-in-xqueryx` 3.1.2 A Solution in XQueryX: | encoded | xqueryx:sampleModule |
| `3-1-3-transformation-of-xqueryx-solution-into-xquery` 3.1.3 Transformation of XQueryX Solution into XQuery | encoded | xqueryx:XQueryXTranslation |
| `3-1-4-corresponding-grammar-abstract-parse-tree` 3.1.4 Corresponding Grammar Abstract Parse Tree | recorded | The abstract parse tree of one example is a token tree. OWL 2 DL has no production that stores that tree. |
| `3-2-1-xquery-solution-in-xquery-use-cases` 3.2.1 XQuery solution in XQuery Use Cases: | recorded | The example query text is an XQuery query. Its class is xquery31:Query, owned by https://hiltonroscoe.com/ns/gufo/xquery#. This module does not redeclare that class. OWL 2 DL has no axiom that stores the example character sequence as the identity of that query. |
| `3-2-2-a-solution-in-xqueryx` 3.2.2 A solution in XQueryX: | encoded | xqueryx:sampleModule |
| `3-2-3-transformation-of-xqueryx-solution-into-xquery` 3.2.3 Transformation of XQueryX Solution into XQuery | encoded | xqueryx:XQueryXTranslation |
| `3-3-1-xquery-solution-in-xquery-use-cases` 3.3.1 XQuery solution in XQuery Use Cases: | recorded | The example query text is an XQuery query. Its class is xquery31:Query, owned by https://hiltonroscoe.com/ns/gufo/xquery#. This module does not redeclare that class. OWL 2 DL has no axiom that stores the example character sequence as the identity of that query. |
| `3-3-2-a-solution-in-xqueryx` 3.3.2 A solution in XQueryX: | encoded | xqueryx:sampleModule |
| `3-3-3-transformation-of-xqueryx-solution-into-xquery` 3.3.3 Transformation of XQueryX Solution into XQuery | encoded | xqueryx:XQueryXTranslation |
| `3-4-1-xquery-solution-in-xquery-use-cases` 3.4.1 XQuery solution in XQuery Use Cases: | recorded | The example query text is an XQuery query. Its class is xquery31:Query, owned by https://hiltonroscoe.com/ns/gufo/xquery#. This module does not redeclare that class. OWL 2 DL has no axiom that stores the example character sequence as the identity of that query. |
| `3-4-2-a-solution-in-xqueryx` 3.4.2 A solution in XQueryX: | encoded | xqueryx:sampleModule |
| `3-4-3-transformation-of-xqueryx-solution-into-xquery` 3.4.3 Transformation of XQueryX Solution into XQuery | encoded | xqueryx:XQueryXTranslation |
| `4-an-xml-schema-for-the-xquery-xml-syntax` 4 An XML Schema for the XQuery XML Syntax | encoded | xqueryx:XQueryXElement |
| `5-conformance` 5 Conformance | encoded | xqueryx:XQueryXProcessor, xqueryx:XQueryXSyntaxConformance |
| `a-references` A References | encoded | xqueryx:XQueryXRecommendation |
| `RFC3023` B Transforming XQueryX to XQuery | recorded | The transform is an XSLT token mapping from an XQueryX document to XQuery text. OWL 2 DL cannot state that token mapping. The event that applies a mapping is xqueryx:XQueryXTranslation. |
| `c-1-introduction` C.1 Introduction | encoded | xqueryx:XQueryXMediaType |
| `c-2-1-encoding-considerations` C.2.1 Encoding Considerations | recorded | Choosing a character encoding from the XML declaration is a byte-level procedure. OWL 2 DL has no procedure for that choice. The media type is xqueryx:XQueryXMediaType. |
| `c-2-2-security-considerations` C.2.2 Security Considerations | recorded | The security note is operational advice about an untrusted query. OWL 2 DL has no axiom for that operational risk. The processor is xqueryx:XQueryXProcessor. |
| `c-2-3-interoperability-considerations` C.2.3 Interoperability Considerations | encoded | xqueryx:XQueryXMediaType |
| `c-2-4-published-specification` C.2.4 Published specification | encoded | xqueryx:XQueryXRecommendation |
| `c-2-5-applications-that-use-this-media-type` C.2.5 Applications That Use This Media Type | encoded | xqueryx:XQueryXProcessor |
| `c-2-6-1-recognizing-xquery-files-magic-numbers` C.2.6.1 Recognizing XQuery Files ("Magic Numbers") | recorded | Recognizing a file by a byte prefix is a scan of octets. OWL 2 DL has no octet-scan procedure. The media type is xqueryx:XQueryXMediaType. |
| `c-2-6-2-file-extensions` C.2.6.2 File Extensions | encoded | xqueryx:XQueryXMediaType |
| `c-2-6-3-macintosh-file-type-code-s` C.2.6.3 Macintosh File Type Code(s) | encoded | xqueryx:XQueryXMediaType |
| `c-2-7-person-and-email-address-to-contact-for-further-information` C.2.7 Person and Email Address to Contact For Further Information | recorded | A contact record names a person and an email address. OWL 2 DL class axioms do not store that directory entry, and this ontology does not invent a person for it. |
| `c-2-8-intended-usage` C.2.8 Intended Usage | encoded | xqueryx:XQueryXMediaType |
| `c-2-9-restrictions-on-usage` C.2.9 Restrictions on usage | encoded | xqueryx:XQueryXSyntaxConformance |
| `c-2-10-author-change-controller` C.2.10 Author/Change Controller | encoded | xqueryx:XQueryXRecommendation |
| `c-2-11-fragment-identifiers` C.2.11 Fragment Identifiers | encoded | xqueryx:XQueryXMediaType |
| `d-1-1-incompatibilities-introduced-during-the-working-draft-period` D.1.1 Incompatibilities introduced during the Working Draft period | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-1-2-incompatibilities-introduced-before-publication-of-the-first-public-working-draft` D.1.2 Incompatibilities introduced before publication of the First Public Working Draft | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-2-1-substantive-changes-introduced-during-the-last-call-period` D.2.1 Substantive changes introduced during the Last Call period | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-2-2-substantive-changes-introduced-during-the-working-draft-period` D.2.2 Substantive changes introduced during the Working Draft period | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-2-3-substantive-changes-introduced-before-publication-of-the-first-public-working-draft` D.2.3 Substantive changes introduced before publication of the First Public Working Draft | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-3-1-minor-and-editorial-introduced-during-the-last-call-period` D.3.1 Minor and Editorial introduced during the Last Call period | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-3-2-minor-and-editorial-introduced-during-the-working-draft-period` D.3.2 Minor and Editorial introduced during the Working Draft period | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `d-3-3-minor-and-editorial-introduced-before-publication-of-the-first-public-working-draft` D.3.3 Minor and Editorial introduced before publication of the First Public Working Draft | recorded | A change-log entry is editorial chronology of drafts. OWL 2 DL has no axiom that orders those draft dates. The modeled edition is the recommendation of 21 March 2017. |
| `44` Wildcard | encoded | xqueryx:WildcardElement |

Parents are in `ontology/clauses.ttl` with `isLeaf false` and have no coverage entry. The extractor gives appendix B the id `RFC3023` because the heading anchor sits inside the heading. That id is kept so the manifest matches the extractor.

