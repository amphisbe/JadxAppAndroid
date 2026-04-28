package com.google.gson;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f20651b;

    public /* synthetic */ m(H h9, int i7) {
        this.f20650a = i7;
        this.f20651b = h9;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        switch (this.f20650a) {
            case 0:
                return new AtomicLong(((Number) this.f20651b.read(c3517a)).longValue());
            case 1:
                ArrayList arrayList = new ArrayList();
                c3517a.d();
                while (c3517a.u()) {
                    arrayList.add(Long.valueOf(((Number) this.f20651b.read(c3517a)).longValue()));
                }
                c3517a.m();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i7 = 0; i7 < size; i7++) {
                    atomicLongArray.set(i7, ((Long) arrayList.get(i7)).longValue());
                }
                return atomicLongArray;
            default:
                if (c3517a.Z() != EnumC3518b.f32370i) {
                    return this.f20651b.read(c3517a);
                }
                c3517a.U();
                return null;
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        switch (this.f20650a) {
            case 0:
                this.f20651b.write(c3519c, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c3519c.h();
                int length = atomicLongArray.length();
                for (int i7 = 0; i7 < length; i7++) {
                    this.f20651b.write(c3519c, Long.valueOf(atomicLongArray.get(i7)));
                }
                c3519c.m();
                break;
            default:
                if (obj == null) {
                    c3519c.q();
                } else {
                    this.f20651b.write(c3519c, obj);
                }
                break;
        }
    }
}
