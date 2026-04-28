package B;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f387g;

    public e0(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z3, int i7, Bundle bundle, HashSet hashSet) {
        this.f381a = str;
        this.f382b = charSequence;
        this.f383c = charSequenceArr;
        this.f384d = z3;
        this.f385e = i7;
        this.f386f = bundle;
        this.f387g = hashSet;
        if (i7 == 2 && !z3) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(e0 e0Var) {
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(e0Var.f381a).setLabel(e0Var.f382b).setChoices(e0Var.f383c).setAllowFreeFormInput(e0Var.f384d).addExtras(e0Var.f386f);
        HashSet hashSet = e0Var.f387g;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                c0.d(builderAddExtras, (String) it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            d0.b(builderAddExtras, e0Var.f385e);
        }
        return builderAddExtras.build();
    }
}
