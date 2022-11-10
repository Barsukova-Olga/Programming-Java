package markup;

import java.util.List;

public class Emphasis extends AbstractElement {
    public Emphasis(List<Element> elements) {
        super(elements);
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        sb.append("*");
        super.toMarkdown(sb);
        sb.append("*");
    }
}
