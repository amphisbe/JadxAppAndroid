package q3;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c3.C1035c;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Gb.k f36226i;
    public final ArrayList j;

    public n(Gb.k onCopyBodyListener) {
        Intrinsics.checkNotNullParameter(onCopyBodyListener, "onCopyBodyListener");
        this.f36226i = onCopyBodyListener;
        this.j = new ArrayList();
    }

    public static int a(SpannableStringBuilder spannableStringBuilder) {
        int i7 = 0;
        for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class)) {
            if (!(obj instanceof o3.s)) {
                spannableStringBuilder.removeSpan(obj);
                i7++;
            }
        }
        return i7;
    }

    public final void b(int i7, int i9, int i10, int i11, String search) {
        Intrinsics.checkNotNullParameter(search, "queryText");
        Object objF0 = K9.t.F0(i7, this.j);
        z zVar = objF0 instanceof z ? (z) objF0 : null;
        if (zVar != null) {
            SpannableStringBuilder spannableStringBuilder = zVar.f36266a;
            Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
            Intrinsics.checkNotNullParameter(search, "search");
            S3.b.f(i9, search.length(), i10, i11, spannableStringBuilder);
            Intrinsics.checkNotNullParameter(spannableStringBuilder, "<set-?>");
            zVar.f36266a = spannableStringBuilder;
            notifyItemChanged(i7);
        }
    }

    public final void c() {
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof z) {
                arrayList2.add(obj);
            }
        }
        Iterator it = K9.t.h1(arrayList2).iterator();
        while (true) {
            K9.B b8 = (K9.B) it;
            if (!b8.f4857b.hasNext()) {
                return;
            }
            K9.A a3 = (K9.A) b8.next();
            int i7 = a3.f4854a;
            if (a(((z) a3.f4855b).f36266a) > 0) {
                notifyItemChanged(i7 + 1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i7) {
        D d9 = (D) this.j.get(i7);
        if (d9 instanceof C4253B) {
            return 1;
        }
        if (d9 instanceof z) {
            return 2;
        }
        if (d9 instanceof C4254C) {
            return 3;
        }
        if (d9 instanceof C4252A) {
            return 4;
        }
        throw new A0.f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        G holder = (G) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.j.get(i7);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.a((D) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i7) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i7 == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.chucker_transaction_item_headers, parent, false);
            if (viewInflate == null) {
                throw new NullPointerException("rootView");
            }
            TextView textView = (TextView) viewInflate;
            C1035c c1035c = new C1035c(textView, textView);
            Intrinsics.checkNotNullExpressionValue(c1035c, "inflate(...)");
            return new E(c1035c, (byte) 0);
        }
        if (i7 == 2) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.chucker_transaction_item_body_line, parent, false);
            if (viewInflate2 == null) {
                throw new NullPointerException("rootView");
            }
            TextView textView2 = (TextView) viewInflate2;
            C1035c c1035c2 = new C1035c(textView2, textView2);
            Intrinsics.checkNotNullExpressionValue(c1035c2, "inflate(...)");
            return new E(c1035c2);
        }
        if (i7 != 4) {
            View viewInflate3 = layoutInflaterFrom.inflate(R.layout.chucker_transaction_item_image, parent, false);
            ImageView imageView = (ImageView) com.bumptech.glide.c.l(R.id.binaryData, viewInflate3);
            if (imageView == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(R.id.binaryData)));
            }
            androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(2, (FrameLayout) viewInflate3, imageView);
            Intrinsics.checkNotNullExpressionValue(bVar, "inflate(...)");
            return new E(bVar);
        }
        View viewInflate4 = layoutInflaterFrom.inflate(R.layout.chucker_transaction_item_copy, parent, false);
        ImageButton imageButton = (ImageButton) com.bumptech.glide.c.l(R.id.responseCopy, viewInflate4);
        if (imageButton == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate4.getResources().getResourceName(R.id.responseCopy)));
        }
        androidx.viewpager.widget.b bVar2 = new androidx.viewpager.widget.b(1, (LinearLayout) viewInflate4, imageButton);
        Intrinsics.checkNotNullExpressionValue(bVar2, "inflate(...)");
        return new F(bVar2, this.f36226i);
    }
}
