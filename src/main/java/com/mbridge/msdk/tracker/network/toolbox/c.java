package com.mbridge.msdk.tracker.network.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Comparator<byte[]> f28962e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f28963a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f28964b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28965c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28966d;

    public class a implements Comparator<byte[]> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public c(int i7) {
        this.f28966d = i7;
    }

    public synchronized byte[] a(int i7) {
        for (int i9 = 0; i9 < this.f28964b.size(); i9++) {
            byte[] bArr = this.f28964b.get(i9);
            if (bArr.length >= i7) {
                this.f28965c -= bArr.length;
                this.f28964b.remove(i9);
                this.f28963a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i7];
    }

    public synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f28966d) {
                this.f28963a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f28964b, bArr, f28962e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f28964b.add(iBinarySearch, bArr);
                this.f28965c += bArr.length;
                a();
            }
        }
    }

    private synchronized void a() {
        while (this.f28965c > this.f28966d) {
            byte[] bArrRemove = this.f28963a.remove(0);
            this.f28964b.remove(bArrRemove);
            this.f28965c -= bArrRemove.length;
        }
    }
}
