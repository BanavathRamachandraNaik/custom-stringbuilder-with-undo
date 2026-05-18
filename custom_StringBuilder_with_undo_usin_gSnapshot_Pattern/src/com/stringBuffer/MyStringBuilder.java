package com.stringBuffer;
import java.util.Stack;
public class MyStringBuilder {
    private char[] value;
    private int size;
    private Stack<String> history;
    public MyStringBuilder() {

        value = new char[16];
        size = 0;
        history = new Stack<>();
    }
    public MyStringBuilder(String str) {

        value = new char[Math.max(16, str.length() * 2)];
        size = 0;
        history = new Stack<>();

        append(str);
    }
    private void saveState() {

        history.push(this.toString());
    }
    private void ensureCapacity(int requiredCapacity) {

        if (requiredCapacity > value.length) {

            int newCapacity = value.length * 2;

            while (newCapacity < requiredCapacity) {
                newCapacity *= 2;
            }

            char[] newArray = new char[newCapacity];

            for (int i = 0; i < size; i++) {
                newArray[i] = value[i];
            }

            value = newArray;
        }
    }
    public MyStringBuilder append(String str) {

        saveState();

        ensureCapacity(size + str.length());

        for (int i = 0; i < str.length(); i++) {
            value[size++] = str.charAt(i);
        }

        return this;
    }
    public MyStringBuilder delete(int start, int end) {

        if (start < 0 || end > size || start > end) {
            throw new StringIndexOutOfBoundsException();
        }

        saveState();

        int shift = end - start;

        for (int i = start; i < size - shift; i++) {
            value[i] = value[i + shift];
        }

        size -= shift;

        return this;
    }
    public MyStringBuilder reverse() {

        saveState();

        int left = 0;
        int right = size - 1;

        while (left < right) {

            char temp = value[left];
            value[left] = value[right];
            value[right] = temp;

            left++;
            right--;
        }

        return this;
    }
    public void undo() {

        if (!history.isEmpty()) {

            String previous = history.pop();

            value = new char[Math.max(16, previous.length() * 2)];
            size = 0;

            for (int i = 0; i < previous.length(); i++) {
                value[size++] = previous.charAt(i);
            }
        }
    }

    public int length() {
        return size;
    }
    @Override
    public String toString() {
        return new String(value, 0, size);
    }
}