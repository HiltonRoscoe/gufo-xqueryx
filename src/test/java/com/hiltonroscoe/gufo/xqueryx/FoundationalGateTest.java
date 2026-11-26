package com.hiltonroscoe.gufo.xqueryx;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.ReferenceAudit;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * XQueryX 3.1 gate. The spine declares no domain class.
 * Grammar, alignment, and examples are copied into that spine by the gate.
 * The catalog {@code cq/foundational-cq.ttl} is the question list.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xqueryx#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XQUERY_LANGUAGE = "https://hiltonroscoe.com/ns/gufo/xquery#language";
    private static final String XDM = "https://hiltonroscoe.com/ns/gufo/xdm#";
    private static final String XPATH = "https://hiltonroscoe.com/ns/gufo/xpath31#";
    private static final String XSDDT = "https://hiltonroscoe.com/ns/gufo/xsddt#";
    private static final String XSDDT_VALUES = "https://hiltonroscoe.com/ns/gufo/xsddt#values";
    private static final String INFOSET = "https://hiltonroscoe.com/ns/gufo/infoset#";
    private static final String INFOSET_ITEMS = "https://hiltonroscoe.com/ns/gufo/infoset#information-items";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final Pattern BARE_DOCUMENT = Pattern.compile("xqueryx:Document(?![A-Za-z0-9_])");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/grammar.ttl"),
                ROOT.resolve("ontology/grammar-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var recorded = new java.util.ArrayList<>(files);
        recorded.add(ROOT.resolve("ontology/references.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", recorded));
        assertEquals(0, domainClassCount(spine));

        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/coverage#>"),
                    file + " imports coverage");
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"),
                    file + " imports citation");
            assertFalse(text.contains("markup:alignsWith a owl:ObjectProperty"),
                    file + " redeclares alignsWith");
            assertFalse(BARE_DOCUMENT.matcher(text).find(), file + " declares a document class");
            for (String banned : List.of(
                    "rdfs:subClassOf xpath31:Expression",
                    "rdfs:subClassOf xquery31:Query ",
                    "rdfs:subClassOf xquery31:Query;",
                    "rdfs:subClassOf xquery31:QueryBody",
                    "rdfs:subClassOf xquery31:FunctionDeclaration",
                    "rdfs:subClassOf xpath31:SequenceType",
                    "rdfs:subClassOf xpath31:ForExpression",
                    "rdfs:subClassOf xpath31:LetExpression")) {
                assertFalse(text.contains(banned), file + " contains " + banned);
            }
        }
        String references = Files.readString(ROOT.resolve("ontology/references.ttl"), StandardCharsets.UTF_8);
        assertTrue(references.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"),
                references);
        assertFalse(BARE_DOCUMENT.matcher(references).find());

        var support = support();
        var editionViolations = ReferenceAudit.check(NS, recorded, support);
        assertTrue(editionViolations.isEmpty(), editionViolations.toString());

        String spineText = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(spineText.contains("owl:imports <http://purl.org/nemo/gufo#>"), spineText);
        assertTrue(spineText.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/markup#>")
                || spineText.contains("<https://hiltonroscoe.com/ns/gufo/markup#>"), spineText);
        assertTrue(spineText.contains(XQUERY_LANGUAGE), spineText);

        for (var relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl")) {
            var text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(BARE_DOCUMENT.matcher(text).find(), relative);
        }
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), editionManifest(editions),
                "ontology/extracted-manifest.txt");
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisionsTable(editions),
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : List.of(
                "imports-gufo",
                "imports-markup",
                "imports-xquery-language",
                "element-is-functional-complex",
                "main-module-aligns-with-query",
                "flwor-aligns-with-flwor",
                "function-decl-aligns-with-function-declaration",
                "expr-aligns-with-expression",
                "element-type-categorizes",
                "processor-narrows-xquery-processor",
                "run-is-event",
                "translation-is-event",
                "wildcard-is-element",
                "element-not-expression",
                "element-not-query",
                "element-not-function-declaration",
                "element-not-sequence-type",
                "element-disjoint-run")) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, support, List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static List<SupportOntology> support() {
        return List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, sibling("gufo-markup", "ontology/foundational.ttl")),
                new SupportOntology(XQUERY_LANGUAGE, sibling("gufo-xquery31", "ontology/language.ttl")),
                new SupportOntology(XDM, sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/xdm#data-model",
                        sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology(XPATH, sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/xpath31#language",
                        sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology(XSDDT, sibling("gufo-xsd11-datatypes", "ontology/foundational.ttl")),
                new SupportOntology(XSDDT_VALUES, sibling("gufo-xsd11-datatypes", "ontology/values.ttl")),
                new SupportOntology(INFOSET, sibling("gufo-infoset", "ontology/foundational.ttl")),
                new SupportOntology(INFOSET_ITEMS, sibling("gufo-infoset", "ontology/information-items.ttl")));
    }

    private static Path sibling(String repo, String relative) {
        Path file = ROOT.resolve("..").resolve(repo).resolve(relative).normalize();
        if (!Files.isRegularFile(file)) {
            throw new IllegalStateException("sibling ontology is required and was not found: " + file);
        }
        return file;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
