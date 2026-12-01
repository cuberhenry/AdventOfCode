package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 * An object that represents any part of a JSON object
 */
public class JsonObject implements Iterable<JsonObject> {
    /**
     * An enum representing the different components of a JSON object
     */
    public enum ObjectType {
        OBJECT,
        LIST,
        FLOAT,
        BOOLEAN,
        STRING
    }

    /**
     * The type of object this object is
     */
    private ObjectType type;
    /**
     * If this is a JSON object, the keys with their values
     */
    private HashMap<String,JsonObject> fields;
    /**
     * If this is a list, the list of contained items
     */
    private ArrayList<JsonObject> listItems;
    /**
     * If this is a float, the value of the float
     */
    private float floatValue;
    /**
     * If this is a boolean, the value of the boolean
     */
    private boolean boolValue;
    /**
     * If this is a string, the value of the string
     */
    private String stringValue;

    /**
     * A constructor with a scanner input
     * 
     * @param sc a scanner over a JSON string
     */
    public JsonObject(Scanner sc){
        String input = Library.trim(sc.next(),',');
        if (input.equals("{")){
            type = ObjectType.OBJECT;
            fields = new HashMap<>();
            input = Library.trim(sc.next(),',');

            while (!input.equals("}")){
                fields.put(Library.trim(Library.trim(input,':'),'"'),new JsonObject(sc));
                input = Library.trim(sc.next(),',');
            }
        }else if (input.equals("[")){
            type = ObjectType.LIST;
            listItems = new ArrayList<>();
            listItems.add(new JsonObject(sc));

            while (listItems.getLast().exists()){
                listItems.add(new JsonObject(sc));
            }
            listItems.removeLast();
        }else if (Character.isDigit(input.charAt(0))){
            type = ObjectType.FLOAT;
            floatValue = Float.parseFloat(input);
        }else if (input.equals("true") || input.equals("false")){
            type = ObjectType.BOOLEAN;
            boolValue = Boolean.parseBoolean(input);
        }else if (!input.equals("]")){
            type = ObjectType.STRING;
            stringValue = Library.trim(input,'"');
        }
    }

    /**
     * Returns whether the JSON object has a type
     * 
     * @return whether the object has a type
     */
    public boolean exists(){
        return type != null;
    }

    /**
     * Gets the type of the object
     * 
     * @return the type of the object
     */
    public ObjectType getType(){
        return type;
    }

    /**
     * If the object is a JSON object, returns the value given a key
     * 
     * @param key   the key to check for
     * @return      the value at the given key
     */
    public JsonObject get(String key){
        if (type != ObjectType.OBJECT){
            throw new RuntimeException("JsonObject is not Object, trying to access \"" + key + '"');
        }
        return fields.get(key);
    }

    /**
     * If the object is a list, returns an iterator over the list
     * 
     * @return an iterator over the list
     */
    public Iterator<JsonObject> iterator() {
        if (type != ObjectType.LIST){
            throw new RuntimeException("JsonObject is not List, trying to iterate");
        }
        return listItems.iterator();
    }

    /**
     * If the object is a float, gets the float value
     * 
     * @return the float value
     */
    public float getFloat(){
        if (type != ObjectType.FLOAT){
            throw new RuntimeException("JsonObject is not Float");
        }
        return floatValue;
    }

    /**
     * If the object is a boolean, gets the boolean value
     * 
     * @return the boolean value
     */
    public boolean getBoolean(){
        if (type != ObjectType.BOOLEAN){
            throw new RuntimeException("JsonObject is not Boolean");
        }
        return boolValue;
    }

    /**
     * If the object is a string, gets the string value
     * 
     * @return the string value
     */
    public String getString(){
        if (type != ObjectType.STRING){
            throw new RuntimeException("JsonObject is not String");
        }
        return stringValue;
    }
}