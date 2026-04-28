package com.google.android.material.datepicker;

import M.AbstractC0561e0;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes3.dex */
public final class l<S> extends t {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f20221F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public b f20222G;
    public o H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f20223I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public c f20224J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public RecyclerView f20225K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public RecyclerView f20226L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public View f20227M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public View f20228N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public View f20229O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public View f20230P;

    public final void d(o oVar) {
        s sVar = (s) this.f20226L.getAdapter();
        int iD = sVar.f20272i.f20197a.d(oVar);
        int iD2 = iD - sVar.f20272i.f20197a.d(this.H);
        boolean z3 = Math.abs(iD2) > 3;
        boolean z7 = iD2 > 0;
        this.H = oVar;
        if (z3 && z7) {
            this.f20226L.scrollToPosition(iD - 3);
            this.f20226L.post(new J.a(iD, 3, this));
        } else if (!z3) {
            this.f20226L.post(new J.a(iD, 3, this));
        } else {
            this.f20226L.scrollToPosition(iD + 3);
            this.f20226L.post(new J.a(iD, 3, this));
        }
    }

    public final void e(int i7) {
        this.f20223I = i7;
        if (i7 == 2) {
            this.f20225K.getLayoutManager().scrollToPosition(this.H.f20258c - ((z) this.f20225K.getAdapter()).f20276i.f20222G.f20197a.f20258c);
            this.f20229O.setVisibility(0);
            this.f20230P.setVisibility(8);
            this.f20227M.setVisibility(8);
            this.f20228N.setVisibility(8);
            return;
        }
        if (i7 == 1) {
            this.f20229O.setVisibility(8);
            this.f20230P.setVisibility(0);
            this.f20227M.setVisibility(0);
            this.f20228N.setVisibility(0);
            d(this.H);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f20221F = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f20222G = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.H = (o) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i7;
        int i9;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f20221F);
        this.f20224J = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        o oVar = this.f20222G.f20197a;
        if (m.n(contextThemeWrapper, R.attr.windowFullscreen)) {
            i7 = com.formal.shortsky.R.layout.mtrl_calendar_vertical;
            i9 = 1;
        } else {
            i7 = com.formal.shortsky.R.layout.mtrl_calendar_horizontal;
            i9 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i7, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.formal.shortsky.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.formal.shortsky.R.dimen.mtrl_calendar_days_of_week_height);
        int i10 = p.f20263d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_calendar_month_vertical_padding) * (i10 - 1)) + (resources.getDimensionPixelSize(com.formal.shortsky.R.dimen.mtrl_calendar_day_height) * i10) + resources.getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.formal.shortsky.R.id.mtrl_calendar_days_of_week);
        AbstractC0561e0.p(gridView, new S.h(1));
        int i11 = this.f20222G.f20201e;
        gridView.setAdapter((ListAdapter) (i11 > 0 ? new e(i11) : new e()));
        gridView.setNumColumns(oVar.f20259d);
        gridView.setEnabled(false);
        this.f20226L = (RecyclerView) viewInflate.findViewById(com.formal.shortsky.R.id.mtrl_calendar_months);
        this.f20226L.setLayoutManager(new g(this, getContext(), i9, i9));
        this.f20226L.setTag("MONTHS_VIEW_GROUP_TAG");
        s sVar = new s(contextThemeWrapper, this.f20222G, new h(this));
        this.f20226L.setAdapter(sVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.formal.shortsky.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.formal.shortsky.R.id.mtrl_calendar_year_selector_frame);
        this.f20225K = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f20225K.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f20225K.setAdapter(new z(this));
            this.f20225K.addItemDecoration(new i(this));
        }
        if (viewInflate.findViewById(com.formal.shortsky.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.formal.shortsky.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC0561e0.p(materialButton, new I5.i(this, 5));
            View viewFindViewById = viewInflate.findViewById(com.formal.shortsky.R.id.month_navigation_previous);
            this.f20227M = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.formal.shortsky.R.id.month_navigation_next);
            this.f20228N = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f20229O = viewInflate.findViewById(com.formal.shortsky.R.id.mtrl_calendar_year_selector_frame);
            this.f20230P = viewInflate.findViewById(com.formal.shortsky.R.id.mtrl_calendar_day_selector_frame);
            e(1);
            materialButton.setText(this.H.c());
            this.f20226L.addOnScrollListener(new j(this, sVar, materialButton));
            materialButton.setOnClickListener(new I5.h(this, 1));
            this.f20228N.setOnClickListener(new k(this, sVar));
            this.f20227M.setOnClickListener(new f(this, sVar));
        }
        if (!m.n(contextThemeWrapper, R.attr.windowFullscreen)) {
            new PagerSnapHelper().attachToRecyclerView(this.f20226L);
        }
        this.f20226L.scrollToPosition(sVar.f20272i.f20197a.d(this.H));
        AbstractC0561e0.p(this.f20226L, new S.h(2));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f20221F);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f20222G);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.H);
    }
}
