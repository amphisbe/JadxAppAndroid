package com.facebook.login;

import B.RunnableC0324a;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y;
import com.bytedance.vodsetting.Module;
import com.facebook.C1135a;
import com.facebook.C2987c;
import com.facebook.EnumC2991g;
import com.facebook.FacebookActivity;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.L;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/k;", "Landroidx/fragment/app/y;", "<init>", "()V", "com/facebook/login/z", "a2/f", "com/facebook/login/i", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class k extends DialogInterfaceOnCancelListenerC0786y {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public View f19847E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public TextView f19848F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public TextView f19849G;
    public l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final AtomicBoolean f19850I = new AtomicBoolean();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile com.facebook.D f19851J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile ScheduledFuture f19852K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile i f19853L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f19854M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f19855N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public r f19856O;

    public final void e(String userId, a2.f fVar, String accessToken, Date date, Date date2) {
        l lVar = this.H;
        if (lVar != null) {
            String applicationId = com.facebook.v.b();
            ArrayList arrayList = (ArrayList) fVar.f9076b;
            ArrayList arrayList2 = (ArrayList) fVar.f9077c;
            ArrayList arrayList3 = (ArrayList) fVar.f9078d;
            EnumC2991g enumC2991g = EnumC2991g.DEVICE_AUTH;
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(userId, "userId");
            C1135a token = new C1135a(accessToken, applicationId, userId, arrayList, arrayList2, arrayList3, enumC2991g, date, null, date2);
            r rVar = lVar.d().f19917g;
            Intrinsics.checkNotNullParameter(token, "token");
            lVar.d().d(new t(rVar, s.SUCCESS, token, null, null));
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public final View f(boolean z3) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "requireActivity().layoutInflater");
        View viewInflate = layoutInflater.inflate(z3 ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.f19847E = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.confirmation_code);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f19848F = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.cancel_button);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
        }
        ((Button) viewFindViewById3).setOnClickListener(new B4.e(this, 4));
        View viewFindViewById4 = viewInflate.findViewById(R.id.com_facebook_device_auth_instructions);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) viewFindViewById4;
        this.f19849G = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return viewInflate;
    }

    public final void l() {
        if (this.f19850I.compareAndSet(false, true)) {
            i iVar = this.f19853L;
            if (iVar != null) {
                T4.b bVar = T4.b.f7579a;
                T4.b.a(iVar.f19841b);
            }
            l lVar = this.H;
            if (lVar != null) {
                lVar.d().d(new t(lVar.d().f19917g, s.CANCEL, null, "User canceled log in.", null));
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void m(com.facebook.p ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (this.f19850I.compareAndSet(false, true)) {
            i iVar = this.f19853L;
            if (iVar != null) {
                T4.b bVar = T4.b.f7579a;
                T4.b.a(iVar.f19841b);
            }
            l lVar = this.H;
            if (lVar != null) {
                Intrinsics.checkNotNullParameter(ex, "ex");
                r rVar = lVar.d().f19917g;
                String message = ex.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                lVar.d().d(new t(rVar, s.ERROR, null, TextUtils.join(": ", arrayList), null));
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void n(String str, long j, Long l9) {
        com.facebook.G g10 = com.facebook.G.f19420a;
        Bundle bundleH = AbstractC3879d.h("fields", "id,permissions,name");
        Date date = j != 0 ? new Date((j * 1000) + new Date().getTime()) : null;
        Date date2 = l9.longValue() != 0 ? new Date(l9.longValue() * 1000) : null;
        C1135a c1135a = new C1135a(str, com.facebook.v.b(), "0", null, null, null, null, date, null, date2);
        String str2 = com.facebook.C.j;
        com.facebook.C cK = Rb.c.K(c1135a, "me", new C2987c(2, this, str, date, date2));
        cK.f19393h = g10;
        Intrinsics.checkNotNullParameter(bundleH, "<set-?>");
        cK.f19389d = bundleH;
        cK.d();
    }

    public final void o() {
        i iVar = this.f19853L;
        if (iVar != null) {
            iVar.f19844e = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        i iVar2 = this.f19853L;
        bundle.putString(Module.ResponseKey.Code, iVar2 == null ? null : iVar2.f19842c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(com.facebook.v.b());
        sb2.append('|');
        AbstractC3003j.l();
        String str = com.facebook.v.f19957f;
        if (str == null) {
            throw new com.facebook.p("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb2.append(str);
        bundle.putString("access_token", sb2.toString());
        String str2 = com.facebook.C.j;
        this.f19851J = new com.facebook.C(null, "device/login_status", bundle, com.facebook.G.f19421b, new C3021f(this, 0)).d();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y
    public final Dialog onCreateDialog(Bundle bundle) {
        j jVar = new j(this, requireActivity());
        jVar.setContentView(f(T4.b.c() && !this.f19855N));
        return jVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        i iVar;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        v vVar = (v) ((FacebookActivity) requireActivity()).f19419a;
        this.H = (l) (vVar == null ? null : vVar.l().f());
        if (bundle != null && (iVar = (i) bundle.getParcelable("request_state")) != null) {
            q(iVar);
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.f19854M = true;
        this.f19850I.set(true);
        super.onDestroyView();
        com.facebook.D d9 = this.f19851J;
        if (d9 != null) {
            d9.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f19852K;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f19854M) {
            return;
        }
        l();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f19853L != null) {
            outState.putParcelable("request_state", this.f19853L);
        }
    }

    public final void p() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        i iVar = this.f19853L;
        Long lValueOf = iVar == null ? null : Long.valueOf(iVar.f19843d);
        if (lValueOf != null) {
            synchronized (l.f19857d) {
                try {
                    if (l.f19858e == null) {
                        l.f19858e = new ScheduledThreadPoolExecutor(1);
                    }
                    scheduledThreadPoolExecutor = l.f19858e;
                    if (scheduledThreadPoolExecutor == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundExecutor");
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f19852K = scheduledThreadPoolExecutor.schedule(new RunnableC0324a(this, 27), lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(com.facebook.login.i r18) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.k.q(com.facebook.login.i):void");
    }

    public final void r(r request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f19856O = request;
        Bundle b8 = new Bundle();
        b8.putString("scope", TextUtils.join(",", request.f19883b));
        String str = request.f19888g;
        Intrinsics.checkNotNullParameter(b8, "b");
        if (!L.D(str)) {
            b8.putString("redirect_uri", str);
        }
        String str2 = request.f19890i;
        Intrinsics.checkNotNullParameter(b8, "b");
        if (!L.D(str2)) {
            b8.putString("target_user_id", str2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(com.facebook.v.b());
        sb2.append('|');
        AbstractC3003j.l();
        String str3 = com.facebook.v.f19957f;
        if (str3 == null) {
            throw new com.facebook.p("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb2.append(str3);
        b8.putString("access_token", sb2.toString());
        T4.b bVar = T4.b.f7579a;
        String str4 = null;
        if (!Y4.a.b(T4.b.class)) {
            try {
                HashMap map = new HashMap();
                String DEVICE = Build.DEVICE;
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                map.put("device", DEVICE);
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                map.put("model", MODEL);
                String string = new JSONObject(map).toString();
                Intrinsics.checkNotNullExpressionValue(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
                str4 = string;
            } catch (Throwable th) {
                Y4.a.a(T4.b.class, th);
            }
        }
        b8.putString("device_info", str4);
        String str5 = com.facebook.C.j;
        new com.facebook.C(null, "device/login", b8, com.facebook.G.f19421b, new C3021f(this, 1)).d();
    }
}
