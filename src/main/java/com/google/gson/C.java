package com.google.gson;

import g7.C3517a;

/* JADX INFO: loaded from: classes3.dex */
public enum C extends F {
    public C() {
        super("LAZILY_PARSED_NUMBER", 1);
    }

    @Override // com.google.gson.G
    public final Number readNumber(C3517a c3517a) {
        return new c7.h(c3517a.X());
    }
}
