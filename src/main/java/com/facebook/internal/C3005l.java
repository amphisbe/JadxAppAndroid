package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.facebook.C1135a;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: com.facebook.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/internal/l;", "Landroidx/fragment/app/y;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class C3005l extends DialogInterfaceOnCancelListenerC0786y {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Dialog f19695E;

    public final void e(Bundle bundle, com.facebook.p pVar) {
        androidx.fragment.app.N activity = getActivity();
        if (activity == null) {
            return;
        }
        G g10 = G.f19629a;
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "fragmentActivity.intent");
        activity.setResult(pVar == null ? -1 : 0, G.e(intent, bundle, pVar));
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.f19695E instanceof T) && isResumed()) {
            Dialog dialog = this.f19695E;
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((T) dialog).d();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        androidx.fragment.app.N context;
        T t10;
        final int i7 = 1;
        final int i9 = 0;
        super.onCreate(bundle);
        if (this.f19695E == null && (context = getActivity()) != null) {
            Intent intent = context.getIntent();
            G g10 = G.f19629a;
            Intrinsics.checkNotNullExpressionValue(intent, "intent");
            Bundle bundleH = G.h(intent);
            if (bundleH == null ? false : bundleH.getBoolean("is_fallback", false)) {
                url = bundleH != null ? bundleH.getString("url") : null;
                if (L.D(url)) {
                    com.facebook.v vVar = com.facebook.v.f19952a;
                    context.finish();
                    return;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String expectedRedirectUrl = com.applovin.impl.N.m("fb%s://bridge/", "java.lang.String.format(format, *args)", 1, new Object[]{com.facebook.v.b()});
                int i10 = DialogC3009p.f19703o;
                if (url == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
                T.b(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                AbstractC3003j.l();
                int i11 = T.f19660m;
                if (i11 == 0) {
                    AbstractC3003j.l();
                    i11 = T.f19660m;
                }
                DialogC3009p dialogC3009p = new DialogC3009p(context, i11);
                dialogC3009p.f19662b = "fbconnect://success";
                dialogC3009p.f19661a = url;
                Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
                dialogC3009p.f19662b = expectedRedirectUrl;
                dialogC3009p.f19663c = new N(this) { // from class: com.facebook.internal.k

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C3005l f19694b;

                    {
                        this.f19694b = this;
                    }

                    @Override // com.facebook.internal.N
                    public final void c(Bundle bundle2, com.facebook.p pVar) {
                        switch (i7) {
                            case 0:
                                C3005l this$0 = this.f19694b;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                this$0.e(bundle2, pVar);
                                break;
                            default:
                                C3005l this$02 = this.f19694b;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                androidx.fragment.app.N activity = this$02.getActivity();
                                if (activity != null) {
                                    Intent intent2 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent2.putExtras(bundle2);
                                    activity.setResult(-1, intent2);
                                    activity.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                t10 = dialogC3009p;
            } else {
                String action = bundleH == null ? null : bundleH.getString(TextureRenderKeys.KEY_IS_ACTION);
                Bundle bundle2 = bundleH == null ? null : bundleH.getBundle(MetricsSQLiteCacheKt.METRICS_PARAMS);
                if (L.D(action)) {
                    com.facebook.v vVar2 = com.facebook.v.f19952a;
                    context.finish();
                    return;
                }
                if (action == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(action, "action");
                Date date = C1135a.f19453l;
                C1135a c1135aU = android.support.v4.media.session.a.u();
                if (!android.support.v4.media.session.a.D()) {
                    AbstractC3003j.j(context, "context");
                    url = com.facebook.v.b();
                }
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                N n10 = new N(this) { // from class: com.facebook.internal.k

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C3005l f19694b;

                    {
                        this.f19694b = this;
                    }

                    @Override // com.facebook.internal.N
                    public final void c(Bundle bundle22, com.facebook.p pVar) {
                        switch (i9) {
                            case 0:
                                C3005l this$0 = this.f19694b;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                this$0.e(bundle22, pVar);
                                break;
                            default:
                                C3005l this$02 = this.f19694b;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                androidx.fragment.app.N activity = this$02.getActivity();
                                if (activity != null) {
                                    Intent intent2 = new Intent();
                                    if (bundle22 == null) {
                                        bundle22 = new Bundle();
                                    }
                                    intent2.putExtras(bundle22);
                                    activity.setResult(-1, intent2);
                                    activity.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (c1135aU != null) {
                    bundle2.putString(MBridgeConstans.APP_ID, c1135aU.f19463h);
                    bundle2.putString("access_token", c1135aU.f19460e);
                } else {
                    bundle2.putString(MBridgeConstans.APP_ID, url);
                }
                int i12 = T.f19660m;
                Intrinsics.checkNotNullParameter(context, "context");
                T.b(context);
                t10 = new T(context, action, bundle2, com.facebook.login.D.FACEBOOK, n10);
            }
            this.f19695E = t10;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f19695E;
        if (dialog != null) {
            if (dialog != null) {
                return dialog;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
        }
        e(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.f19695E;
        if (dialog instanceof T) {
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((T) dialog).d();
        }
    }
}
