import DNAAnalysis.MRNATranslation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MRNATranslationTest {
    private final MRNATranslation translation = new MRNATranslation();

    @Test
    void startsAtFirstAugAndStopsBeforeStopCodon() {
        assertEquals("Met Ala Gly", translation.translate("CCCAUGGCU GGUUAA AAG"));
    }

    @Test
    void usesTheFirstStartCodon() {
        // Remove the visual separator before translating: after the first AUG,
        // codons are read continuously in that reading frame (AAA, AUG, CCC, UGA).
        assertEquals("Met Lys Met Pro", translation.translate("AUGAAA AUGCCCUGA"));
    }

    @Test
    void ignoresAllBasesAfterStopIncludingIncompleteCodon() {
        assertEquals("Met Ala", translation.translate("AUGGCUUAAAC"));
    }

    @Test
    void discardsOneOrTwoTrailingBasesWhenNoStopCodonIsPresent() {
        assertEquals("Met Ala", translation.translate("AUGGCUAC"));
        assertEquals("Met Ala", translation.translate("AUGGCUA"));
    }

    @Test
    void reportsWhetherTranslationEncounteredAStopCodon() {
        MRNATranslation.TranslationResult stopped = translation.translateWithStatus("AUGGCUUAAAC");
        MRNATranslation.TranslationResult incomplete = translation.translateWithStatus("AUGGCUAC");

        assertEquals("Met Ala", stopped.aminoAcids());
        assertTrue(stopped.stopCodonFound());
        assertEquals("Met Ala", incomplete.aminoAcids());
        assertFalse(incomplete.stopCodonFound());
    }

    @Test
    void rejectsSequenceWithoutStartCodon() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> translation.translate("GCUUAA")
        );
        assertEquals("No AUG start codon found in mRNA sequence", exception.getMessage());
    }

    @Test
    void rejectsNonRnaBases() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> translation.translate("AUGCAT")
        );
        assertEquals("mRNA contains invalid characters; expected A, C, G, or U", exception.getMessage());
    }

    @Test
    void rejectsNullSequence() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> translation.translate(null)
        );
        assertEquals("mRNA sequence must not be null", exception.getMessage());
    }

    @Test
    void rejectsDigitsAndPunctuation() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> translation.translate("AUG123!")
        );
        assertTrue(exception.getMessage().contains("expected A, C, G, or U"));
    }
}
