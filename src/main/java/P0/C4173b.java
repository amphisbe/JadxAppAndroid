package p0;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import n7.C4041c;

/* JADX INFO: renamed from: p0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4173b extends C4041c {
    @Override // n7.C4041c
    public final Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
