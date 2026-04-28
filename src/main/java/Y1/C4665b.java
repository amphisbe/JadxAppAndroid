package y1;

import A1.d;
import A1.e;
import A1.g;
import android.content.Context;
import android.os.Build;
import j6.c;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.M;
import tb.r;
import v1.C4512a;
import vb.C4545e;

/* JADX INFO: renamed from: y1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4665b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f39230a;

    public C4665b(g mTopicsManager) {
        Intrinsics.checkNotNullParameter(mTopicsManager, "mTopicsManager");
        this.f39230a = mTopicsManager;
    }

    public static final C4665b a(Context context) {
        e eVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i7 = Build.VERSION.SDK_INT;
        C4512a c4512a = C4512a.f38069a;
        if ((i7 >= 30 ? c4512a.a() : 0) >= 5) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService((Class<Object>) d.s());
            Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…opicsManager::class.java)");
            eVar = new e(d.i(systemService), 1);
        } else {
            if ((i7 >= 30 ? c4512a.a() : 0) == 4) {
                Intrinsics.checkNotNullParameter(context, "context");
                Object systemService2 = context.getSystemService((Class<Object>) d.s());
                Intrinsics.checkNotNullExpressionValue(systemService2, "context.getSystemService…opicsManager::class.java)");
                eVar = new e(d.i(systemService2), 0);
            } else {
                eVar = null;
            }
        }
        if (eVar != null) {
            return new C4665b(eVar);
        }
        return null;
    }

    public c b(A1.a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C4545e c4545e = M.f35587a;
        return com.bumptech.glide.d.i(AbstractC4133C.g(AbstractC4133C.b(r.f37683a), new C4664a(this, request, null)));
    }
}
