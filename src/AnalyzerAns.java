import java.util.Set;

public class AnalyzerAns {

    private int wordCount = 0;
    private int spaceCount = 0;
    private int lengthCount = 0;
    private int linesCount = 0;
    private int UniqueCharCount = 0;
    private int tabsCount = 0;

    public int getSpaceCount() {
        return spaceCount;
    }

    public int getUniqueCharCount() {
        return UniqueCharCount;
    }

    public int getWordCount() {
        return wordCount;
    }

    public int getLengthCount() {
        return lengthCount;
    }

    public int getLinesCount() {
        return linesCount;
    }

    public int getTabsCount() {
        return tabsCount;
    }

    public AnalyzerAns(String text, char c) {
        analyze(text, c);
    }
    public AnalyzerAns(String text) {
        analyze(text);
    }

    void analyze(String text, char c) {
        this.wordCount = wordCount(text);
        this.tabsCount = tabsCount(text);
        this.UniqueCharCount = charCount(text, c);
        this.linesCount = linesCount(text);
        this.lengthCount = lengthCount(text);
        this.spaceCount = spaceCount(text);
    }

    void analyze(String text) {
        this.wordCount = wordCount(text);
        this.tabsCount = tabsCount(text);
        this.linesCount = linesCount(text);
        this.lengthCount = lengthCount(text);
        this.spaceCount = spaceCount(text);
    }

    public static void main(String[] args) {
        AnalyzerAns an=new AnalyzerAns("getUniqueCharCount getUniqueCharCount",'C');
        System.out.println(an);
    }
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Analyze{");
        sb.append("wordCount=").append(wordCount);
        sb.append(", spaceCount=").append(spaceCount);
        sb.append(", lengthCount=").append(lengthCount);
        sb.append(", linesCount=").append(linesCount);
        sb.append(", UniqueCharCount=").append(UniqueCharCount);
        sb.append(", tabsCount=").append(tabsCount);
        sb.append('}');
        return sb.toString();
    }

    public int wordCount(String Text) {
        String[] arr = Text.split("[\\n\\s\\t]");
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!arr[i].isBlank()) {
                count++;
            }
        }
        return count;
    }

    public int linesCount(String Text) {
        String[] arr = Text.split("[\\n]");
        if (arr.length == 1 && arr[0].isBlank()) {
            return 0;
        }
        return arr.length;
    }

    public int lengthCount(String Text) {
        return Text.length();
    }

    public int spaceCount(String Text) {
        int count = 0;
        for (int i = 0; i < Text.length(); i++) {
            if (Text.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    public int charCount(String Text, char c) {
        int count = 0;
        for (int i = 0; i < Text.length(); i++) {
            if (Text.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public int tabsCount(String Text) {
        String[] arr = Text.split("[\\t]");
        if (arr.length == 1 && arr[0].isBlank()) {
            return 0;
        }
        return arr.length - 1;
    }
    
}
