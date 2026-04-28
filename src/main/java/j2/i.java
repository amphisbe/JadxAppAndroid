package j2;

import J9.n;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f33384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f33385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33386c;

    public i(n nVar, n nVar2, boolean z3) {
        this.f33384a = nVar;
        this.f33385b = nVar2;
        this.f33386c = z3;
    }

    @Override // j2.f
    public final g a(Object obj, p2.l lVar) {
        Uri uri = (Uri) obj;
        if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
            return new l(uri.toString(), lVar, this.f33384a, this.f33385b, this.f33386c);
        }
        return null;
    }
}
