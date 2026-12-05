package st.extreme.calling;

import org.apache.html.dom.HTMLLinkElementImpl;
import org.apache.wml.WMLElement;
import org.apache.xerces.parsers.SAXParser;
import org.apache.xml.serialize.HTMLSerializer;
import org.xml.sax.SAXException;

import java.io.IOException;

public class Xerces {

    public void document() throws SAXException {
        HTMLSerializer serializer = new HTMLSerializer();
        serializer.startDocument();
        serializer.endDocument();
    }

    public void parse(String input) throws IOException, SAXException {
        SAXParser p = new SAXParser();
        p.parse(input);
    }

    public int getElementType() {
        return WMLElement.DOCUMENT_NODE;
    }

    public int getLinkType() {
        return HTMLLinkElementImpl.ELEMENT_DEFINITION_NODE;
    }
}
