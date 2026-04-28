package com.google.protobuf;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class X {
    private final int number;
    private final Object object;

    public X(Object obj, int i7) {
        this.object = obj;
        this.number = i7;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof X)) {
            return false;
        }
        X x3 = (X) obj;
        return this.object == x3.object && this.number == x3.number;
    }

    public int hashCode() {
        return (System.identityHashCode(this.object) * ExifInterface.COLOR_SPACE_UNCALIBRATED) + this.number;
    }
}
