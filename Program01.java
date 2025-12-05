import java.util.ArrayList;

/**
 * Program 01: String Manipulation and Data Processing.
 * Compares DNA strands by translating them into amino acid sequences.
 */
public class Program01 {

    /**
     * Converts a DNA string into codons (groups of 3 characters).
     *
     * @param dna the DNA sequence (e.g. "TTCCATACTAGT")
     * @return an ArrayList of codon strings (e.g. ["TTC", "CAT", "ACT", "AGT"])
     */
    public static ArrayList<String> DNAToCodons(String dna) {
        ArrayList<String> codons = new ArrayList<>();
        for (int i = 0; i + 2 < dna.length(); i += 3) {
            String codon = dna.substring(i, i + 3);
            codons.add(codon);
        }
        return codons;
    }

    /**
     * Converts a single codon into its amino acid (single-letter code).
     * Use the codon table from the lab handout and fill in all cases.
     *
     * @param codon a 3-letter DNA codon (e.g. "TTC")
     * @return a 1-letter String representing the amino acid (e.g. "F")
     */
    public static String CodonToAminoAcid(String codon) {
        // Make sure codon is uppercase
        codon = codon.toUpperCase();

        // TODO: Fill in all mappings using the table in the PDF.
        // Here are a few examples to get you started:
        switch (codon) {
            case "TTT":
            case "TTC":
                return "F"; // Phenylalanine
            case "TTA":
            case "TTG":
            case "CTT":
            case "CTC":
            case "CTA":
            case "CTG":
                return "L"; // Leucine
            // ... add all other codons from the table ...
            case "TAA":
            case "TAG":
            case "TGA":
                return "*"; // Stop codon
            default:
                // Unknown codon - you can return "?" or throw an error
                return "?";
        }
    }

    /**
     * Converts a DNA sequence into its amino acid sequence.
     *
     * @param dna the DNA sequence
     * @return an ArrayList of 1-letter amino acid Strings
     */
    public static ArrayList<String> dna_to_amino_acid(String dna) {
        ArrayList<String> codons = DNAToCodons(dna);
        ArrayList<String> aminoSeq = new ArrayList<>();

        for (String codon : codons) {
            String aa = CodonToAminoAcid(codon);
            aminoSeq.add(aa);
        }
        return aminoSeq;
    }

    /**
     * Checks whether two amino-acid sequences are exactly the same.
     *
     * @param aminoSeq1 first amino-acid sequence
     * @param aminoSeq2 second amino-acid sequence
     * @return true if they match exactly, false otherwise
     */
    public static boolean is_match(ArrayList<String> aminoSeq1,
                                   ArrayList<String> aminoSeq2) {
        if (aminoSeq1.size() != aminoSeq2.size()) {
            return false;
        }
        for (int i = 0; i < aminoSeq1.size(); i++) {
            if (!aminoSeq1.get(i).equals(aminoSeq2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String DNA1 = "CTGATATTGTATCCGGCCGAA";
        String DNA2 = "CTAGCCGGTGGTTATTAATAGTAAACTATTCCA";
        String DNA3 = "TTAATCCTCTACCCCGCAGAG";

        ArrayList<String> aa1 = dna_to_amino_acid(DNA1);
        ArrayList<String> aa2 = dna_to_amino_acid(DNA2);
        ArrayList<String> aa3 = dna_to_amino_acid(DNA3);

        System.out.println("DNA1 vs DNA2: " + is_match(aa1, aa2));
        System.out.println("DNA1 vs DNA3: " + is_match(aa1, aa3));
        System.out.println("DNA2 vs DNA3: " + is_match(aa2, aa3));
    }
}
