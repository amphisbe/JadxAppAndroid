package n;

import android.content.Context;
import android.view.View;
import com.formal.shortsky.R;
import m.AbstractC3896u;
import m.C3899x;
import m.MenuC3888m;
import m.SubMenuC3875F;

/* JADX INFO: renamed from: n.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3960e extends C3899x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f34711l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C3968i f34712m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3960e(C3968i c3968i, Context context, MenuC3888m menuC3888m, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC3888m, true);
        this.f34712m = c3968i;
        this.f34437f = 8388613;
        Z6.a aVar = c3968i.f34740w;
        this.f34439h = aVar;
        AbstractC3896u abstractC3896u = this.f34440i;
        if (abstractC3896u != null) {
            abstractC3896u.d(aVar);
        }
    }

    @Override // m.C3899x
    public final void c() {
        switch (this.f34711l) {
            case 0:
                C3968i c3968i = this.f34712m;
                c3968i.f34737t = null;
                c3968i.getClass();
                super.c();
                break;
            default:
                C3968i c3968i2 = this.f34712m;
                MenuC3888m menuC3888m = c3968i2.f34722c;
                if (menuC3888m != null) {
                    menuC3888m.c(true);
                }
                c3968i2.f34736s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3960e(C3968i c3968i, Context context, SubMenuC3875F subMenuC3875F, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC3875F, false);
        this.f34712m = c3968i;
        if (!subMenuC3875F.f34308A.f()) {
            View view2 = c3968i.f34728i;
            this.f34436e = view2 == null ? (View) c3968i.f34727h : view2;
        }
        Z6.a aVar = c3968i.f34740w;
        this.f34439h = aVar;
        AbstractC3896u abstractC3896u = this.f34440i;
        if (abstractC3896u != null) {
            abstractC3896u.d(aVar);
        }
    }
}
