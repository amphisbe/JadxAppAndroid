package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    public static class a extends t {
        public a(long j, long j9, int i7, long j10, ByteBuffer byteBuffer) {
            super(j, j9, i7, j10, byteBuffer);
        }
    }

    public static a a(q qVar) throws IOException, s {
        t tVarA = d.a(qVar);
        return new a(tVarA.a(), tVarA.c(), tVarA.b(), tVarA.e(), tVarA.d());
    }
}
