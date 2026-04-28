package com.bumptech.glide.load.data;

import K2.x;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L2.a f16622c = new L2.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16624b;

    public h() {
        this.f16623a = 0;
        this.f16624b = new HashMap();
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
        switch (this.f16623a) {
            case 1:
            case 2:
                break;
            default:
                ((x) this.f16624b).release();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public Object d() {
        switch (this.f16623a) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f16624b).rewind();
            case 2:
                return this.f16624b;
            default:
                x xVar = (x) this.f16624b;
                xVar.reset();
                return xVar;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f16624b).rewind();
    }

    public h(InputStream inputStream, E2.f fVar) {
        this.f16623a = 3;
        x xVar = new x(inputStream, fVar);
        this.f16624b = xVar;
        xVar.mark(5242880);
    }

    public h(ParcelFileDescriptor parcelFileDescriptor) {
        this.f16623a = 1;
        this.f16624b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public h(Object obj) {
        this.f16623a = 2;
        this.f16624b = obj;
    }
}
