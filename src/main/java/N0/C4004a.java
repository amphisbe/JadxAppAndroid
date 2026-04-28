package n0;

import W9.l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4004a extends Lambda implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4004a f34856e = new C4004a(1);

    @Override // W9.l
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        return "  " + ((C4008e) entry.getKey()).f34863a + " = " + entry.getValue();
    }
}
