import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Читает справочник в формате XML.
 * Каждая запись выглядит так: <item city="..." street="..." house="..." floor="..." />
 * Используется StAX - он читает файл по частям и работает быстро.
 */
public class XmlAddressParser implements AddressParser {

    @Override
    public List<Address> parse(String path) throws Exception {
        List<Address> addresses = new ArrayList<>();

        try (InputStream input = Files.newInputStream(Paths.get(path))) {
            XMLStreamReader reader = XMLInputFactory.newInstance().createXMLStreamReader(input);

            while (reader.hasNext()) {
                int event = reader.next();
                if (event == XMLStreamConstants.START_ELEMENT
                        && reader.getLocalName().equals("item")) {
                    addresses.add(readItem(reader));
                }
            }
            reader.close();
        }
        return addresses;
    }

    private Address readItem(XMLStreamReader reader) {
        String city = reader.getAttributeValue(null, "city");
        String street = reader.getAttributeValue(null, "street");
        int house = Integer.parseInt(reader.getAttributeValue(null, "house"));
        int floor = Integer.parseInt(reader.getAttributeValue(null, "floor"));
        return new Address(city, street, house, floor);
    }
}