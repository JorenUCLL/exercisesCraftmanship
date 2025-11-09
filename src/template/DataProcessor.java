package template;

public abstract class DataProcessor {

    public final void process() {
        loadData();
        if (shouldTranform()) {
            transformData();
        }
        saveData();
    }

    protected abstract void loadData();
    protected abstract void transformData();
    protected abstract void saveData();

    protected boolean shouldTranform() {
        return true;
    }
}
