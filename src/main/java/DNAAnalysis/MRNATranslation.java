package DNAAnalysis;

import java.util.Map;

/** Translates an mRNA sequence from its first start codon into amino acids. */
public class MRNATranslation {
    private static final Map<String, String> CODON_TABLE = Map.ofEntries(
            Map.entry("UUU", "Phe"), Map.entry("UUC", "Phe"),
            Map.entry("UUA", "Leu"), Map.entry("UUG", "Leu"),
            Map.entry("UCU", "Ser"), Map.entry("UCC", "Ser"), Map.entry("UCA", "Ser"), Map.entry("UCG", "Ser"),
            Map.entry("UAU", "Tyr"), Map.entry("UAC", "Tyr"), Map.entry("UAA", "Stop"), Map.entry("UAG", "Stop"),
            Map.entry("UGU", "Cys"), Map.entry("UGC", "Cys"), Map.entry("UGA", "Stop"), Map.entry("UGG", "Trp"),
            Map.entry("CUU", "Leu"), Map.entry("CUC", "Leu"), Map.entry("CUA", "Leu"), Map.entry("CUG", "Leu"),
            Map.entry("CCU", "Pro"), Map.entry("CCC", "Pro"), Map.entry("CCA", "Pro"), Map.entry("CCG", "Pro"),
            Map.entry("CAU", "His"), Map.entry("CAC", "His"), Map.entry("CAA", "Gln"), Map.entry("CAG", "Gln"),
            Map.entry("CGU", "Arg"), Map.entry("CGC", "Arg"), Map.entry("CGA", "Arg"), Map.entry("CGG", "Arg"),
            Map.entry("AUU", "Ile"), Map.entry("AUC", "Ile"), Map.entry("AUA", "Ile"), Map.entry("AUG", "Met"),
            Map.entry("ACU", "Thr"), Map.entry("ACC", "Thr"), Map.entry("ACA", "Thr"), Map.entry("ACG", "Thr"),
            Map.entry("AAU", "Asn"), Map.entry("AAC", "Asn"), Map.entry("AAA", "Lys"), Map.entry("AAG", "Lys"),
            Map.entry("AGU", "Ser"), Map.entry("AGC", "Ser"), Map.entry("AGA", "Arg"), Map.entry("AGG", "Arg"),
            Map.entry("GUU", "Val"), Map.entry("GUC", "Val"), Map.entry("GUA", "Val"), Map.entry("GUG", "Val"),
            Map.entry("GCU", "Ala"), Map.entry("GCC", "Ala"), Map.entry("GCA", "Ala"), Map.entry("GCG", "Ala"),
            Map.entry("GAU", "Asp"), Map.entry("GAC", "Asp"), Map.entry("GAA", "Glu"), Map.entry("GAG", "Glu"),
            Map.entry("GGU", "Gly"), Map.entry("GGC", "Gly"), Map.entry("GGA", "Gly"), Map.entry("GGG", "Gly")
    );

    /**
     * Translates from the first AUG, reading complete codons until a stop codon.
     * Amino acids are returned as three-letter abbreviations separated by spaces.
     */
    public String translate(String sequence) {
        if (sequence == null) {
            throw new IllegalArgumentException("mRNA sequence must not be null");
        }
        String normalized = sequence.replaceAll("\\s+", "").toUpperCase();
        if (!normalized.matches("[ACGU]*")) {
            throw new IllegalArgumentException("mRNA contains invalid characters; expected A, C, G, or U");
        }

        int start = normalized.indexOf("AUG");
        if (start < 0) {
            throw new IllegalArgumentException("No AUG start codon found in mRNA sequence");
        }

        StringBuilder protein = new StringBuilder();
        for (int i = start; i + 3 <= normalized.length(); i += 3) {
            String codon = normalized.substring(i, i + 3);
            String aminoAcid = CODON_TABLE.get(codon);
            if ("Stop".equals(aminoAcid)) {
                break;
            }
            if (protein.length() > 0) {
                protein.append(' ');
            }
            protein.append(aminoAcid);
        }
        return protein.toString();
    }
}
