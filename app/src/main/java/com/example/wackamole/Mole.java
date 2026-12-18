package com.example.wackamole;

import android.widget.ImageView;

/**
 * Represents one of the nine holes in the 3x3 Whack-a-Mole grid.
 * Holds the hole index, its ImageView and whether a mole is currently visible.
 * Corresponds to the Mole class in Appendix D (UML Class Diagram).
 */
public class Mole {
    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean isVisible) {
        this.isVisible = isVisible;
    }
}
