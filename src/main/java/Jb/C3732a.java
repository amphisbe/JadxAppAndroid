package jb;

/* JADX INFO: renamed from: jb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3732a extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.l f33511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean[] f33512c;

    public C3732a(W9.l lVar, boolean[] zArr) {
        this.f33511b = lVar;
        this.f33512c = zArr;
    }

    @Override // jb.m
    public final boolean d(Object obj) {
        boolean zBooleanValue = ((Boolean) this.f33511b.invoke(obj)).booleanValue();
        boolean[] zArr = this.f33512c;
        if (zBooleanValue) {
            zArr[0] = true;
        }
        return !zArr[0];
    }

    @Override // jb.m
    public final Object k() {
        return Boolean.valueOf(this.f33512c[0]);
    }
}
