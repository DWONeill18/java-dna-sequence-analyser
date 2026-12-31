import DNAAnalysis.MRNATranslation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void rejectsSequenceWithoutStartCodon() {
        assertThrows(IllegalArgumentException.class, () -> translation.translate("GCUUAA"));
    }

    @Test
    void rejectsNonRnaBases() {
        assertThrows(IllegalArgumentException.class, () -> translation.translate("AUGCAT"));
    }
}
