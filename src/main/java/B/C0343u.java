package B;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: B.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0[] f419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f425i;
    public final PendingIntent j;
    public final boolean k;

    public C0343u(int i7, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, e0[] e0VarArr, e0[] e0VarArr2, boolean z3, int i9, boolean z7, boolean z10, boolean z11) {
        this(i7 == 0 ? null : IconCompat.a(i7, ""), charSequence, pendingIntent, bundle, e0VarArr, e0VarArr2, z3, i9, z7, z10, z11);
    }

    public C0343u(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, e0[] e0VarArr, e0[] e0VarArr2, boolean z3, int i7, boolean z7, boolean z10, boolean z11) {
        this.f421e = true;
        this.f418b = iconCompat;
        if (iconCompat != null) {
            int i9 = iconCompat.f9683a;
            if ((i9 == -1 ? F.c.d(iconCompat.f9684b) : i9) == 2) {
                this.f424h = iconCompat.b();
            }
        }
        this.f425i = K.b(charSequence);
        this.j = pendingIntent;
        this.f417a = bundle == null ? new Bundle() : bundle;
        this.f419c = e0VarArr;
        this.f420d = z3;
        this.f422f = i7;
        this.f421e = z7;
        this.f423g = z10;
        this.k = z11;
    }
}
