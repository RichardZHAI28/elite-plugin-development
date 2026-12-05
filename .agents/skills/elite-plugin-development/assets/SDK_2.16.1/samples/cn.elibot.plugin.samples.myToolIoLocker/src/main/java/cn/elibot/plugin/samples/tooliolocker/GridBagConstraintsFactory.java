package cn.elibot.plugin.samples.tooliolocker;

import java.awt.*;

public class GridBagConstraintsFactory {
    private int defaultWidthX = 1;
    private int defaultWidthY = 1;
    private int defaultAnchor = GridBagConstraints.NORTHWEST;
    private int defaultFill = GridBagConstraints.BOTH;
    private Insets defaultInsets = new Insets(2, 2, 2, 2);
    private int defaultPadX = 0;
    private int defaultPadY = 0;

    public GridBagConstraintsFactory() {
    }

    public void setAnchorAndFill(int anchor, int fill) {
        this.setDefaultAnchor(anchor);
        this.setDefaultFill(fill);
    }

    public void setNoInsets() {
        this.setDefaultInsets(new Insets(0, 0, 0, 0));
    }

    public void setPadding(int padx, int pady) {
        this.setDefaultPadX(padx);
        this.setDefaultPadY(pady);
    }

    public void setDefaultAnchor(int defaultAnchor) {
        this.defaultAnchor = defaultAnchor;
    }

    public void setDefaultFill(int defaultFill) {
        this.defaultFill = defaultFill;
    }

    public void setDefaultInsets(Insets defaultInsets) {
        this.defaultInsets = defaultInsets;
    }

    public void setDefaultPadX(int defaultPadX) {
        this.defaultPadX = defaultPadX;
    }

    public void setDefaultPadY(int defaultPadY) {
        this.defaultPadY = defaultPadY;
    }

    public void setDefaultWidthX(int defaultWidthX) {
        this.defaultWidthX = defaultWidthX;
    }

    public void setDefaultWidthY(int defaultWidthY) {
        this.defaultWidthY = defaultWidthY;
    }

    public GridBagConstraints createExpanding(int x, int y) {
        return this.createExpanding(x, y, this.defaultWidthX, this.defaultWidthY);
    }

    public GridBagConstraints createExpanding(int x, int y, int widthx, int widthy) {
        return this.create(x, y, widthx, widthy, 1.0D, 1.0D);
    }

    public GridBagConstraints createExpandingHorizontal(int x, int y, int widthx, int widthy) {
        return this.create(x, y, widthx, widthy, 1.0D, 0.0D);
    }

    public GridBagConstraints createExpandingVertical(int x, int y, int widthx, int widthy) {
        return this.create(x, y, widthx, widthy, 0.0D, 1.0D);
    }

    public GridBagConstraints createCollapsing(int x, int y) {
        return this.createCollapsing(x, y, this.defaultWidthX, this.defaultWidthY);
    }

    public GridBagConstraints createCollapsing(int x, int y, int widthx, int widthy) {
        return this.create(x, y, widthx, widthy, 0.0D, 0.0D);
    }

    public GridBagConstraints create(int x, int y, double weightx, double weighty) {
        return this.create(x, y, this.defaultWidthX, this.defaultWidthY, weightx, weighty);
    }

    public GridBagConstraints create(int x, int y, int widthx, int widthy, double weightx, double weightY) {
        return new GridBagConstraints(x, y, widthx, widthy, weightx, weightY, this.defaultAnchor, this.defaultFill, this.defaultInsets, this.defaultPadX, this.defaultPadY);
    }
}