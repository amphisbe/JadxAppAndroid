package androidx.viewpager.widget;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        e eVar = (e) ((View) obj).getLayoutParams();
        e eVar2 = (e) ((View) obj2).getLayoutParams();
        boolean z3 = eVar.f10333a;
        return z3 != eVar2.f10333a ? z3 ? 1 : -1 : eVar.f10337e - eVar2.f10337e;
    }
}
