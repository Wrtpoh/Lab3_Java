package ru.chernova.geometry;
import java.util.Objects;

public class Point2 implements Cloneable {
    int x;
    int y;

    public Point2(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Object clone() {
        return new Point2(this.x, this.y);
    }

    @Override
    public String toString() {
        return "{" + x + y + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point2)) return false;
        Point2 f = (Point2) obj;
        return this.x == f.x && this.y == f.y;
    }
}

