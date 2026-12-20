package com.example.assignmenttwo;

import android.widget.ImageView;

public class Mole {
    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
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

    /** The hole remains visible; only its image changes. */
    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole :
                R.drawable.img_without_mole);
        imageView.setContentDescription(imageView.getContext().getString(
                visible ? R.string.hole_active : R.string.hole_empty));
    }
}
