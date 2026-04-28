package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: androidx.fragment.app.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0778p extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0779q f10111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f10114h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0778p(C0779q c0779q, ViewGroup viewGroup, Object obj, Ref.ObjectRef objectRef) {
        super(0);
        this.f10111e = c0779q;
        this.f10112f = viewGroup;
        this.f10113g = obj;
        this.f10114h = objectRef;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, androidx.fragment.app.o] */
    @Override // W9.a
    public final Object invoke() {
        C0779q c0779q = this.f10111e;
        D0 d02 = c0779q.f10119f;
        ViewGroup viewGroup = this.f10112f;
        Object obj = this.f10113g;
        Object objI = d02.i(viewGroup, obj);
        c0779q.f10128q = objI;
        if (objI == null) {
            throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
        }
        this.f10114h.element = new C0777o(c0779q, obj, viewGroup);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Started executing operations from " + c0779q.f10117d + " to " + c0779q.f10118e);
        }
        return J9.A.f4453a;
    }
}
