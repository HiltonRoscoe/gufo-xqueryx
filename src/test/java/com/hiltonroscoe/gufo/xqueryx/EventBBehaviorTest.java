package com.hiltonroscoe.gufo.xqueryx;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The stylesheet mapping is one context, one abstract machine, and one flag
 * refinement. A formula EventBText rejects stays in the registry.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String COVERAGE = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";

    @Test
    void translationMatchesTheRegistry() throws Exception {
        Path eventb = ROOT.resolve("eventb");
        Path development = eventb.resolve("translation");
        assertFalse(hasRodinSave(development), development.toString());
        Path generated = CamilleProject.generate(development);
        String registry = Files.readString(eventb.resolve("behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("owl:imports <" + COVERAGE + ">"));
        assertFalse(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xquery"));
        assertTrue(registry.contains("It is not a flag and it is not an action of a machine."));
        Set<String> ids = EventBText.check(generated, registry, "xqueryx:Behavior-");
        assertTrue(ids.contains("xqueryx:Behavior-translate"));
        assertTrue(ids.contains("xqueryx:Behavior-translate-done"));
        assertTrue(ids.contains("xqueryx:Behavior-reject-concatenate"));
        assertTrue(ids.contains("xqueryx:Behavior-reject-eqname"));
        assertEquals(27, ids.size());
        String flag = Files.readString(generated.resolve("XqxTranslate_flag.bum"), StandardCharsets.UTF_8);
        assertTrue(flag.contains("phase=translated\u21d4translatedFlag=TRUE"));
        String abstractMachine = Files.readString(generated.resolve("XqxTranslate.bum"), StandardCharsets.UTF_8);
        assertTrue(abstractMachine.contains("phase \u2254 translated"));
        try (var walk = Files.walk(eventb)) {
            for (Path file : walk.filter(path -> path.getFileName().toString().endsWith(".camille")).toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertFalse(text.indexOf('\u2322') >= 0, file.toString());
                assertFalse(text.indexOf('\u2200') >= 0, file.toString());
                assertFalse(text.indexOf('\u00ac') >= 0, file.toString());
                assertFalse(text.indexOf('"') >= 0, file.toString());
            }
        }
        assertRejection("text \u2254 left \u2322 right", true);
        assertRejection("\u00ac(top=module)", false);
        assertTrue(registry.contains("not Event-B text at '\u2322' in text \u2254 left \u2322 right"));
        assertTrue(registry.contains("not Event-B text at '\u2200' in \u2200child\u00b7child\u2208children\u21d2rendered(child)"));
        assertTrue(registry.contains("not Event-B text at '\u00ac' in \u00ac(position=last)"));
        assertTrue(registry.contains("not Event-B text at '\u00ac' in \u00ac(top=module)"));
        assertTrue(registry.contains("not Event-B text at '\u00ac' in \u00ac(prefix\u2208Name)\u2227(name=node\u2228name=item)"));
        assertTrue(registry.contains("has unknown operator replace"));
        assertTrue(registry.contains("has unknown operator encode"));
        assertTrue(registry.contains("ill-typed name\u21a6prefix\u2208hasPrefix"));
        assertTrue(registry.contains("ill-typed name\u21a6uri\u2208hasUri"));
        assertTrue(registry.contains("ill-typed name\u21a6local\u2208hasName"));
        assertTrue(registry.contains("not-imported https://hiltonroscoe.com/ns/gufo/xqsem#"));
        assertTrue(registry.contains("not-imported https://hiltonroscoe.com/ns/gufo/xqup#language"));
        assertTrue(registry.contains("not-imported https://hiltonroscoe.com/ns/gufo/xpath-functions#"));
        for (String relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/grammar.ttl",
                "ontology/grammar-abox.ttl",
                "ontology/alignment.ttl")) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains(COVERAGE), relative);
        }
    }

    private static void assertRejection(String formula, boolean assignment) {
        RuntimeException rejected = assertThrows(RuntimeException.class, () -> {
            if (assignment) {
                EventBText.parseAssignment(formula);
            } else {
                EventBText.parsePredicate(formula);
            }
        });
        assertTrue(rejected.getMessage().contains("not Event-B text"), rejected.getMessage());
    }

    private static boolean hasRodinSave(Path directory) throws Exception {
        try (var files = Files.list(directory)) {
            return files.anyMatch(file -> {
                String name = file.getFileName().toString();
                return name.endsWith(".buc") || name.endsWith(".bum") || name.endsWith(".bpr")
                        || name.endsWith(".bps") || name.endsWith(".bpo")
                        || name.endsWith(".bcm") || name.endsWith(".bcc");
            });
        }
    }
}
