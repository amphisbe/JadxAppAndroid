package o;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f35239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f35240g;

    public f(g gVar, int i7, int i9, int i10, int i11, int i12, Bundle bundle) {
        this.f35240g = gVar;
        this.f35234a = i7;
        this.f35235b = i9;
        this.f35236c = i10;
        this.f35237d = i11;
        this.f35238e = i12;
        this.f35239f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35240g.f35242b.onActivityLayout(this.f35234a, this.f35235b, this.f35236c, this.f35237d, this.f35238e, this.f35239f);
    }
}
