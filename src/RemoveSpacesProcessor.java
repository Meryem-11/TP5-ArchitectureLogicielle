public class RemoveSpacesProcessor implements Processor {

    public String process(String input) {
        return input.replace(" ", "");
    }
}