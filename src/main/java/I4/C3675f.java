package i4;

import E4.b0;
import E4.l0;
import K9.C;
import K9.q;
import K9.t;
import T3.z;
import W9.l;
import aa.C0709e;
import aa.C0710f;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0909k;
import com.example.shortsky.model.SectionIndexModel;
import com.example.shortsky.model.SectionModel;
import com.example.shortsky.model.SectionPageModel;
import com.example.shortsky.model.VideoModel;
import com.formal.shortsky.R;
import f4.C3451b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: i4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3675f extends S3.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C3451b f33217A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f33218B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final LinkedHashMap f33219C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final VideoModel f33220y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f33221z;

    public C3675f(VideoModel videoModel, int i7, C3451b onChooseShortPlayIndex) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        Intrinsics.checkNotNullParameter(onChooseShortPlayIndex, "onChooseShortPlayIndex");
        this.f33220y = videoModel;
        this.f33221z = i7;
        this.f33217A = onChooseShortPlayIndex;
        r(new W3.a(29));
        this.f33218B = 30;
        this.f33219C = new LinkedHashMap();
    }

    public final int getCurrentIndex() {
        return this.f33221z;
    }

    public final Map<String, SectionPageModel> getIndexMap() {
        return this.f33219C;
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.anthology_dialog;
    }

    public final l getOnChooseShortPlayIndex() {
        return this.f33217A;
    }

    public final int getSectionCount() {
        return this.f33218B;
    }

    public final VideoModel getVideoModel() {
        return this.f33220y;
    }

    @Override // S3.c
    public final void s() {
        LinkedHashMap linkedHashMap;
        int i7;
        int i9 = 1;
        b0.f2235d.observe(this, new A4.d(new C3673d(this, 0)));
        ((AbstractC0909k) getBinding()).getClass();
        ImageView close = ((AbstractC0909k) getBinding()).f11371r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new C3673d(this, 1));
        LinearLayout vip = ((AbstractC0909k) getBinding()).f11375v;
        Intrinsics.checkNotNullExpressionValue(vip, "vip");
        fc.a.A(vip, new C3673d(this, 2));
        ArrayList arrayList = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        l0 l0Var = l0.f2293a;
        VideoModel videoModel = this.f33220y;
        Set<Integer> indexList = l0.d(videoModel.getId()).getIndexList();
        int total = videoModel.getTotal();
        int i10 = 0;
        while (true) {
            linkedHashMap = this.f33219C;
            if (i10 >= total) {
                break;
            }
            int i11 = this.f33218B;
            int i12 = (i10 * i11) + i9;
            int i13 = i10 + 1;
            int iMin = Math.min(i11 * i13, videoModel.getTotal());
            String str = i12 + "-" + iMin;
            C0710f c0710f = new C0710f(i12, iMin, i9);
            ArrayList arrayList2 = new ArrayList(q.k0(c0710f, 10));
            Iterator it = c0710f.iterator();
            while (true) {
                boolean z3 = ((C0709e) it).f9131c;
                i7 = this.f33221z;
                if (!z3) {
                    break;
                }
                int iNextInt = ((C) it).nextInt();
                Iterator it2 = it;
                int i14 = total;
                SectionIndexModel sectionIndexModel = new SectionIndexModel(iNextInt, indexList.contains(Integer.valueOf(iNextInt)));
                sectionIndexModel.setChecked(iNextInt == i7);
                arrayList2.add(sectionIndexModel);
                it = it2;
                total = i14;
            }
            int i15 = total;
            linkedHashMap.put(str, new SectionPageModel(arrayList2));
            if (i12 <= i7 && i7 <= iMin) {
                intRef.element = i10;
            }
            arrayList.add(new SectionModel(str));
            if (iMin == videoModel.getTotal()) {
                break;
            }
            i10 = i13;
            total = i15;
            i9 = 1;
        }
        ((AbstractC0909k) getBinding()).f11374u.setText(videoModel.getTitle());
        RecyclerView sectionRv = ((AbstractC0909k) getBinding()).f11373t;
        Intrinsics.checkNotNullExpressionValue(sectionRv, "sectionRv");
        fc.a.m(sectionRv, new C3670a(2));
        fc.a.v(sectionRv, 14);
        fc.a.C(sectionRv, new C3672c(this, 1)).q(arrayList);
        RecyclerView rv = ((AbstractC0909k) getBinding()).f11372s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.C(rv, new C3672c(this, 2)).q(t.c1(linkedHashMap.values()));
        RecyclerView rv2 = ((AbstractC0909k) getBinding()).f11372s;
        Intrinsics.checkNotNullExpressionValue(rv2, "rv");
        C3673d onPageChanged = new C3673d(this, 3);
        Intrinsics.checkNotNullParameter(rv2, "<this>");
        Intrinsics.checkNotNullParameter(onPageChanged, "onPageChanged");
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        pagerSnapHelper.attachToRecyclerView(rv2);
        rv2.addOnScrollListener(new z(pagerSnapHelper, onPageChanged));
        ((AbstractC0909k) getBinding()).f11372s.post(new com.vungle.ads.internal.b(9, this, intRef));
    }

    public final void setSectionCount(int i7) {
        this.f33218B = i7;
    }
}
