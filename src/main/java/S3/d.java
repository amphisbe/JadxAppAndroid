package S3;

import E4.C0405c;
import J9.n;
import W9.l;
import Za.O;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import androidx.view.Lifecycle;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import r8.C4352a;
import t8.i;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends i {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f7270x = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final n f7271t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Lifecycle f7272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f7273v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n f7274w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37493r = (FrameLayout) findViewById(R.id.centerPopupContainer);
        this.f7271t = C8.a.l(new C4.i(this, 5));
        this.f7274w = C8.a.l(new C0405c(6));
        if (context instanceof N) {
            this.f7272u = ((N) context).getLifecycle();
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
        Lifecycle lifecycle = this.f7272u;
        if (lifecycle != null) {
            o10.f8953h = lifecycle;
        }
        this.f37475a = o10;
        if (lifecycle != null) {
            HashMap map = f.f7278c;
            this.f7273v = T8.a.l(lifecycle);
        }
    }

    private final C4352a getBuilder() {
        return (C4352a) this.f7274w.getValue();
    }

    @Override // t8.f
    public final void c() {
        b bVar;
        f fVar;
        if (!l() && (fVar = this.f7273v) != null) {
            fVar.b(this);
        }
        this.j.removeCallbacks(this.f37485m);
        int i7 = this.f37479e;
        if (i7 == 4 || i7 == 3) {
            return;
        }
        this.f37479e = 4;
        clearFocus();
        O o9 = this.f37475a;
        if (o9 != null && (bVar = (b) o9.f8952g) != null) {
            bVar.g(this);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        f();
        e();
    }

    public final AbstractC3574m getBinding() {
        return (AbstractC3574m) this.f7271t.getValue();
    }

    @Override // t8.i, t8.f
    public int getImplLayoutId() {
        return getLayoutId();
    }

    public abstract int getLayoutId();

    @Override // t8.f
    public final void m() {
        t();
    }

    @Override // t8.f
    public void n() {
        f fVar = this.f7273v;
        if (fVar != null) {
            fVar.c(this);
        }
    }

    public final void r() {
        f fVar = this.f7273v;
        if (fVar != null) {
            fVar.a(this);
        }
    }

    public final void s(l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C4352a builder = getBuilder();
        block.invoke(builder);
        this.f37475a = builder.f36975a;
    }

    public abstract void t();

    public final void u(l onDismiss) {
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        A4.e onCreate = new A4.e(22);
        A4.e beforeShow = new A4.e(22);
        A4.e onShow = new A4.e(22);
        A4.e beforeDismiss = new A4.e(22);
        A4.e onBackPressed = new A4.e(23);
        Intrinsics.checkNotNullParameter(onCreate, "onCreate");
        Intrinsics.checkNotNullParameter(beforeShow, "beforeShow");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(beforeDismiss, "beforeDismiss");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        s(new a(onCreate, beforeShow, onShow, onDismiss, beforeDismiss, onBackPressed, 1));
    }

    public /* synthetic */ d() {
        this(AbstractC4667b.i());
    }
}
