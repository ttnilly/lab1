import java.util.List;

public interface AddressParser {

    List<Address> parse(String path) throws Exception;
}