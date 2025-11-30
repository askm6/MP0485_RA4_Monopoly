package game;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private List<Property> spaces;

    public Board() {
        this.spaces = new ArrayList<>();
    }

    public void addProperty(Property property) {
        spaces.add(property);
    }

    public Property getSpace(int position) {
        if (position < 0 || position >= spaces.size()) {
            return null;
        }
        return spaces.get(position);
    }

    public int size() {
        return spaces.size();
    }

    public List<Property> getSpaces() {
        return spaces;
    }

    public void setSpaces(List<Property> spaces) {
        this.spaces = spaces;
    }
}
