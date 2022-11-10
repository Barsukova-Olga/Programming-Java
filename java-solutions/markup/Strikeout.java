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
}
