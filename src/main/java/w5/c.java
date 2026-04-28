package W5;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f8105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextPaint f8106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f8107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f8108g;

    public c(d dVar, Context context, TextPaint textPaint, u0 u0Var) {
        this.f8108g = dVar;
        this.f8105d = context;
        this.f8106e = textPaint;
        this.f8107f = u0Var;
    }

    @Override // y6.u0
    public final void A(Typeface typeface, boolean z3) {
        this.f8108g.g(this.f8105d, this.f8106e, typeface);
        this.f8107f.A(typeface, z3);
    }

    @Override // y6.u0
    public final void z(int i7) {
        this.f8107f.z(i7);
    }
}
