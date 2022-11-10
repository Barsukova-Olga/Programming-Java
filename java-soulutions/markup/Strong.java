package markup;

import java.util.List;
public class Strong extends AbstractElement {

    public Strong(List<Element> elements) {
        super(elements);
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        sb.append("__");
        super.toMarkdown(sb);
        sb.append("__");
    }
}
