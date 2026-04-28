package com.google.protobuf;

import com.google.protobuf.Internal;

/* JADX INFO: renamed from: com.google.protobuf.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3092l1 implements Internal.EnumVerifier {
    static final Internal.EnumVerifier INSTANCE = new C3092l1();

    private C3092l1() {
    }

    @Override // com.google.protobuf.Internal.EnumVerifier
    public boolean isInRange(int i7) {
        return NullValue.forNumber(i7) != null;
    }
}
