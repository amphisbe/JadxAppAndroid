package X6;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import k0.InterfaceC3743i;
import kotlin.jvm.internal.Intrinsics;
import m0.C3903b;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes3.dex */
public final class E implements InterfaceC0657u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0661y f8331e = new C0661y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3903b f8332f = com.facebook.appevents.g.B(AbstractC0656t.f8469a, new Z6.a(C0660x.f8475e));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N9.i f8334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f8335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qc.c f8336d;

    public E(Context context, N9.i backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f8333a = context;
        this.f8334b = backgroundDispatcher;
        this.f8335c = new AtomicReference();
        f8331e.getClass();
        this.f8336d = new qc.c(25, new androidx.viewpager.widget.b(((InterfaceC3743i) f8332f.a(context, C0661y.f8476a[0])).getData(), new C4.e(3, null)), this);
        AbstractC4133C.w(AbstractC4133C.b(backgroundDispatcher), null, null, new C0659w(this, null), 3);
    }
}
