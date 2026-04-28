package q3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import c3.C1034b;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import p3.C4194b;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends ListAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4194b f36219i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f36222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f36223o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MainActivity context, C4194b onTransactionClick) {
        super(o3.y.f35430a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onTransactionClick, "onTransactionClick");
        this.f36219i = onTransactionClick;
        this.j = C.h.getColor(context, R.color.chucker_status_default);
        this.k = C.h.getColor(context, R.color.chucker_status_requested);
        this.f36220l = C.h.getColor(context, R.color.chucker_status_error);
        this.f36221m = C.h.getColor(context, R.color.chucker_status_500);
        this.f36222n = C.h.getColor(context, R.color.chucker_status_400);
        this.f36223o = C.h.getColor(context, R.color.chucker_status_300);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.l.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i7) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.chucker_list_item_transaction, parent, false);
        int i9 = R.id.code;
        TextView textView = (TextView) com.bumptech.glide.c.l(R.id.code, viewInflate);
        if (textView != null) {
            i9 = R.id.duration;
            TextView textView2 = (TextView) com.bumptech.glide.c.l(R.id.duration, viewInflate);
            if (textView2 != null) {
                i9 = R.id.graphqlIcon;
                ImageView imageView = (ImageView) com.bumptech.glide.c.l(R.id.graphqlIcon, viewInflate);
                if (imageView != null) {
                    i9 = R.id.graphqlPath;
                    TextView textView3 = (TextView) com.bumptech.glide.c.l(R.id.graphqlPath, viewInflate);
                    if (textView3 != null) {
                        i9 = R.id.guideline;
                        if (((Guideline) com.bumptech.glide.c.l(R.id.guideline, viewInflate)) != null) {
                            i9 = R.id.host;
                            TextView textView4 = (TextView) com.bumptech.glide.c.l(R.id.host, viewInflate);
                            if (textView4 != null) {
                                i9 = R.id.path;
                                TextView textView5 = (TextView) com.bumptech.glide.c.l(R.id.path, viewInflate);
                                if (textView5 != null) {
                                    i9 = R.id.size;
                                    TextView textView6 = (TextView) com.bumptech.glide.c.l(R.id.size, viewInflate);
                                    if (textView6 != null) {
                                        i9 = R.id.ssl;
                                        ImageView imageView2 = (ImageView) com.bumptech.glide.c.l(R.id.ssl, viewInflate);
                                        if (imageView2 != null) {
                                            i9 = R.id.timeStart;
                                            TextView textView7 = (TextView) com.bumptech.glide.c.l(R.id.timeStart, viewInflate);
                                            if (textView7 != null) {
                                                C1034b c1034b = new C1034b();
                                                c1034b.f11992a = (ConstraintLayout) viewInflate;
                                                c1034b.f11993b = textView;
                                                c1034b.f11994c = textView2;
                                                c1034b.f12000i = imageView;
                                                c1034b.f11995d = textView3;
                                                c1034b.f11996e = textView4;
                                                c1034b.f11997f = textView5;
                                                c1034b.f11998g = textView6;
                                                c1034b.j = imageView2;
                                                c1034b.f11999h = textView7;
                                                Intrinsics.checkNotNullExpressionValue(c1034b, "inflate(...)");
                                                return new k(this, c1034b);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i9)));
    }
}
