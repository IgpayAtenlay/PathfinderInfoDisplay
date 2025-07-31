package constants;

import util.Formatting;

public enum Attributes {
    STRENGTH(),
    DEXTERITY(),
    CONSTITUTION(),
    INTELLIGENCE(),
    WISDOM(),
    CHARISMA();
    @Override
    public String toString() {
        return Formatting.firstLetterUpper(this.name());
    }
}
