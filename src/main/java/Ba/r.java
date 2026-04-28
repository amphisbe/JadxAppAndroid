package Ba;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f626a = new r();

    @Override // W9.l
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 1 ? com.mbridge.msdk.video.bt.component.e.f(';', "L", it) : it;
    }
}
