package com.ss.ttvideoengine.selector.shift;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
class Shift implements Comparable<Shift>, Serializable {
    private static final long serialVersionUID = 7003130400674500845L;
    public final double mDownThreshold;
    public final double mRate;
    public final double mUpThreshold;

    public Shift(double d9, double d10, double d11) {
        this.mRate = d9;
        this.mDownThreshold = d10;
        this.mUpThreshold = d11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shift)) {
            return false;
        }
        Shift shift = (Shift) obj;
        return Double.compare(shift.mRate, this.mRate) == 0 && Double.compare(shift.mDownThreshold, this.mDownThreshold) == 0 && Double.compare(shift.mUpThreshold, this.mUpThreshold) == 0;
    }

    public double getMedianThreshold() {
        return (this.mDownThreshold + this.mUpThreshold) / 2.0d;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.mRate);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.mDownThreshold);
        int i7 = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.mUpThreshold);
        return (i7 * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public String toString() {
        return "Shift{mRate=" + this.mRate + ", mDownThreshold=" + this.mDownThreshold + ", mUpThreshold=" + this.mUpThreshold + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(Shift shift) {
        return Double.compare(this.mRate, shift.mRate);
    }
}
