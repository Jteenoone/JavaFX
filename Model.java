package org.example.javafx;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Model {
    private IntegerProperty count = new SimpleIntegerProperty(0);

    public int getCount() {
        return count.get();
    }

    public void inc() {
        count.set(getCount() + 1);
    }

    public void dec() {
        count.set(getCount() - 1);
    }
    public IntegerProperty countProperty() {
        return count;
    }
}
