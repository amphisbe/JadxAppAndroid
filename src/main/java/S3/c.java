package S3;

import C4.i;
import E4.C0405c;
import J9.n;
import W9.l;
import Za.O;
import android.content.Context;
import androidx.fragment.app.N;
import androidx.view.Lifecycle;
import com.formal.shortsky.R;
import com.lxj.xpopup.widget.SmartDragLayout;
import h0.AbstractC3574m;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import r8.C4352a;
import t8.h;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends h {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f7265x = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final n f7266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Lifecycle f7267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f7268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n f7269w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37491r = (SmartDragLayout) findViewById(R.id.bottomPopupContainer);
        this.f7266t = C8.a.l(new i(this, 4));
        this.f7269w = C8.a.l(new C0405c(5));
        if (context instanceof N) {
            this.f7267u = ((N) context).getLifecycle();
        }
        C4352a builder = getBuilder();
        Boolean bool = Boolean.FALSE;
        O o9 = builder.f36975a;
        o9.f8949d = bool;
        o9.f8950e = bool;
        o9.f8947b = false;
        int iC = w8.a.c(getContext());
        O o10 = builder.f36975a;
        o10.f8946a = iC;
        Lifecycle lifecycle = this.f7267u;
        o10.f8953h = lifecycle;
        this.f37475a = o10;
        if (lifecycle != null) {
            HashMap map = f.f7278c;
            this.f7268v = T8.a.l(lifecycle);
        }
    }

    private final C4352a getBuilder() {
        return (C4352a) this.f7269w.getValue();
    }

    public static void t(c cVar, l lVar, l onDismiss, int i7) {
        A4.e onCreate = new A4.e(20);
        if ((i7 & 2) != 0) {
            lVar = new A4.e(20);
        }
        l beforeShow = lVar;
        A4.e onShow = new A4.e(20);
        A4.e beforeDismiss = new A4.e(20);
        A4.e onBackPressed = new A4.e(21);
        Intrinsics.checkNotNullParameter(onCreate, "onCreate");
        Intrinsics.checkNotNullParameter(beforeShow, "beforeShow");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(beforeDismiss, "beforeDismiss");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        cVar.r(new a(onCreate, beforeShow, onShow, onDismiss, beforeDismiss, onBackPressed, 0));
    }

    @Override // t8.f
    public final void c() {
        f fVar;
        if (!l() && (fVar = this.f7268v) != null) {
            fVar.b(this);
        }
        if (this.f37475a == null || this.f37479e == 4) {
            return;
        }
        this.f37479e = 4;
        clearFocus();
        this.f37491r.close();
    }

    public final AbstractC3574m getBinding() {
        return (AbstractC3574m) this.f7266t.getValue();
    }

    @Override // t8.h, t8.f
    public int getImplLayoutId() {
        return getLayoutId();
    }

    public abstract int getLayoutId();

    @Override // t8.f
    public final void m() {
        s();
    }

    @Override // t8.f
    public void n() {
        f fVar = this.f7268v;
        if (fVar != null) {
            fVar.c(this);
        }
    }

    public final void r(l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C4352a builder = getBuilder();
        block.invoke(builder);
        this.f37475a = builder.f36975a;
    }

    public abstract void s();

    public /* synthetic */ c() {
        this(AbstractC4667b.i());
    }
}
