package com.ss.texturerender.effect.vr.director.sensordirector;

import com.ss.texturerender.math.Vector3d;

/* JADX INFO: loaded from: classes3.dex */
public class LowPassFilter {
    private static final double MAX_TIME_STEP = 1.0d;
    private static final double MIN_TIME_STEP = 0.001d;
    private static final double NANOS_TO_SECONDS = 1.0E-9d;
    private long mLastTimestampNs;
    private int mNumSamples;
    private final double mTimeConstantSecs;
    private final Vector3d filteredData = new Vector3d();
    private final Vector3d temp = new Vector3d();
    private boolean mIsInit = false;

    public LowPassFilter(double d9) {
        this.mTimeConstantSecs = MAX_TIME_STEP / (d9 * 6.283185307179586d);
    }

    public void addSample(Vector3d vector3d, long j) {
        addWeightedSample(vector3d, j, MAX_TIME_STEP);
    }

    public void addWeightedSample(Vector3d vector3d, long j, double d9) {
        this.mNumSamples++;
        if (!this.mIsInit) {
            this.filteredData.set(vector3d);
            this.mLastTimestampNs = j;
            this.mIsInit = true;
            return;
        }
        if (j < this.mLastTimestampNs) {
            this.mLastTimestampNs = j;
            return;
        }
        double d10 = d9 * (j - r0) * NANOS_TO_SECONDS;
        if (d10 < MIN_TIME_STEP || d10 > MAX_TIME_STEP) {
            this.mLastTimestampNs = j;
            return;
        }
        double d11 = d10 / (this.mTimeConstantSecs + d10);
        this.filteredData.scale(MAX_TIME_STEP - d11);
        this.temp.set(vector3d);
        this.temp.scale(d11);
        Vector3d vector3d2 = this.temp;
        Vector3d vector3d3 = this.filteredData;
        Vector3d.add(vector3d2, vector3d3, vector3d3);
        this.mLastTimestampNs = j;
    }

    public Vector3d getFilteredData() {
        return this.filteredData;
    }

    public int getNumSamples() {
        return this.mNumSamples;
    }

    public long getRecentTime() {
        return this.mLastTimestampNs;
    }

    public boolean isIsInit() {
        return this.mIsInit;
    }
}
