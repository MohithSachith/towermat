public abstract class Tower {
    int t;

    Tower(int t) {
        this.t = t;
    }

    abstract void push(int disk);
    abstract int pop();
}
