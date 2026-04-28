package T3;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends Ob.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, int i7, int i9) {
        super(context, null);
        this.f7548c = i7;
        this.f7549d = i9;
        setGravity(17);
        int iT = com.bumptech.glide.d.t(context, 10.0d);
        setPadding(iT, 0, iT, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // Mb.b
    public final void a(int i7, int i9) {
        setTextSize(this.f7549d);
        setTypeface(null, 1);
    }

    @Override // Mb.b
    public final void b(boolean z3, int i7, float f5, int i9) {
        setTextColor(com.bumptech.glide.c.j(f5, this.f6175a, this.f6176b));
    }

    @Override // Mb.b
    public final void c(boolean z3, int i7, float f5, int i9) {
        setTextColor(com.bumptech.glide.c.j(f5, this.f6176b, this.f6175a));
    }

    @Override // Mb.b
    public final void d(int i7, int i9) {
        setTextSize(this.f7548c);
        setTypeface(null, 1);
    }
}
