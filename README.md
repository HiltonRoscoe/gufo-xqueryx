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
ci/gate.ps1
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
