package com.drake.statelayout;

import B.RunnableC0324a;
import D3.a;
import D3.c;
import D3.d;
import D3.e;
import D3.f;
import D3.g;
import W9.p;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R2\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR2\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR2\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010;\u001a\u0002032\u0006\u00104\u001a\u0002038F@FX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010?\u001a\u0002032\u0006\u00104\u001a\u0002038F@FX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R*\u0010C\u001a\u0002032\u0006\u00104\u001a\u0002038F@FX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00106\u001a\u0004\bA\u00108\"\u0004\bB\u0010:R\u001e\u0010E\u001a\u0004\u0018\u00010D8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR2\u0010I\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bI\u0010\n\u001a\u0004\bJ\u0010\f¨\u0006K"}, d2 = {"Lcom/drake/statelayout/StateLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "LJ9/A;", "setContent", "(Landroid/view/View;)V", "Lkotlin/Function2;", "", "b", "LW9/p;", "getOnEmpty", "()LW9/p;", "onEmpty", t.j, "getOnError", "onError", "d", "getOnLoading", "onLoading", "LD3/f;", "<set-?>", "f", "LD3/f;", "getStatus", "()LD3/f;", NotificationCompat.CATEGORY_STATUS, "", "g", "Z", "getLoaded", "()Z", "setLoaded", "(Z)V", "loaded", "", "h", "J", "getClickThrottle", "()J", "setClickThrottle", "(J)V", "clickThrottle", "LD3/c;", t.f21488e, "LD3/c;", "getStateChangedHandler", "()LD3/c;", "setStateChangedHandler", "(LD3/c;)V", "stateChangedHandler", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "j", "I", "getErrorLayout", "()I", "setErrorLayout", "(I)V", "errorLayout", "k", "getEmptyLayout", "setEmptyLayout", "emptyLayout", t.f21487d, "getLoadingLayout", "setLoadingLayout", "loadingLayout", "", "retryIds", "[I", "getRetryIds", "()[I", "onContent", "getOnContent", "statelayout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateLayout extends FrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f19191m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayMap f19192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public p onEmpty;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public p onError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public p onLoading;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f19196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public f status;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean loaded;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public long clickThrottle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public c stateChangedHandler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int errorLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int emptyLayout;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int loadingLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StateLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final View f(StateLayout stateLayout, f fVar, Object obj) {
        int loadingLayout;
        ArrayMap arrayMap = stateLayout.f19192a;
        g gVar = (g) arrayMap.get(fVar);
        if (gVar != null) {
            gVar.f1420b = obj;
            return gVar.f1419a;
        }
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            loadingLayout = stateLayout.getLoadingLayout();
        } else if (iOrdinal == 1) {
            loadingLayout = stateLayout.getEmptyLayout();
        } else if (iOrdinal == 2) {
            loadingLayout = stateLayout.getErrorLayout();
        } else {
            if (iOrdinal != 3) {
                throw new A0.f();
            }
            loadingLayout = -1;
        }
        if (loadingLayout != -1) {
            View view = LayoutInflater.from(stateLayout.getContext()).inflate(loadingLayout, (ViewGroup) stateLayout, false);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            arrayMap.put(fVar, new g(view, obj));
            return view;
        }
        int iOrdinal2 = fVar.ordinal();
        if (iOrdinal2 == 0) {
            throw new Resources.NotFoundException("No StateLayout loadingLayout is set");
        }
        if (iOrdinal2 == 1) {
            throw new Resources.NotFoundException("No StateLayout emptyLayout is set");
        }
        if (iOrdinal2 == 2) {
            throw new Resources.NotFoundException("No StateLayout errorLayout is set");
        }
        if (iOrdinal2 != 3) {
            throw new A0.f();
        }
        throw new Resources.NotFoundException("No StateLayout contentView is set");
    }

    public static void g(StateLayout stateLayout) {
        stateLayout.k(f.f1417d, null);
        stateLayout.loaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p getOnContent() {
        int[] iArr = d.f1402a;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p getOnEmpty() {
        p pVar = this.onEmpty;
        return pVar == null ? d.f1403b : pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p getOnError() {
        p pVar = this.onError;
        return pVar == null ? d.f1404c : pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p getOnLoading() {
        p pVar = this.onLoading;
        if (pVar != null) {
            return pVar;
        }
        int[] iArr = d.f1402a;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] getRetryIds() {
        int[] iArr = d.f1402a;
        return d.f1402a;
    }

    public static void h(StateLayout stateLayout) {
        stateLayout.k(f.f1415b, null);
    }

    public static void i(StateLayout stateLayout) {
        stateLayout.k(f.f1416c, null);
    }

    public static void j(StateLayout stateLayout, Object obj, boolean z3, boolean z7, int i7) {
        if ((i7 & 1) != 0) {
            obj = null;
        }
        if ((i7 & 2) != 0) {
            z3 = false;
        }
        if ((i7 & 4) != 0) {
            z7 = true;
        }
        if (!z3) {
            stateLayout.k(f.f1414a, obj);
        }
        if (!z7) {
            stateLayout.getClass();
            return;
        }
        p pVar = stateLayout.f19196e;
        if (pVar != null) {
            pVar.invoke(stateLayout, obj);
        }
    }

    public final long getClickThrottle() {
        return this.clickThrottle;
    }

    public final int getEmptyLayout() {
        int i7 = this.emptyLayout;
        return i7 == -1 ? d.f1406e : i7;
    }

    public final int getErrorLayout() {
        int i7 = this.errorLayout;
        return i7 == -1 ? d.f1405d : i7;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final int getLoadingLayout() {
        int i7 = this.loadingLayout;
        return i7 == -1 ? d.f1407f : i7;
    }

    public final c getStateChangedHandler() {
        return this.stateChangedHandler;
    }

    public final f getStatus() {
        return this.status;
    }

    public final void k(f fVar, Object obj) {
        f fVar2 = this.status;
        if (fVar2 == fVar) {
            g gVar = (g) this.f19192a.get(fVar2);
            if (Intrinsics.areEqual(gVar != null ? gVar.f1420b : null, obj)) {
                return;
            }
        }
        e eVar = new e(0, this, fVar, obj);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            eVar.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new RunnableC0324a(eVar, 1));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 1 || getChildCount() == 0) {
            throw new UnsupportedOperationException("StateLayout only have one child view");
        }
        if (this.f19192a.size() == 0) {
            View view = getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            setContent(view);
        }
    }

    public final void setClickThrottle(long j) {
        this.clickThrottle = j;
    }

    public final void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f19192a.put(f.f1417d, new g(view, null));
    }

    public final void setEmptyLayout(int i7) {
        if (this.emptyLayout != i7) {
            this.f19192a.remove(f.f1415b);
            this.emptyLayout = i7;
        }
    }

    public final void setErrorLayout(int i7) {
        if (this.errorLayout != i7) {
            this.f19192a.remove(f.f1416c);
            this.errorLayout = i7;
        }
    }

    public final void setLoaded(boolean z3) {
        this.loaded = z3;
    }

    public final void setLoadingLayout(int i7) {
        if (this.loadingLayout != i7) {
            this.f19192a.remove(f.f1414a);
            this.loadingLayout = i7;
        }
    }

    public final void setStateChangedHandler(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.stateChangedHandler = cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StateLayout(Context context, AttributeSet attributeSet, int i7) {
        attributeSet = (i7 & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.f19192a = new ArrayMap();
        this.status = f.f1417d;
        this.clickThrottle = d.f1409h;
        this.stateChangedHandler = d.f1408g;
        this.errorLayout = -1;
        this.emptyLayout = -1;
        this.loadingLayout = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1400a);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr… R.styleable.StateLayout)");
        try {
            setEmptyLayout(typedArrayObtainStyledAttributes.getResourceId(0, -1));
            setErrorLayout(typedArrayObtainStyledAttributes.getResourceId(1, -1));
            setLoadingLayout(typedArrayObtainStyledAttributes.getResourceId(2, -1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
