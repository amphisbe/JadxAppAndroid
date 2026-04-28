package f2;

import android.graphics.Bitmap;
import p2.n;

/* JADX INFO: loaded from: classes.dex */
public final class h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f31751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f31752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p2.h f31753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3429c f31754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f31755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f31756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f31757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31758h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, P9.c cVar) {
        super(cVar);
        this.f31757g = kVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f31756f = obj;
        this.f31758h |= Integer.MIN_VALUE;
        return k.a(this.f31757g, null, this);
    }
}
