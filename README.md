# gUFO-XQueryX 3.1

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xqueryx#`. Turtle prefix `xqueryx`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


XML Syntax for XQuery (XQueryX) 3.1, W3C Recommendation 21 March 2017. No corrigendum is in force. The pinned copy is `references/REC-xqueryx-31-20170321.html`. Earlier editions XQueryX 3.0 (08 April 2014) and XQueryX 1.0 (14 December 2010) are citations and are not imported. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is already a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

Catalog edge: dependsOn gufo-xquery31. The XQuery language stays in that ontology. This spine imports `https://hiltonroscoe.com/ns/gufo/xquery#language` for the processor narrowing. An XQueryX element aligns with the construct it spells and is not a subclass of that construct. The clause map is `docs/clause-map.md`.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xqueryx:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned XQueryX 3.1 recommendation
ontology/foundational.ttl      spine. Imports gUFO, markup, and the XQuery language module. No domain class
ontology/foundational-abox.ttl empty spine examples
ontology/grammar.ttl           element classes, processor, run, and translation
ontology/grammar-abox.ttl      sample individuals
ontology/alignment.ttl         markup:alignsWith from an element to the construct it spells
ontology/references.ttl        citations, including XQueryX 3.0 and XQueryX 1.0. Not reasoned
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one coverage entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause map, written before any class
tests are under src/test/java
skills/ontology-inconsistency-triage/
eventb/                       Camille mapping and the coverage registry
ci/gate.ps1
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.

## Event-B

The spine `ontology/foundational.ttl` declares no domain class, so no machine is published at `https://hiltonroscoe.com/ns/gufo/xqueryx#`. The one behavioral event is `xqueryx:XQueryXTranslation`, declared in `ontology/grammar.ttl`. Its closure document is `https://hiltonroscoe.com/ns/gufo/xqueryx#grammar`, which imports gUFO, markup, and `https://hiltonroscoe.com/ns/gufo/xquery#language`. Markup and XQuery 3.1 are not restated. XQuery 3.1 main is `14db321b1bb45e2466803a6661ab6514eb3deb30`. `xqueryx:XQueryXRun` obtains a sequence because it subclasses `xquery31:QueryRun`; that obtain-sequence step is the XQuery `query-processing` machine and is not copied here. `ontology/`, `cq/`, and `ci/upstream.lock` are unchanged. The registry is `eventb/behavior-coverage.ttl`. It does not import the grammar module. A formula EventBText rejects is recorded with that rejection and is not replaced by a flag.

`eventb/translation/` is the mapping. Before, the phase is `pending` and the individual is an `xqueryx:XQueryXDocument`. After, the phase is `translated` and the refinement names one `xquery31:Query`. The document, the query text, and a run stay distinct. The concrete flag satisfies `phase=translated⇔translatedFlag=TRUE`. The same sentence is clause 2, the four example transformations, and appendix B. The token spelling, the early stops, and the result encoding are recorded in the registry because EventBText rejects those formulas.

A leaf whose sentences are classifications or shapes has no Event-B artifact. The mapping sentence is the one development. The reading of each leaf:

