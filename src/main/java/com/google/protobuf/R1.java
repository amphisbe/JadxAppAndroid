package com.google.protobuf;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes3.dex */
public final class R1 implements Internal.EnumVerifier {
    static final Internal.EnumVerifier INSTANCE = new R1();

    private R1() {
    }

    @Override // com.google.protobuf.Internal.EnumVerifier
    public boolean isInRange(int i7) {
        return Syntax.forNumber(i7) != null;
    }
}
