package q4;

import J9.A;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.AbstractC0869b1;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;
import o4.C4113f;
import ob.AbstractC4133C;
import ob.X;

/* JADX INFO: renamed from: q4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4269f extends S3.d {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v(q4.C4269f r11, int r12, int r13, P9.c r14) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.C4269f.v(q4.f, int, int, P9.c):java.lang.Object");
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.invitation_record_dialog;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0869b1) getBinding()).f11125s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: q4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4269f f36268b;

            {
                this.f36268b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        View it = (View) obj;
                        C4269f this$0 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        C4269f this$02 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.w(0);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        C4269f this$03 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.w(1);
                        break;
                    case 3:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        C4269f this$04 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$04), null, null, new C4266c(this$04, onRefresh, null), 3);
                        break;
                    default:
                        PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                        C4269f this$05 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$05, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$05), null, null, new C4267d(this$05, onRefresh2, null), 3);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView activated = ((AbstractC0869b1) getBinding()).f11124r;
        Intrinsics.checkNotNullExpressionValue(activated, "activated");
        final int i9 = 1;
        fc.a.A(activated, new W9.l(this) { // from class: q4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4269f f36268b;

            {
                this.f36268b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        View it = (View) obj;
                        C4269f this$0 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        C4269f this$02 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.w(0);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        C4269f this$03 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.w(1);
                        break;
                    case 3:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        C4269f this$04 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$04), null, null, new C4266c(this$04, onRefresh, null), 3);
                        break;
                    default:
                        PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                        C4269f this$05 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$05, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$05), null, null, new C4267d(this$05, onRefresh2, null), 3);
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView unactivated = ((AbstractC0869b1) getBinding()).f11130x;
        Intrinsics.checkNotNullExpressionValue(unactivated, "unactivated");
        final int i10 = 2;
        fc.a.A(unactivated, new W9.l(this) { // from class: q4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4269f f36268b;

            {
                this.f36268b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        View it = (View) obj;
                        C4269f this$0 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        C4269f this$02 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.w(0);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        C4269f this$03 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.w(1);
                        break;
                    case 3:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        C4269f this$04 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$04), null, null, new C4266c(this$04, onRefresh, null), 3);
                        break;
                    default:
                        PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                        C4269f this$05 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$05, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$05), null, null, new C4267d(this$05, onRefresh2, null), 3);
                        break;
                }
                return A.f4453a;
            }
        });
        RecyclerView rv1 = ((AbstractC0869b1) getBinding()).f11128v;
        Intrinsics.checkNotNullExpressionValue(rv1, "rv1");
        fc.a.v(rv1, 15);
        fc.a.m(rv1, new X(7));
        fc.a.C(rv1, new C4113f(7));
        RecyclerView rv2 = ((AbstractC0869b1) getBinding()).f11129w;
        Intrinsics.checkNotNullExpressionValue(rv2, "rv2");
        fc.a.v(rv2, 15);
        fc.a.m(rv2, new X(8));
        fc.a.C(rv2, new C4113f(8));
        w(0);
        PageRefreshLayout pageRefreshLayout = ((AbstractC0869b1) getBinding()).f11126t;
        final int i11 = 3;
        W9.l block = new W9.l(this) { // from class: q4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4269f f36268b;

            {
                this.f36268b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        View it = (View) obj;
                        C4269f this$0 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        C4269f this$02 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.w(0);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        C4269f this$03 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.w(1);
                        break;
                    case 3:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        C4269f this$04 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$04), null, null, new C4266c(this$04, onRefresh, null), 3);
                        break;
                    default:
                        PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                        C4269f this$05 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$05, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$05), null, null, new C4267d(this$05, onRefresh2, null), 3);
                        break;
                }
                return A.f4453a;
            }
        };
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
        PageRefreshLayout pageRefreshLayout2 = ((AbstractC0869b1) getBinding()).f11127u;
        final int i12 = 4;
        W9.l block2 = new W9.l(this) { // from class: q4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4269f f36268b;

            {
                this.f36268b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        View it = (View) obj;
                        C4269f this$0 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        View it2 = (View) obj;
                        C4269f this$02 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        this$02.w(0);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        C4269f this$03 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.w(1);
                        break;
                    case 3:
                        PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                        C4269f this$04 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$04), null, null, new C4266c(this$04, onRefresh, null), 3);
                        break;
                    default:
                        PageRefreshLayout onRefresh2 = (PageRefreshLayout) obj;
                        C4269f this$05 = this.f36268b;
                        Intrinsics.checkNotNullParameter(this$05, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh2, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$05), null, null, new C4267d(this$05, onRefresh2, null), 3);
                        break;
                }
                return A.f4453a;
            }
        };
        pageRefreshLayout2.getClass();
        Intrinsics.checkNotNullParameter(block2, "block");
        pageRefreshLayout2.f19157Z0 = block2;
        PageRefreshLayout.L(pageRefreshLayout2, null, 3);
    }

    public final void w(int i7) {
        if (i7 == 0) {
            ((AbstractC0869b1) getBinding()).f11124r.getTextColorBuilder().setTextColor(-1).intoTextColor();
            ((AbstractC0869b1) getBinding()).f11130x.getTextColorBuilder().setTextColor(Color.parseColor("#666666")).intoTextColor();
            ((AbstractC0869b1) getBinding()).f11124r.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FF2E4F")).intoBackground();
            ((AbstractC0869b1) getBinding()).f11130x.getShapeDrawableBuilder().setSolidColor(0).intoBackground();
            PageRefreshLayout page1 = ((AbstractC0869b1) getBinding()).f11126t;
            Intrinsics.checkNotNullExpressionValue(page1, "page1");
            page1.setVisibility(0);
            PageRefreshLayout page2 = ((AbstractC0869b1) getBinding()).f11127u;
            Intrinsics.checkNotNullExpressionValue(page2, "page2");
            page2.setVisibility(8);
            return;
        }
        ((AbstractC0869b1) getBinding()).f11124r.getTextColorBuilder().setTextColor(Color.parseColor("#666666")).intoTextColor();
        ((AbstractC0869b1) getBinding()).f11130x.getTextColorBuilder().setTextColor(-1).intoTextColor();
        ((AbstractC0869b1) getBinding()).f11124r.getShapeDrawableBuilder().setSolidColor(0).intoBackground();
        ((AbstractC0869b1) getBinding()).f11130x.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FF2E4F")).intoBackground();
        PageRefreshLayout page12 = ((AbstractC0869b1) getBinding()).f11126t;
        Intrinsics.checkNotNullExpressionValue(page12, "page1");
        page12.setVisibility(8);
        PageRefreshLayout page22 = ((AbstractC0869b1) getBinding()).f11127u;
        Intrinsics.checkNotNullExpressionValue(page22, "page2");
        page22.setVisibility(0);
    }
}
