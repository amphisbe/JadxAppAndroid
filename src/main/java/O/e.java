package o;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f35230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f35231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f35232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f35233e;

    public e(g gVar, int i7, Uri uri, boolean z3, Bundle bundle) {
        this.f35233e = gVar;
        this.f35229a = i7;
        this.f35230b = uri;
        this.f35231c = z3;
        this.f35232d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35233e.f35242b.onRelationshipValidationResult(this.f35229a, this.f35230b, this.f35231c, this.f35232d);
    }
}
