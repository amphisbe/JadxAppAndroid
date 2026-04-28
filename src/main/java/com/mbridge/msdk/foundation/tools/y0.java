package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
class y0 implements FastKV.b<Set<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final y0 f26002a = new y0();

    private y0() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<String> a(byte[] bArr, int i7, int i9) {
        int i10;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i9 > 0) {
            a0 a0Var = new a0(bArr, i7);
            int i11 = i7 + i9;
            while (true) {
                i10 = a0Var.f25841b;
                if (i10 >= i11) {
                    break;
                }
                linkedHashSet.add(a0Var.e(a0Var.g()));
            }
            if (i10 != i11) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i7 = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i7] = -1;
            } else {
                int iB = a0.b(str);
                strArr[i7] = str;
                iArr[i7] = iB;
                iF = a0.f(iB) + iB + iF;
            }
            i7++;
        }
        a0 a0Var = new a0(iF);
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = iArr[i9];
            a0Var.h(i10);
            if (i10 >= 0) {
                a0Var.c(strArr[i9]);
            }
        }
        return a0Var.f25840a;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public String a() {
        return "StringSet";
    }
}
