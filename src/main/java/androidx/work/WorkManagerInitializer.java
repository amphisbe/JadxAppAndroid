package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements J1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10345a = r.e("WrkMgrInitializer");

    @Override // J1.b
    public final Object create(Context context) {
        r.c().a(f10345a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        S1.l.c(context, new b(new B8.c(17)));
        return S1.l.b(context);
    }

    @Override // J1.b
    public final List dependencies() {
        return Collections.emptyList();
    }
}
