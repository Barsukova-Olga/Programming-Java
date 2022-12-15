package markup;

import java.util.List;

public class Strikeout extends AbstractElement {
    public Strikeout(List<Element> elements) {
        super(elements);
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        sb.append("~");
        super.toMarkdown(sb);
        sb.append("~");
    }

    @Override
    public void toHtml(StringBuilder sb) {
        sb.append("<s>");
        super.toHtml(sb);
        sb.append("</s>");
    }
}
