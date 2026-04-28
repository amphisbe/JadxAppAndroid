package com.example.shortsky.modules.help;

import A4.f;
import B4.d;
import J9.A;
import P3.c;
import P3.e;
import W9.l;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import b4.I0;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.example.shortsky.modules.help.HelpCenterActivity;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import d4.C3303a;
import fc.a;
import i4.C3670a;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n6.C4034b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/help/HelpCenterActivity;", "LP3/c;", "Lb4/I0;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHelpCenterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelpCenterActivity.kt\ncom/example/shortsky/modules/help/HelpCenterActivity\n+ 2 RxHttpKtx.kt\ncom/example/shortsky/common/net/ktx/RxHttpKtxKt\n+ 3 RxHttpExtension.kt\nrxhttp/wrapper/param/RxHttpExtensionKt\n+ 4 Utils.kt\nrxhttp/wrapper/utils/Utils\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n+ 7 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 8 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 9 Color.kt\nandroidx/core/graphics/ColorKt\n+ 10 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 11 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n*L\n1#1,120:1\n48#2,18:121\n66#2,2:141\n16#3:139\n85#4:140\n1557#5:143\n1628#5,3:144\n256#6,2:147\n24#7:149\n137#7,3:150\n25#7,3:153\n24#7:156\n137#7,3:157\n25#7,3:160\n13#8,6:163\n31#8,6:169\n13#8,6:175\n470#9:181\n243#10,6:182\n243#10,6:206\n1161#11,11:188\n1147#11,7:199\n*S KotlinDebug\n*F\n+ 1 HelpCenterActivity.kt\ncom/example/shortsky/modules/help/HelpCenterActivity\n*L\n111#1:121,18\n111#1:141,2\n111#1:139\n111#1:140\n112#1:143\n112#1:144,3\n114#1:147,2\n44#1:149\n44#1:150,3\n44#1:153,3\n52#1:156\n52#1:157,3\n52#1:160,3\n56#1:163,6\n64#1:169,6\n65#1:175,6\n66#1:181\n68#1:182,6\n59#1:206,6\n62#1:188,11\n85#1:199,7\n*E\n"})
public final class HelpCenterActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19326d = 0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable s(com.example.shortsky.modules.help.HelpCenterActivity r9, P9.c r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.modules.help.HelpCenterActivity.s(com.example.shortsky.modules.help.HelpCenterActivity, P9.c):java.io.Serializable");
    }

    @Override // P3.c
    public final void i() {
        c.q(this, ((I0) j()).f10791w, 1);
        ((I0) j()).f10791w.setOnTitleBarListener(new C3303a(this, 18));
        FrameLayout recordIcon = ((I0) j()).f10788t;
        Intrinsics.checkNotNullExpressionValue(recordIcon, "recordIcon");
        final int i7 = 0;
        a.A(recordIcon, new l(this) { // from class: o4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HelpCenterActivity f35441b;

            {
                this.f35441b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                HelpCenterActivity this$0 = this.f35441b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        int i9 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        break;
                    case 1:
                        int i10 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubmitFeedbackActivity.f19331f.getClass();
                        C4034b.b(this$0, 0);
                        break;
                    default:
                        int i11 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent2 = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr2.length != 0) {
                            com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent2);
                        }
                        this$0.startActivity(intent2);
                        break;
                }
                return a3;
            }
        });
        ShapeLinearLayout feedback = ((I0) j()).f10786r;
        Intrinsics.checkNotNullExpressionValue(feedback, "feedback");
        final int i9 = 1;
        a.A(feedback, new l(this) { // from class: o4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HelpCenterActivity f35441b;

            {
                this.f35441b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                HelpCenterActivity this$0 = this.f35441b;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        int i92 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        break;
                    case 1:
                        int i10 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubmitFeedbackActivity.f19331f.getClass();
                        C4034b.b(this$0, 0);
                        break;
                    default:
                        int i11 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent2 = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr2.length != 0) {
                            com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent2);
                        }
                        this$0.startActivity(intent2);
                        break;
                }
                return a3;
            }
        });
        FrameLayout recordIcon2 = ((I0) j()).f10788t;
        Intrinsics.checkNotNullExpressionValue(recordIcon2, "recordIcon");
        final int i10 = 2;
        a.A(recordIcon2, new l(this) { // from class: o4.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HelpCenterActivity f35441b;

            {
                this.f35441b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                HelpCenterActivity this$0 = this.f35441b;
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        int i92 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        break;
                    case 1:
                        int i102 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubmitFeedbackActivity.f19331f.getClass();
                        C4034b.b(this$0, 0);
                        break;
                    default:
                        int i11 = HelpCenterActivity.f19326d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent2 = new Intent(this$0, (Class<?>) FeedbackHistoryActivity.class);
                        if (jVarArr2.length != 0) {
                            com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent2);
                        }
                        this$0.startActivity(intent2);
                        break;
                }
                return a3;
            }
        });
        RecyclerView rv = ((I0) j()).f10789u;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.m(rv, new C3670a(24));
        a.C(rv, new d(29));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((I0) j()).f10790v;
        f block = new f(this, 9);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.help_center_activity;
    }
}
