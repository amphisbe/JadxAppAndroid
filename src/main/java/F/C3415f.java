package f;

import androidx.view.Lifecycle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3415f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f31684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31685b;

    public C3415f(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f31684a = lifecycle;
        this.f31685b = new ArrayList();
    }
}
