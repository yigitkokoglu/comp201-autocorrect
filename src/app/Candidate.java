package app;

/**
 * TEMPORARY: replace with Yigit's Candidate class.
 */
public class Candidate {

    private String word;
    private int distance;     // edit distance
    private int frequency;    // count in big.txt

    public Candidate(String word, int distance, int frequency) {
        this.word = word;
        this.distance = distance;
        this.frequency = frequency;
    }

    public String getWord() {
        return word;
    }

    public int getDistance() {
        return distance;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    public String toString() {
        return word + " (d=" + distance + ", f=" + frequency + ")";
    }
}
