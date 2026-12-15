/**
 * The type News.
 * @author emp81
 * @version 0.1
 */
public class News {
    // title of the news
    private String title;
    // text of the news
    private String text;
    // source of the news
    private String source;

    /**
     * Instantiates a new News.
     *
     * @param title  the title
     * @param text   the text
     * @param source the source
     */
    public News(String title, String text, String source) {
        this.title = title;
        this.text = text;
        this.source = source;
    }

    /**
     * convert a news to string
     * @return string of the news
     */
    @Override
    public String toString() {
        return "title: " + title + '\t'
                + "source: " + source
                + '\n' + text + '\n';
    }
}
