package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/**
 * An object that represents any part of a JSON object.
 */
public class JsonObject implements Iterable<JsonObject> {
    /**
     * An enum representing the different components of a JSON object.
     */
    public enum ObjectType {
        OBJECT,
        LIST,
        FLOAT,
        BOOLEAN,
        STRING
    }

    /**
     * The type of object this object is.
     */
    private ObjectType type;
    /**
     * If this is a JSON object, the keys with their values.
     */
    private HashMap<String, JsonObject> fields;
    /**
     * If this is a list, the list of contained items.
     */
    private ArrayList<JsonObject> listItems;
    /**
     * If this is a float, the value of the float.
     */
    private float floatValue;
    /**
     * If this is a boolean, the value of the boolean.
     */
    private boolean boolValue;
    /**
     * If this is a string, the value of the string.
     */
    private String stringValue;

    /**
     * A constructor with the JSON object as a string.
     * 
     * @param string a JSON string
     */
    public JsonObject(String string) {
        this(new StringParser(string));
    }

    public JsonObject(StringParser parser) {
        switch (parser.peek()) {
            case '{' -> {
                type = ObjectType.OBJECT;
                fields = new HashMap<>();
                while (parser.next() != '}') {
                    String key = new JsonObject(parser).getString();
                    parser.next();
                    fields.put(key, new JsonObject(parser));
                }
            }
            case '[' -> {
                type = ObjectType.LIST;
                listItems = new ArrayList<>();
                while (parser.next() != ']') {
                    listItems.add(new JsonObject(parser));
                }
            }
            case '"' -> {
                type = ObjectType.STRING;
                parser.next();
                StringBuilder builder = new StringBuilder();
                while (parser.peek() != '"') {
                    builder.append(parser.next());
                }
                parser.next();
                stringValue = builder.toString();
            }
            case 't', 'f' -> {
                type = ObjectType.BOOLEAN;
                boolValue = parser.next() == 't';
                while (Character.isAlphabetic(parser.next())) {
                    // Skip all the rest of the boolean's name
                }
            }
            default -> {
                type = ObjectType.FLOAT;
                StringBuilder num = new StringBuilder();
                while ("-0123456789.".contains("" + parser.peek())) {
                    num.append(parser.next());
                }
                floatValue = Float.parseFloat(num.toString());
            }
        }
    }

    /**
     * Returns whether the JSON object has a type.
     * 
     * @return whether the object has a type
     */
    public boolean exists() {
        return type != null;
    }

    /**
     * Gets the type of the object.
     * 
     * @return the type of the object
     */
    public ObjectType getType() {
        return type;
    }

    /**
     * If the object is a JSON object, returns the value given a key.
     * 
     * @param key the key to check for
     * @return the value at the given key
     */
    public JsonObject get(String key) {
        if (type != ObjectType.OBJECT) {
            throw new RuntimeException("JsonObject is not Object, trying to access \"" + key + '"');
        }
        return fields.get(key);
    }

    /**
     * If the object is a JSON object, returns whether it has the given key.
     * 
     * @param key the key to check for
     * @return whether the key exists in the object
     */
    public boolean containsKey(String key) {
        if (type != ObjectType.OBJECT) {
            throw new RuntimeException("JsonObject is not Object, trying to access \"" + key + '"');
        }
        return fields.containsKey(key);
    }

    /**
     * If the object is a JSON object, returns its set of keys.
     * 
     * @return the object's set of keys
     */
    public Set<String> keySet() {
        if (type != ObjectType.OBJECT) {
            throw new RuntimeException("JsonObject is not Object, trying to get key set");
        }
        return fields.keySet();
    }

    public boolean containsValue(String value) {
        if (type != ObjectType.OBJECT) {
            throw new RuntimeException("JsonObject is not Object, trying to access value " + value);
        }
        for (JsonObject object : fields.values()) {
            if (object.getType() == ObjectType.STRING && object.getString().equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<JsonObject> iterator() {
        if (type != ObjectType.LIST) {
            throw new RuntimeException("JsonObject is not List, trying to iterate");
        }
        return listItems.iterator();
    }

    /**
     * If the object is a float, gets the float value.
     * 
     * @return the float value
     */
    public float getFloat() {
        if (type != ObjectType.FLOAT) {
            throw new RuntimeException("JsonObject is not Float");
        }
        return floatValue;
    }

    /**
     * If the object is a boolean, gets the boolean value.
     * 
     * @return the boolean value
     */
    public boolean getBoolean() {
        if (type != ObjectType.BOOLEAN) {
            throw new RuntimeException("JsonObject is not Boolean");
        }
        return boolValue;
    }

    /**
     * If the object is a string, gets the string value.
     * 
     * @return the string value
     */
    public String getString() {
        if (type != ObjectType.STRING) {
            throw new RuntimeException("JsonObject is not String");
        }
        return stringValue;
    }

    @Override
    public String toString() {
        return switch (getType()) {
            case OBJECT -> {
                StringBuilder string = new StringBuilder("{");
                for (String key : keySet()) {
                    string.append("\"").append(key).append("\": ").append(get(key)).append(", ");
                }
                string.delete(string.length() - 2, string.length());
                string.append("}");
                yield string.toString();
            }
            case LIST -> {
                StringBuilder string = new StringBuilder("[");
                for (JsonObject object : this) {
                    string.append(object).append(", ");
                }
                string.delete(string.length() - 2, string.length());
                string.append("]");
                yield string.toString();
            }
            case FLOAT -> Float.toString(floatValue);
            case BOOLEAN -> Boolean.toString(boolValue);
            case STRING -> "\"" + stringValue + "\"";
        };
    }
}