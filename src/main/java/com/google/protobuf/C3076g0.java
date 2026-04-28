package com.google.protobuf;

import com.google.protobuf.Field;
import com.google.protobuf.Internal;

/* JADX INFO: renamed from: com.google.protobuf.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3076g0 implements Internal.EnumVerifier {
    static final Internal.EnumVerifier INSTANCE = new C3076g0();

    private C3076g0() {
    }

    @Override // com.google.protobuf.Internal.EnumVerifier
    public boolean isInRange(int i7) {
        return Field.Kind.forNumber(i7) != null;
    }
}
