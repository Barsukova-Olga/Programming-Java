package markup;

import java.util.List;

public abstract class AbstractElement implements Element {
    private final List<Element> elements;

    public AbstractElement(List<Element> elements) {
        this.elements = elements;
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        for (Element element : elements) {
            element.toMarkdown(sb);
        }
    }

    @Override
    public void toHtml(StringBuilder sb) {
        for (Element element : elements) {
            element.toHtml(sb);
        }
    }
}
