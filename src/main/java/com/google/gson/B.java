package com.google.gson;

import g7.C3517a;

/* JADX INFO: loaded from: classes3.dex */
public enum B extends F {
    public B() {
        super("DOUBLE", 0);
    }

    @Override // com.google.gson.G
    public final Number readNumber(C3517a c3517a) {
        return Double.valueOf(c3517a.I());
    }
}