- `w3c-recommendation-21-march-2017`. The publication is `xqueryx:XQueryXRecommendation`. That is a classification of the recommendation, with no before and no after.
- `abstract`. The document defines an XML syntax for XQuery. That classifies `xqueryx:XQueryXLanguage`. It does not change a state.
- `status-of-this-document`. The status section is the W3C process notice. It names no processing step.
- `toc`. The table of contents is editorial navigation. It names no processing step.
- `1-introduction`. XQueryX is an XML spelling of an XQuery grammar. The four environments are uses of that spelling. Notes are non-normative. The note that the two syntaxes share the static and dynamic contexts points at the XQuery machines and adds no XQueryX after-state. The sentence that XQueryX 3.0 documents stay valid, with the same meaning, classifies those documents; XQueryX 3.0 is a citation and is not imported. The parser that recognizes and translates the source is the mapping machine under clause 2, not a second event.
- `2-mapping-the-xquery-syntax`. The schema's substitution groups and the `expr` wrapper are the shape of the element classes. They co-exist as parts of the schema. The sentence that a stylesheet maps an XQueryX instance to an XQuery instance is the translation machine.
- `3-1-1-xquery-solution-in-xquery-use-cases`, `3-2-1-xquery-solution-in-xquery-use-cases`, `3-3-1-xquery-solution-in-xquery-use-cases`, and `3-4-1-xquery-solution-in-xquery-use-cases`. Each shows one example query. The text is an `xquery31:Query`. An example character sequence is not a transition. Section 1 says examples are not normative.
- `3-1-2-a-solution-in-xqueryx`, `3-2-2-a-solution-in-xqueryx`, `3-3-2-a-solution-in-xqueryx`, and `3-4-2-a-solution-in-xqueryx`. Each shows one example document, `xqueryx:sampleModule`. The document illustrates the schema. It does not change a state.
- `3-1-3-transformation-of-xqueryx-solution-into-xquery`, `3-2-3-transformation-of-xqueryx-solution-into-xquery`, `3-3-3-transformation-of-xqueryx-solution-into-xquery`, and `3-4-3-transformation-of-xqueryx-solution-into-xquery`. Each shows the query text that the same mapping produces. They are the translation sentence, not a second machine.
- `3-1-4-corresponding-grammar-abstract-parse-tree`. The parse tree of one example is a token tree. The nodes co-exist. That shape is not a phase.
- `4-an-xml-schema-for-the-xquery-xml-syntax`. The schema classifies each element, including the document and the namespace name. Content models order parts that co-exist. No element class is a transition. An element stays distinct from the construct it spells.
- `5-conformance`. A conforming processor implements the schema and includes a claim of XQuery minimal conformance. That classifies `xqueryx:XQueryXProcessor` and `xqueryx:XQueryXSyntaxConformance`. Optional feature claims stay the XQuery classes; the edition does not choose one feature, and the XQuery feature guards are not copied. The section points at the XQuery processing model. The run that obtains a sequence is `xquery31:QueryRun`, already the XQuery machine, and `xqueryx:XQueryXRun` adds no new after-state.
- `a-references`. The bibliography cites XQuery, the functions and operators, the formal semantics, the use cases, and the two earlier XQueryX editions. A citation is not an import and not a transition.
- `RFC3023`. The extractor's id for appendix B. The opening sentence, that the stylesheet converts XQueryX to XQuery, is the translation machine. The claim that the result has the same semantics as the formal semantics of 14 December 2010 is recorded: `https://hiltonroscoe.com/ns/gufo/xqsem#` is not imported. The token mapping, the encoding of a version declaration, and each early stop are recorded with the EventBText rejection. They are not flags.
- `c-1-introduction`. The media type `application/xquery+xml` classifies `xqueryx:XQueryXMediaType`. Registering it for transmission does not change a document.
- `c-2-1-encoding-considerations`. The charset parameter has the same considerations as `application/xml` in RFC 3023. This clause states that identity. It does not choose an encoding. RFC 3023 is a citation and is not imported.
- `c-2-2-security-considerations`. The note is operational advice. `fn:doc`, `fn:doc-available`, and `fn:transform` are recorded as not imported (`https://hiltonroscoe.com/ns/gufo/xpath-functions#`). The update facility is recorded as not imported (`https://hiltonroscoe.com/ns/gufo/xqup#language`); this development does not add a pending-update event. Sandboxing an untrusted query, and any limit on processor or memory use, are recorded as unresolved because the edition does not choose one after-state. None of those passages is a machine.
- `c-2-3-interoperability-considerations`. The clause points at XQuery conformance. It adds no XQueryX after-state. The XQuery machines are not copied.
- `c-2-4-published-specification`. The registration is for this recommendation, and it permits later XQueryX versions. That classifies the media type. It does not select a later edition.
- `c-2-5-applications-that-use-this-media-type`. The clause says some XQuery implementations support XQueryX and that the type is registered for deployment. That classifies the processor and the media type. It names no required state change.
- `c-2-6-1-recognizing-xquery-files-magic-numbers`. No byte sequence can be depended on, so recognition has no single after-state and is recorded. The namespace string `http://www.w3.org/2005/XQueryX` classifies `xqueryx:XQueryXNamespace`. The word "normally" does not place that string in one attribute of every document.
- `c-2-6-2-file-extensions`. The extension `.xqx` classifies the media type. It is not a transition.
- `c-2-6-3-macintosh-file-type-code-s`. The Macintosh type `TEXT` classifies the media type. It is not a transition.
- `c-2-7-person-and-email-address-to-contact-for-further-information`. The clause names a contact. It is not a processing step, and this ontology does not invent a person for it.
- `c-2-8-intended-usage`. The value COMMON classifies the media type. It is not a transition.
- `c-2-9-restrictions-on-usage`. The intended use is interchange of XQueryX expressions. That classifies `xqueryx:XQueryXSyntaxConformance`. It does not change a document.
- `c-2-10-author-change-controller`. Change control sits with the W3C XML Query Working Group. That classifies the recommendation. It is not a transition.
- `c-2-11-fragment-identifiers`. Fragment identifiers are those of `application/xml` in RFC 3023. The clause states that identity. RFC 3023 is a citation and is not imported, so the resolution steps are not a machine.
- `d-1-1-incompatibilities-introduced-during-the-working-draft-period`, `d-1-2-incompatibilities-introduced-before-publication-of-the-first-public-working-draft`, `d-2-1-substantive-changes-introduced-during-the-last-call-period`, `d-2-2-substantive-changes-introduced-during-the-working-draft-period`, `d-2-3-substantive-changes-introduced-before-publication-of-the-first-public-working-draft`, `d-3-1-minor-and-editorial-introduced-during-the-last-call-period`, `d-3-2-minor-and-editorial-introduced-during-the-working-draft-period`, and `d-3-3-minor-and-editorial-introduced-before-publication-of-the-first-public-working-draft`. Appendix D is a non-normative change log. Each entry is editorial chronology. The modeled edition is the recommendation of 21 March 2017. None of these entries is a transition.
- `44`. The leaf is the `Wildcard` element class. It is a token of the schema, classified with the other element classes under clause 4. It is not a transition.

