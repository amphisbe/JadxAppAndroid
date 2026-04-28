package com.example.shortsky.modules.settings;

import A4.d;
import A4.l;
import E4.b0;
import P3.c;
import P3.e;
import R1.q;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.LifecycleOwnerKt;
import b4.H2;
import com.example.shortsky.Config;
import com.example.shortsky.model.LanguageModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/settings/SettingsActivity;", "LP3/c;", "Lb4/H2;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsActivity.kt\ncom/example/shortsky/modules/settings/SettingsActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n*L\n1#1,135:1\n256#2,2:136\n298#2,2:145\n298#2,2:147\n24#3:138\n137#3,3:139\n25#3,3:142\n*S KotlinDebug\n*F\n+ 1 SettingsActivity.kt\ncom/example/shortsky/modules/settings/SettingsActivity\n*L\n72#1:136,2\n105#1:145,2\n106#1:147,2\n53#1:138\n53#1:139,3\n53#1:142,3\n*E\n"})
public final class SettingsActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19375d = 0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(com.example.shortsky.modules.settings.SettingsActivity r6, P9.c r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof A4.o
            if (r0 == 0) goto L16
            r0 = r7
            A4.o r0 = (A4.o) r0
            int r1 = r0.f168d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f168d = r1
            goto L1b
        L16:
            A4.o r0 = new A4.o
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f166b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f168d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            android.widget.TextView r6 = r0.f165a
            I4.d.u(r7)
            goto L55
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            I4.d.u(r7)
            h0.m r6 = r6.j()
            b4.H2 r6 = (b4.H2) r6
            android.widget.TextView r6 = r6.f10776t
            vb.e r7 = ob.M.f35587a
            vb.d r7 = vb.ExecutorC4544d.f38378a
            A4.p r2 = new A4.p
            r4 = 2
            r5 = 0
            r2.<init>(r4, r5)
            r0.f165a = r6
            r0.f168d = r3
            java.lang.Object r7 = ob.AbstractC4133C.G(r7, r2, r0)
            if (r7 != r1) goto L55
            goto L5c
        L55:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r6.setText(r7)
            J9.A r1 = J9.A.f4453a
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.modules.settings.SettingsActivity.s(com.example.shortsky.modules.settings.SettingsActivity, P9.c):java.lang.Object");
    }

    @Override // P3.c
    public final void i() {
        c.q(this, ((H2) j()).f10782z, 1);
        TextView textView = ((H2) j()).f10777u;
        LanguageModel language = Config.INSTANCE.getLanguage();
        textView.setText(language != null ? language.getDisplayName() : null);
        ((H2) j()).f10782z.setOnTitleBarListener(new q(this, 2));
        LinearLayout accountManage = ((H2) j()).f10774r;
        Intrinsics.checkNotNullExpressionValue(accountManage, "accountManage");
        a.A(accountManage, new l(this, 0));
        LinearLayout privacy = ((H2) j()).f10779w;
        Intrinsics.checkNotNullExpressionValue(privacy, "privacy");
        a.A(privacy, new l(this, 1));
        LinearLayout service = ((H2) j()).f10781y;
        Intrinsics.checkNotNullExpressionValue(service, "service");
        a.A(service, new l(this, 2));
        LinearLayout selectLanguage = ((H2) j()).f10780x;
        Intrinsics.checkNotNullExpressionValue(selectLanguage, "selectLanguage");
        selectLanguage.setVisibility(8);
        ShapeTextView logOut = ((H2) j()).f10778v;
        Intrinsics.checkNotNullExpressionValue(logOut, "logOut");
        a.A(logOut, new l(this, 3));
        ((H2) j()).f10772A.setText(AbstractC4667b.e());
        LinearLayout versionLl = ((H2) j()).f10773B;
        Intrinsics.checkNotNullExpressionValue(versionLl, "versionLl");
        a.A(versionLl, new l(this, 4));
        LinearLayout cacheLl = ((H2) j()).f10775s;
        Intrinsics.checkNotNullExpressionValue(cacheLl, "cacheLl");
        a.A(cacheLl, new l(this, 5));
    }

    @Override // P3.c
    public final void k() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new A4.q(this, null), 3);
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.settings_activity;
    }

    @Override // P3.c
    public final void n() {
        b0.f2235d.observe(this, new d(new l(this, 6)));
    }
}
