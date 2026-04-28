package com.example.shortsky.modules.search;

import J9.A;
import M.AbstractC0561e0;
import M.P0;
import P3.c;
import W9.l;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.F2;
import c4.C1067o;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.search.SearchActivity;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import d6.w;
import fc.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.u;
import v4.C4524d;
import z4.C4741a;
import z4.b;
import z4.g;
import z4.h;
import z4.k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/search/SearchActivity;", "LP3/c;", "Lb4/F2;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchActivity.kt\ncom/example/shortsky/modules/search/SearchActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 6 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,208:1\n75#2,13:209\n65#3,16:222\n93#3,3:238\n256#4,2:241\n256#4,2:243\n256#4,2:245\n256#4,2:247\n256#4,2:249\n256#4,2:251\n256#4,2:253\n256#4,2:255\n256#4,2:257\n256#4,2:259\n256#4,2:261\n256#4,2:263\n256#4,2:265\n256#4,2:267\n243#5,6:269\n243#5,6:281\n243#5,6:287\n13#6,6:275\n*S KotlinDebug\n*F\n+ 1 SearchActivity.kt\ncom/example/shortsky/modules/search/SearchActivity\n*L\n31#1:209,13\n69#1:222,16\n69#1:238,3\n182#1:241,2\n183#1:243,2\n185#1:245,2\n188#1:247,2\n189#1:249,2\n191#1:251,2\n192#1:253,2\n199#1:255,2\n200#1:257,2\n201#1:259,2\n202#1:261,2\n203#1:263,2\n204#1:265,2\n205#1:267,2\n93#1:269,6\n107#1:281,6\n121#1:287,6\n103#1:275,6\n*E\n"})
public final class SearchActivity extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19370e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19371d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(k.class), new h(this, 0), new g(this), new h(this, 1));

    @Override // P3.c
    public final void i() {
        final F2 f22 = (F2) j();
        c.q(this, f22.f10702G, 1);
        ImageView back = f22.f10703r;
        Intrinsics.checkNotNullExpressionValue(back, "back");
        final int i7 = 0;
        a.A(back, new l() { // from class: z4.c
            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                SearchActivity this$0 = this;
                F2 this_run = f22;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        int i9 = SearchActivity.f19370e;
                        Intrinsics.checkNotNullParameter(this_run, "$this_run");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        ShapeEditText shapeEditText = this_run.f10706u;
                        if (String.valueOf(shapeEditText.getText()).length() != 0) {
                            shapeEditText.setText("");
                            this$0.u(false);
                        } else {
                            this$0.finish();
                        }
                        break;
                    default:
                        int i10 = SearchActivity.f19370e;
                        Intrinsics.checkNotNullParameter(this_run, "$this_run");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this_run.f10706u.setText("");
                        this$0.u(false);
                        break;
                }
                return a3;
            }
        });
        ShapeTextView emptyBtn = ((F2) j()).f10707v;
        Intrinsics.checkNotNullExpressionValue(emptyBtn, "emptyBtn");
        a.A(emptyBtn, new b(this, 1));
        TextView search = f22.f10700E;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        a.A(search, new b(this, 2));
        ImageView clear = f22.f10704s;
        Intrinsics.checkNotNullExpressionValue(clear, "clear");
        final int i9 = 1;
        a.A(clear, new l() { // from class: z4.c
            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                SearchActivity this$0 = this;
                F2 this_run = f22;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        int i92 = SearchActivity.f19370e;
                        Intrinsics.checkNotNullParameter(this_run, "$this_run");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        ShapeEditText shapeEditText = this_run.f10706u;
                        if (String.valueOf(shapeEditText.getText()).length() != 0) {
                            shapeEditText.setText("");
                            this$0.u(false);
                        } else {
                            this$0.finish();
                        }
                        break;
                    default:
                        int i10 = SearchActivity.f19370e;
                        Intrinsics.checkNotNullParameter(this_run, "$this_run");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this_run.f10706u.setText("");
                        this$0.u(false);
                        break;
                }
                return a3;
            }
        });
        ImageView clearHistory = f22.f10705t;
        Intrinsics.checkNotNullExpressionValue(clearHistory, "clearHistory");
        a.A(clearHistory, new b(this, 3));
        ShapeEditText edit = f22.f10706u;
        Intrinsics.checkNotNullExpressionValue(edit, "edit");
        edit.addTextChangedListener(new C1067o(this, 4));
        edit.setOnKeyListener(new View.OnKeyListener() { // from class: z4.d
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                int i11 = SearchActivity.f19370e;
                SearchActivity this$0 = this.f39912a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i10 != 66 || keyEvent.getAction() != 1) {
                    return false;
                }
                this$0.t();
                return true;
            }
        });
        SearchActivity$createView$1$8 searchActivity$createView$1$8 = new SearchActivity$createView$1$8(this);
        RecyclerView historyRv = f22.f10709x;
        historyRv.setLayoutManager(searchActivity$createView$1$8);
        Intrinsics.checkNotNullExpressionValue(historyRv, "historyRv");
        a.C(historyRv, new C4741a(this, 7));
        RecyclerView recommendedRv = f22.f10696A;
        Intrinsics.checkNotNullExpressionValue(recommendedRv, "recommendedRv");
        a.s(recommendedRv, 3, 6);
        a.m(recommendedRv, new C4524d(17));
        a.C(recommendedRv, new C4741a(this, 1));
        RecyclerView resultRv = f22.f10699D;
        Intrinsics.checkNotNullExpressionValue(resultRv, "resultRv");
        a.v(resultRv, 15);
        a.C(resultRv, new C4741a(this, 2));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((F2) j()).f10701F;
        C4741a block = new C4741a(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
        PageRefreshLayout pageRefreshLayout = ((F2) j()).f10711z;
        b block2 = new b(this, 0);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block2, "block");
        pageRefreshLayout.f19157Z0 = block2;
        pageRefreshLayout.D(new C4741a(this, 6));
    }

    @Override // P3.c
    public final int m() {
        return R.layout.search_activity;
    }

    @Override // P3.c, androidx.fragment.app.N, android.app.Activity
    public final void onResume() {
        super.onResume();
        ShapeEditText edit = ((F2) j()).f10706u;
        Intrinsics.checkNotNullExpressionValue(edit, "edit");
        Intrinsics.checkNotNullParameter(edit, "<this>");
        edit.setFocusable(true);
        edit.setFocusableInTouchMode(true);
        edit.requestFocus();
        Intrinsics.checkNotNullParameter(edit, "<this>");
        P0 p0H = AbstractC0561e0.h(edit);
        if (p0H == null || p0H.f5497a.t() == 0) {
            edit.postDelayed(new w(edit, 11), 300L);
            return;
        }
        P0 p0H2 = AbstractC0561e0.h(edit);
        if (p0H2 != null) {
            p0H2.f5497a.K();
        }
    }

    @Override // P3.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final k l() {
        return (k) this.f19371d.getValue();
    }

    public final void t() {
        String strValueOf = String.valueOf(((F2) j()).f10706u.getText());
        Intrinsics.checkNotNullParameter(this, "<this>");
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            Object systemService = getSystemService("input_method");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        } else {
            P0 p0H = AbstractC0561e0.h(getWindow().getDecorView());
            if (p0H != null) {
                p0H.f5497a.w(8);
            }
        }
        if (u.R(strValueOf)) {
            return;
        }
        F2 f22 = (F2) j();
        LinearLayout historyTitle = f22.f10710y;
        Intrinsics.checkNotNullExpressionValue(historyTitle, "historyTitle");
        historyTitle.setVisibility(8);
        RecyclerView historyRv = f22.f10709x;
        Intrinsics.checkNotNullExpressionValue(historyRv, "historyRv");
        historyRv.setVisibility(8);
        LinearLayout emptyLayout = f22.f10708w;
        Intrinsics.checkNotNullExpressionValue(emptyLayout, "emptyLayout");
        emptyLayout.setVisibility(8);
        LinearLayout recommendedTitle = f22.f10697B;
        Intrinsics.checkNotNullExpressionValue(recommendedTitle, "recommendedTitle");
        recommendedTitle.setVisibility(8);
        RecyclerView recommendedRv = f22.f10696A;
        Intrinsics.checkNotNullExpressionValue(recommendedRv, "recommendedRv");
        recommendedRv.setVisibility(8);
        TextView resultNum = f22.f10698C;
        Intrinsics.checkNotNullExpressionValue(resultNum, "resultNum");
        resultNum.setVisibility(0);
        PageRefreshLayout page = f22.f10711z;
        Intrinsics.checkNotNullExpressionValue(page, "page");
        page.setVisibility(0);
        PageRefreshLayout.L(((F2) j()).f10711z, null, 3);
    }

    public final void u(boolean z3) {
        F2 f22 = (F2) j();
        List list = (List) l().f39934e.getValue();
        boolean z7 = (list == null || !(list.isEmpty() ^ true) || z3) ? false : true;
        LinearLayout historyTitle = f22.f10710y;
        Intrinsics.checkNotNullExpressionValue(historyTitle, "historyTitle");
        historyTitle.setVisibility(z7 ? 0 : 8);
        RecyclerView historyRv = f22.f10709x;
        Intrinsics.checkNotNullExpressionValue(historyRv, "historyRv");
        historyRv.setVisibility(z7 ? 0 : 8);
        LinearLayout emptyLayout = f22.f10708w;
        Intrinsics.checkNotNullExpressionValue(emptyLayout, "emptyLayout");
        emptyLayout.setVisibility(z3 ? 0 : 8);
        List list2 = (List) l().f39935f.getValue();
        boolean z10 = list2 != null && (list2.isEmpty() ^ true);
        LinearLayout recommendedTitle = f22.f10697B;
        Intrinsics.checkNotNullExpressionValue(recommendedTitle, "recommendedTitle");
        recommendedTitle.setVisibility(z10 ? 0 : 8);
        RecyclerView recommendedRv = f22.f10696A;
        Intrinsics.checkNotNullExpressionValue(recommendedRv, "recommendedRv");
        recommendedRv.setVisibility(z10 ? 0 : 8);
        TextView resultNum = f22.f10698C;
        Intrinsics.checkNotNullExpressionValue(resultNum, "resultNum");
        resultNum.setVisibility(8);
        PageRefreshLayout page = f22.f10711z;
        Intrinsics.checkNotNullExpressionValue(page, "page");
        page.setVisibility(8);
    }
}
