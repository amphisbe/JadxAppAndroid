package q3;

import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.s0;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends s0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[] f36231h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(TransactionActivity context, AbstractC0766i0 fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.f36231h = new String[]{context.getString(R.string.chucker_overview), context.getString(R.string.chucker_request), context.getString(R.string.chucker_response)};
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f36231h.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i7) {
        String str = this.f36231h[i7];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }
}
