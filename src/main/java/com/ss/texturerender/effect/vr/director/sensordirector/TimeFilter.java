package com.ss.texturerender.effect.vr.director.sensordirector;

/* JADX INFO: loaded from: classes3.dex */
public class TimeFilter {
    private static final double FILTER_COEFF = 0.949999988079071d;
    private static final int MIN_TIME_SAMPLE = 10;
    private double mFilteredTime;
    private int mSampleCount;
    private boolean mIsInit = false;
    private boolean isFilterValid = false;

    public void addSample(double d9) {
        if (!this.mIsInit) {
            this.mFilteredTime = d9;
            this.mIsInit = true;
            this.mSampleCount = 1;
            return;
        }
        this.mFilteredTime = (d9 * 0.050000011920928955d) + (this.mFilteredTime * FILTER_COEFF);
        int i7 = this.mSampleCount + 1;
        this.mSampleCount = i7;
        if (i7 > 10) {
            this.isFilterValid = true;
        }
    }

    public double getFilteredTime() {
        return this.mFilteredTime;
    }

    public boolean isFilterValid() {
        return this.isFilterValid;
    }
}
