package T3;

import android.widget.TextView;
import b4.l3;
import com.example.shortsky.model.TopTabModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Ob.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f7556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopTabModel f7558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f7562g;

    public r(l3 l3Var, int i7, TopTabModel topTabModel, int i9, int i10, int i11, int i12) {
        this.f7556a = l3Var;
        this.f7557b = i7;
        this.f7558c = topTabModel;
        this.f7559d = i9;
        this.f7560e = i10;
        this.f7561f = i11;
        this.f7562g = i12;
    }

    @Override // Ob.b
    public final void C0() {
        l3 l3Var = this.f7556a;
        float f5 = this.f7560e;
        TextView title = l3Var.f11402t;
        title.setTextSize(f5);
        title.setTypeface(null, 0);
        Intrinsics.checkNotNullExpressionValue(title, "title");
        l3Var.f11400r.setMaxWidth((this.f7559d * 2) + com.facebook.appevents.n.o(title, this.f7558c.getName()));
    }

    @Override // Ob.b
    public final void p(float f5) {
        this.f7556a.f11402t.setTextColor(com.bumptech.glide.c.j(f5, this.f7561f, this.f7562g));
    }

    @Override // Ob.b
    public final void q0() {
        l3 l3Var = this.f7556a;
        float f5 = this.f7557b;
        TextView title = l3Var.f11402t;
        title.setTextSize(f5);
        title.setTypeface(null, 1);
        Intrinsics.checkNotNullExpressionValue(title, "title");
        l3Var.f11400r.setMaxWidth((this.f7559d * 2) + com.facebook.appevents.n.o(title, this.f7558c.getName()));
    }

    @Override // Ob.b
    public final void w(float f5) {
        this.f7556a.f11402t.setTextColor(com.bumptech.glide.c.j(f5, this.f7562g, this.f7561f));
    }
}
