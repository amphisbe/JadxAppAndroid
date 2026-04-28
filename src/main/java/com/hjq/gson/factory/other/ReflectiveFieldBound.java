package com.hjq.gson.factory.other;

import g7.C3517a;
import g7.C3519c;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectiveFieldBound {
    private final boolean mDeserialized;
    private final String mFieldName;
    private final boolean mSerialized;

    public ReflectiveFieldBound(String str, boolean z3, boolean z7) {
        this.mFieldName = str;
        this.mSerialized = z3;
        this.mDeserialized = z7;
    }

    public String getFieldName() {
        return this.mFieldName;
    }

    public boolean isDeserialized() {
        return this.mDeserialized;
    }

    public boolean isSerialized() {
        return this.mSerialized;
    }

    public abstract void read(C3517a c3517a, Object obj) throws IllegalAccessException, IOException;

    public abstract void write(C3519c c3519c, Object obj) throws IllegalAccessException, IOException;

    public abstract boolean writeField(Object obj) throws IllegalAccessException, IOException;
}
