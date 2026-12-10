// RecursionDepthTracker.java — provided utility, do not modify
public class RecursionDepthTracker {
    private int current = 0;
    private int max = 0;
    public void enter() { current++; max = Math.max(max, current); }
    public void exit() { current--; }
    public int getMaxDepth() { return max; }
}
