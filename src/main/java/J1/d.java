package j1;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import z0.C4737b;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B6.a f33326c = new B6.a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4737b f33327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33328b;

    public d(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f5, int i7, float f10, int i9, boolean z3, int i10, int i11) {
        boolean z7;
        int i12;
        if (z3) {
            i12 = i10;
            z7 = true;
        } else {
            z7 = false;
            i12 = -16777216;
        }
        this.f33327a = new C4737b(spannableStringBuilder, alignment, null, null, f5, 0, i7, f10, i9, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z7, i12, Integer.MIN_VALUE, 0.0f);
        this.f33328b = i11;
    }
}
