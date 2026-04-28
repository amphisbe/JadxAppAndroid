package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC3100o0 {
    SCALAR(false),
    VECTOR(true),
    PACKED_VECTOR(true),
    MAP(false);

    private final boolean isList;

    EnumC3100o0(boolean z3) {
        this.isList = z3;
    }

    public boolean isList() {
        return this.isList;
    }
}
