package com.drake.brv;

import D3.f;
import F0.C0455b;
import K8.h;
import M8.b;
import M8.c;
import Pb.A;
import W9.l;
import W9.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.texturerender.TextureRenderKeys;
import fc.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import r3.d;
import r3.i;
import r3.j;
import r3.k;
import w3.InterfaceC4552b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR*\u00101\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010=\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u000b\u001a\u0004\b;\u0010\r\"\u0004\b<\u0010\u000fR\"\u0010A\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010,\u001a\u0004\b?\u0010.\"\u0004\b@\u00100R*\u0010E\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.\"\u0004\bD\u00100R*\u0010I\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u000b\u001a\u0004\bG\u0010\r\"\u0004\bH\u0010\u000fR*\u0010M\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u000b\u001a\u0004\bK\u0010\r\"\u0004\bL\u0010\u000fR*\u0010Q\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\u000b\u001a\u0004\bO\u0010\r\"\u0004\bP\u0010\u000fR\"\u0010U\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010,\u001a\u0004\bS\u0010.\"\u0004\bT\u00100R\"\u0010Y\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010,\u001a\u0004\bW\u0010.\"\u0004\bX\u00100R$\u0010_\u001a\u00020Z2\u0006\u0010*\u001a\u00020Z8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lcom/drake/brv/PageRefreshLayout;", "LK8/h;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "O0", "I", "getIndex", "()I", "setIndex", "(I)V", TextureRenderKeys.KEY_IS_INDEX, "Lcom/drake/statelayout/StateLayout;", "P0", "Lcom/drake/statelayout/StateLayout;", "getStateLayout", "()Lcom/drake/statelayout/StateLayout;", "setStateLayout", "(Lcom/drake/statelayout/StateLayout;)V", "stateLayout", "Q0", "getStateLayoutId", "setStateLayoutId", "stateLayoutId", "Landroidx/recyclerview/widget/RecyclerView;", "R0", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rv", "S0", "getRecyclerViewId", "setRecyclerViewId", "recyclerViewId", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "T0", "Z", "getUpFetchEnabled", "()Z", "setUpFetchEnabled", "(Z)V", "upFetchEnabled", "Lw3/b;", "U0", "Lw3/b;", "getOnBindViewHolderListener", "()Lw3/b;", "setOnBindViewHolderListener", "(Lw3/b;)V", "onBindViewHolderListener", "a1", "getPreloadIndex", "setPreloadIndex", "preloadIndex", "b1", "getLoaded", "setLoaded", "loaded", "c1", "getStateEnabled", "setStateEnabled", "stateEnabled", "d1", "getEmptyLayout", "setEmptyLayout", "emptyLayout", "e1", "getErrorLayout", "setErrorLayout", "errorLayout", "f1", "getLoadingLayout", "setLoadingLayout", "loadingLayout", "g1", "getRefreshEnableWhenEmpty", "setRefreshEnableWhenEmpty", "refreshEnableWhenEmpty", "h1", "getRefreshEnableWhenError", "setRefreshEnableWhenError", "refreshEnableWhenError", "LD3/c;", "getStateChangedHandler", "()LD3/c;", "setStateChangedHandler", "(LD3/c;)V", "stateChangedHandler", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class PageRefreshLayout extends h {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final /* synthetic */ int f19145i1 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name and from kotlin metadata */
    public int index;

    /* JADX INFO: renamed from: P0, reason: collision with root package name and from kotlin metadata */
    public StateLayout stateLayout;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name and from kotlin metadata */
    public int stateLayoutId;

    /* JADX INFO: renamed from: R0, reason: collision with root package name and from kotlin metadata */
    public RecyclerView rv;

    /* JADX INFO: renamed from: S0, reason: collision with root package name and from kotlin metadata */
    public int recyclerViewId;

    /* JADX INFO: renamed from: T0, reason: collision with root package name and from kotlin metadata */
    public boolean upFetchEnabled;

    /* JADX INFO: renamed from: U0, reason: collision with root package name and from kotlin metadata */
    public InterfaceC4552b onBindViewHolderListener;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public View f19153V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f19154W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public boolean f19155X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f19156Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public l f19157Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name and from kotlin metadata */
    public int preloadIndex;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    public boolean loaded;

    /* JADX INFO: renamed from: c1, reason: collision with root package name and from kotlin metadata */
    public boolean stateEnabled;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    public int emptyLayout;

    /* JADX INFO: renamed from: e1, reason: collision with root package name and from kotlin metadata */
    public int errorLayout;

    /* JADX INFO: renamed from: f1, reason: collision with root package name and from kotlin metadata */
    public int loadingLayout;

    /* JADX INFO: renamed from: g1, reason: collision with root package name and from kotlin metadata */
    public boolean refreshEnableWhenEmpty;

    /* JADX INFO: renamed from: h1, reason: collision with root package name and from kotlin metadata */
    public boolean refreshEnableWhenError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.index = 1;
        this.stateLayoutId = -1;
        this.recyclerViewId = -1;
        this.onBindViewHolderListener = new i(this);
        this.preloadIndex = 3;
        this.stateEnabled = true;
        this.emptyLayout = -1;
        this.errorLayout = -1;
        this.loadingLayout = -1;
        this.refreshEnableWhenEmpty = true;
        this.refreshEnableWhenError = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f36923a);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leable.PageRefreshLayout)");
        try {
            setUpFetchEnabled(typedArrayObtainStyledAttributes.getBoolean(5, this.upFetchEnabled));
            setStateEnabled(typedArrayObtainStyledAttributes.getBoolean(6, this.stateEnabled));
            this.stateLayoutId = typedArrayObtainStyledAttributes.getResourceId(4, this.stateLayoutId);
            this.recyclerViewId = typedArrayObtainStyledAttributes.getResourceId(3, this.recyclerViewId);
            this.f4797P = false;
            this.f4797P = typedArrayObtainStyledAttributes.getBoolean(14, false);
            setEmptyLayout(typedArrayObtainStyledAttributes.getResourceId(0, this.emptyLayout));
            setErrorLayout(typedArrayObtainStyledAttributes.getResourceId(1, this.errorLayout));
            setLoadingLayout(typedArrayObtainStyledAttributes.getResourceId(2, this.loadingLayout));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static /* synthetic */ void B(PageRefreshLayout pageRefreshLayout, boolean z3, int i7) {
        boolean z7 = (i7 & 1) != 0;
        if ((i7 & 2) != 0) {
            z3 = true;
        }
        pageRefreshLayout.A(z7, z3);
    }

    public static void F(PageRefreshLayout pageRefreshLayout) {
        if (!pageRefreshLayout.loaded) {
            L(pageRefreshLayout, null, 2);
        } else if (pageRefreshLayout.getState() == b.None) {
            pageRefreshLayout.v(b.Refreshing);
            pageRefreshLayout.E(pageRefreshLayout);
        }
    }

    public static void I(PageRefreshLayout pageRefreshLayout, boolean z3, int i7) {
        StateLayout stateLayout;
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        if (pageRefreshLayout.stateEnabled && (stateLayout = pageRefreshLayout.stateLayout) != null) {
            stateLayout.k(f.f1417d, null);
            stateLayout.loaded = true;
        }
        B(pageRefreshLayout, z3, 1);
    }

    public static void J(PageRefreshLayout pageRefreshLayout) {
        StateLayout stateLayout;
        if (pageRefreshLayout.stateEnabled && (stateLayout = pageRefreshLayout.stateLayout) != null) {
            stateLayout.k(f.f1415b, null);
        }
        B(pageRefreshLayout, false, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void K(com.drake.brv.PageRefreshLayout r1, java.lang.String r2, int r3) {
        /*
            r3 = r3 & 1
            r0 = 0
            if (r3 == 0) goto L6
            r2 = r0
        L6:
            boolean r3 = r1.stateEnabled
            if (r3 == 0) goto L25
            boolean r3 = r1.loaded
            if (r3 == 0) goto L1b
            com.drake.statelayout.StateLayout r3 = r1.stateLayout
            if (r3 != 0) goto L13
            goto L17
        L13:
            D3.f r0 = r3.getStatus()
        L17:
            D3.f r3 = D3.f.f1417d
            if (r0 == r3) goto L25
        L1b:
            com.drake.statelayout.StateLayout r3 = r1.stateLayout
            if (r3 != 0) goto L20
            goto L25
        L20:
            D3.f r0 = D3.f.f1416c
            r3.k(r0, r2)
        L25:
            r2 = 2
            r3 = 0
            B(r1, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.PageRefreshLayout.K(com.drake.brv.PageRefreshLayout, java.lang.String, int):void");
    }

    public static void L(PageRefreshLayout pageRefreshLayout, Object obj, int i7) {
        StateLayout stateLayout;
        if ((i7 & 1) != 0) {
            obj = null;
        }
        if (!pageRefreshLayout.stateEnabled || (stateLayout = pageRefreshLayout.stateLayout) == null) {
            return;
        }
        StateLayout.j(stateLayout, obj, false, true, 2);
    }

    public static void z(PageRefreshLayout pageRefreshLayout, List list, l hasMore) {
        d dVarN;
        A isEmpty = new A(list, 2);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
        Intrinsics.checkNotNullParameter(hasMore, "hasMore");
        View view = pageRefreshLayout.f19153V0;
        RecyclerView recyclerView = pageRefreshLayout.rv;
        if (recyclerView != null) {
            dVarN = a.n(recyclerView);
        } else {
            if (!(view instanceof RecyclerView)) {
                throw new UnsupportedOperationException("Use parameter [adapter] on [addData] function or PageRefreshLayout direct wrap RecyclerView");
            }
            dVarN = a.n((RecyclerView) view);
        }
        boolean z3 = pageRefreshLayout.getState() == b.Refreshing || pageRefreshLayout.index == 1;
        if (z3) {
            ArrayList arrayList = dVarN.f36885A;
            if (arrayList == null) {
                dVarN.q(list);
            } else if (TypeIntrinsics.isMutableList(arrayList)) {
                int size = arrayList.size();
                arrayList.clear();
                dVarN.f36888D.clear();
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    dVarN.notifyItemRangeRemoved(dVarN.f36904y.size(), size);
                } else {
                    dVarN.a(-1, list, true);
                }
            }
            if (((Boolean) isEmpty.invoke()).booleanValue()) {
                J(pageRefreshLayout);
                return;
            }
        } else {
            dVarN.a(-1, list, true);
        }
        boolean zBooleanValue = ((Boolean) hasMore.invoke(dVarN)).booleanValue();
        pageRefreshLayout.index++;
        if (z3) {
            I(pageRefreshLayout, zBooleanValue, 2);
        } else {
            pageRefreshLayout.A(true, zBooleanValue);
        }
    }

    public final void A(boolean z3, boolean z7) {
        b state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "state");
        if (z3) {
            this.loaded = true;
        }
        StateLayout stateLayout = this.stateLayout;
        if (this.f19156Y0) {
            if (stateLayout == null) {
                this.f4774B = true;
            } else if ((stateLayout.getStatus() != f.f1415b || this.refreshEnableWhenEmpty) && (stateLayout.getStatus() != f.f1416c || this.refreshEnableWhenError)) {
                this.f4774B = true;
            } else {
                this.f4774B = false;
            }
        }
        b bVar = b.Refreshing;
        if (state == bVar) {
            if (!z7) {
                q();
            } else if (z3) {
                p(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4777C0))), 300) << 16, true, Boolean.FALSE);
            } else {
                p(0, false, null);
            }
        } else if (z7) {
            o(z3 ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4777C0))), 300) << 16 : 0, z3, false);
        } else {
            o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4777C0))), 300) << 16, true, true);
        }
        if (this.f4773A0 == bVar) {
            v(b.None);
        }
    }

    public final void C() {
        StateLayout stateLayout;
        if (D3.d.f1405d == -1 && this.errorLayout == -1 && D3.d.f1406e == -1 && this.emptyLayout == -1 && D3.d.f1407f == -1 && this.loadingLayout == -1) {
            setStateEnabled(false);
            return;
        }
        if (this.stateLayout == null) {
            int i7 = this.stateLayoutId;
            if (i7 == -1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                stateLayout = new StateLayout(context, null, 6);
                removeView(this.f19153V0);
                stateLayout.addView(this.f19153V0);
                View view = this.f19153V0;
                Intrinsics.checkNotNull(view);
                stateLayout.setContent(view);
                x(stateLayout);
            } else {
                stateLayout = (StateLayout) findViewById(i7);
            }
            this.stateLayout = stateLayout;
        }
        StateLayout stateLayout2 = this.stateLayout;
        if (stateLayout2 == null) {
            return;
        }
        stateLayout2.setEmptyLayout(getEmptyLayout());
        stateLayout2.setErrorLayout(getErrorLayout());
        stateLayout2.setLoadingLayout(getLoadingLayout());
        I4.k block = new I4.k(this, 1);
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout2.f19196e = block;
    }

    public final void D(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onEmpty = block;
    }

    public final void E(L8.d refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        H(false);
        if (this.f19155X0) {
            this.f4803V = true;
            this.f4776C = false;
        }
        this.index = 1;
        l lVar = this.f19157Z0;
        if (lVar == null) {
            return;
        }
        lVar.invoke(this);
    }

    public final void G() {
        float f5 = this.upFetchEnabled ? -1.0f : 1.0f;
        getLayout().setScaleY(f5);
        this.f4847w0.f7067a.setScaleY(f5);
        Object refreshFooter = getRefreshFooter();
        View view = refreshFooter == null ? null : ((P8.a) refreshFooter).getView();
        if (view == null) {
            return;
        }
        view.setScaleY(f5);
    }

    public final PageRefreshLayout H(boolean z3) {
        L8.b bVar = this.f4845v0;
        if (bVar != null && this.f4847w0 != null) {
            b bVar2 = this.f4773A0;
            if (bVar2 == b.Refreshing && z3) {
                q();
            } else if (bVar2 == b.Loading && z3) {
                o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4777C0))), 300) << 16, true, true);
            } else if (this.f4801T != z3) {
                this.f4801T = z3;
                if (bVar.a(z3)) {
                    this.f4802U = true;
                    if (this.f4801T && this.H && this.f4807b > 0 && ((P8.a) this.f4845v0).getSpinnerStyle() == c.f5808d && s(this.f4776C) && t(this.f4774B, this.f4843u0)) {
                        ((P8.a) this.f4845v0).getView().setTranslationY(this.f4807b);
                    }
                } else {
                    this.f4802U = false;
                    new RuntimeException("Footer:" + this.f4845v0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public final int getEmptyLayout() {
        return this.emptyLayout;
    }

    public final int getErrorLayout() {
        return this.errorLayout;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final int getLoadingLayout() {
        return this.loadingLayout;
    }

    public final InterfaceC4552b getOnBindViewHolderListener() {
        return this.onBindViewHolderListener;
    }

    public final int getPreloadIndex() {
        return this.preloadIndex;
    }

    public final int getRecyclerViewId() {
        return this.recyclerViewId;
    }

    public final boolean getRefreshEnableWhenEmpty() {
        return this.refreshEnableWhenEmpty;
    }

    public final boolean getRefreshEnableWhenError() {
        return this.refreshEnableWhenError;
    }

    public final RecyclerView getRv() {
        return this.rv;
    }

    public final D3.c getStateChangedHandler() {
        StateLayout stateLayout = this.stateLayout;
        Intrinsics.checkNotNull(stateLayout);
        return stateLayout.getStateChangedHandler();
    }

    public final boolean getStateEnabled() {
        return this.stateEnabled;
    }

    public final StateLayout getStateLayout() {
        return this.stateLayout;
    }

    public final int getStateLayoutId() {
        return this.stateLayoutId;
    }

    public final boolean getUpFetchEnabled() {
        return this.upFetchEnabled;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // K8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.drake.brv.PageRefreshLayout o(int r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            int r0 = r5 >> 16
            int r5 = r5 << 16
            int r5 = r5 >> 16
            K8.c r1 = new K8.c
            r1.<init>(r4, r0, r7, r6)
            if (r5 <= 0) goto L14
            android.os.Handler r6 = r4.f4851y0
            long r2 = (long) r5
            r6.postDelayed(r1, r2)
            goto L17
        L14:
            r1.run()
        L17:
            boolean r5 = r4.f19155X0
            if (r5 == 0) goto L38
            boolean r5 = r4.stateEnabled
            r6 = 1
            if (r5 == 0) goto L34
            com.drake.statelayout.StateLayout r5 = r4.stateLayout
            if (r5 != 0) goto L26
            r5 = 0
            goto L2a
        L26:
            D3.f r5 = r5.getStatus()
        L2a:
            D3.f r7 = D3.f.f1417d
            if (r5 == r7) goto L34
            r4.f4803V = r6
            r5 = 0
            r4.f4776C = r5
            goto L38
        L34:
            r4.f4803V = r6
            r4.f4776C = r6
        L38:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.PageRefreshLayout.o(int, boolean, boolean):com.drake.brv.PageRefreshLayout");
    }

    @Override // K8.h, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        G();
    }

    @Override // K8.h, android.view.View
    public final void onFinishInflate() {
        this.rv = (RecyclerView) findViewById(this.recyclerViewId);
        this.f4808b0 = this;
        this.f4810c0 = this;
        int i7 = 0;
        boolean z3 = this.f4776C || !this.f4803V;
        this.f4776C = z3;
        this.f19155X0 = z3;
        this.f19156Y0 = this.f4774B;
        if (this.f19153V0 == null) {
            int childCount = getChildCount();
            while (true) {
                if (i7 >= childCount) {
                    break;
                }
                int i9 = i7 + 1;
                View childAt = getChildAt(i7);
                if (!(childAt instanceof L8.a)) {
                    this.f19153V0 = childAt;
                    break;
                }
                i7 = i9;
            }
            if (this.stateEnabled) {
                C();
            }
            KeyEvent.Callback callback = this.rv;
            if (callback == null) {
                callback = this.f19153V0;
            }
            if (callback instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) callback;
                final RecyclerView recyclerView2 = (RecyclerView) callback;
                recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: r3.h
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                        int i18 = PageRefreshLayout.f19145i1;
                        PageRefreshLayout this$0 = this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                        if (adapter instanceof d) {
                            ((d) adapter).j.add(this$0.onBindViewHolderListener);
                        }
                    }
                });
            }
        }
        super.onFinishInflate();
        this.f19154W0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    @Override // K8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.drake.brv.PageRefreshLayout p(int r5, boolean r6, java.lang.Boolean r7) {
        /*
            r4 = this;
            int r0 = r5 >> 16
            int r5 = r5 << 16
            int r5 = r5 >> 16
            K8.b r1 = new K8.b
            r1.<init>(r4, r0, r7, r6)
            if (r5 <= 0) goto L14
            android.os.Handler r6 = r4.f4851y0
            long r2 = (long) r5
            r6.postDelayed(r1, r2)
            goto L17
        L14:
            r1.run()
        L17:
            boolean r5 = r4.f4797P
            r6 = 1
            r0 = 0
            if (r5 != 0) goto L37
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r5 != 0) goto L2c
            boolean r5 = r4.f4801T
            if (r5 != 0) goto L2a
            goto L2c
        L2a:
            r5 = r0
            goto L2d
        L2c:
            r5 = r6
        L2d:
            r4.f4797P = r5
            R8.a r7 = r4.f4847w0
            if (r7 == 0) goto L37
            F0.b r7 = r7.f7075i
            r7.f2749b = r5
        L37:
            boolean r5 = r4.f19155X0
            if (r5 == 0) goto L56
            boolean r5 = r4.stateEnabled
            if (r5 == 0) goto L52
            com.drake.statelayout.StateLayout r5 = r4.stateLayout
            if (r5 != 0) goto L45
            r5 = 0
            goto L49
        L45:
            D3.f r5 = r5.getStatus()
        L49:
            D3.f r7 = D3.f.f1417d
            if (r5 == r7) goto L52
            r4.f4803V = r6
            r4.f4776C = r0
            goto L56
        L52:
            r4.f4803V = r6
            r4.f4776C = r6
        L56:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.PageRefreshLayout.p(int, boolean, java.lang.Boolean):com.drake.brv.PageRefreshLayout");
    }

    public final void setEmptyLayout(int i7) {
        this.emptyLayout = i7;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setEmptyLayout(i7);
    }

    public final void setErrorLayout(int i7) {
        this.errorLayout = i7;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setErrorLayout(i7);
    }

    public final void setIndex(int i7) {
        this.index = i7;
    }

    public final void setLoaded(boolean z3) {
        this.loaded = z3;
    }

    public final void setLoadingLayout(int i7) {
        this.loadingLayout = i7;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setLoadingLayout(i7);
    }

    public final void setOnBindViewHolderListener(InterfaceC4552b interfaceC4552b) {
        Intrinsics.checkNotNullParameter(interfaceC4552b, "<set-?>");
        this.onBindViewHolderListener = interfaceC4552b;
    }

    public final void setPreloadIndex(int i7) {
        this.preloadIndex = i7;
    }

    public final void setRecyclerViewId(int i7) {
        this.recyclerViewId = i7;
    }

    public final void setRefreshEnableWhenEmpty(boolean z3) {
        this.refreshEnableWhenEmpty = z3;
    }

    public final void setRefreshEnableWhenError(boolean z3) {
        this.refreshEnableWhenError = z3;
    }

    public final void setRv(RecyclerView recyclerView) {
        this.rv = recyclerView;
    }

    public final void setStateChangedHandler(D3.c value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StateLayout stateLayout = this.stateLayout;
        Intrinsics.checkNotNull(stateLayout);
        stateLayout.setStateChangedHandler(value);
    }

    public final void setStateEnabled(boolean z3) {
        StateLayout stateLayout;
        this.stateEnabled = z3;
        if (this.f19154W0) {
            if (z3 && this.stateLayout == null) {
                C();
            } else {
                if (z3 || (stateLayout = this.stateLayout) == null) {
                    return;
                }
                StateLayout.g(stateLayout);
            }
        }
    }

    public final void setStateLayout(StateLayout stateLayout) {
        this.stateLayout = stateLayout;
    }

    public final void setStateLayoutId(int i7) {
        this.stateLayoutId = i7;
    }

    public final void setUpFetchEnabled(boolean z3) {
        if (z3 == this.upFetchEnabled) {
            return;
        }
        this.upFetchEnabled = z3;
        if (z3) {
            this.f19156Y0 = false;
            this.f4774B = false;
            Intrinsics.checkNotNullExpressionValue(this, "super.setEnableRefresh(enabled)");
            setNestedScrollingEnabled(false);
            this.f4793L = true;
            this.f4795N = true;
            j jVar = new j(2);
            this.f4812d0 = jVar;
            R8.a aVar = this.f4847w0;
            if (aVar != null) {
                aVar.f7075i = jVar;
            }
        } else {
            setNestedScrollingEnabled(false);
            C0455b c0455b = new C0455b(2);
            this.f4812d0 = c0455b;
            R8.a aVar2 = this.f4847w0;
            if (aVar2 != null) {
                aVar2.f7075i = c0455b;
            }
        }
        if (this.f19154W0) {
            G();
        }
    }
}
