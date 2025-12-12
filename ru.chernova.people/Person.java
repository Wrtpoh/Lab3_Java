package ru.chernova.people;

public class Person {
    private final Name name;
    private int height;
    private final Person father;

    public Person(Name name, int height) {
        this(name, height, null);
    }

    public Person(Name name, int height, Person father) {
        if (name == null)
            throw new IllegalArgumentException("Имя человека не может быть null.");

        setHeightInternal(height);
        this.name = name;
        this.father = father;
    }

    public Name getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public Person getFather() {
        return father;
    }

    public void setHeight(int height) {
        setHeightInternal(height);
    }

    private void setHeightInternal(int height) {
        if (height <= 0 || height > 500)
            throw new IllegalArgumentException("Рост должен быть >0 и ≤500");
        this.height = height;
    }

    @Override
    public String toString() {
        return name + ", рост: " + height +
                (father != null ? ", отец: " + father.getName() : "");
    }
}

