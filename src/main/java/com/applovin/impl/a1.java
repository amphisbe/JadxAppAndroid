package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import b.C0821b;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import m.AbstractC3879d;
import o.AbstractC4089a;

/* JADX INFO: loaded from: classes.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o.h f13508b;

    public class a extends o.o {
        public a() {
        }

        @Override // o.o
        public void onCustomTabsServiceConnected(ComponentName componentName, o.h hVar) {
            a1.this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                a1.this.f13507a.O().a("CustomTabsManager", "Connection successful: " + componentName);
            }
            a1.this.f13508b = hVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            a1.this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                a1.this.f13507a.O().a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            a1.this.f13508b = null;
        }
    }

    public class b extends AbstractC4089a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f13510a;

        public b(com.applovin.impl.adview.a aVar) {
            this.f13510a = new WeakReference(aVar);
        }

        @Override // o.AbstractC4089a
        public void onNavigationEvent(int i7, Bundle bundle) {
            com.applovin.impl.adview.a aVar = (com.applovin.impl.adview.a) this.f13510a.get();
            if (aVar == null) {
                a1.this.f13507a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    a1.this.f13507a.O().b("CustomTabsManager", "Unable to track navigation event (" + i7 + "). Controller is null.");
                }
                return;
            }
            com.applovin.impl.sdk.ad.b bVarG = aVar.g();
            if (bVarG == null) {
                a1.this.f13507a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    a1.this.f13507a.O().b("CustomTabsManager", "Unable to track navigation event (" + i7 + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i7) {
                case 1:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsNavigationStarted(bVarG);
                    }
                    break;
                case 2:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsNavigationFinished(bVarG);
                    }
                    break;
                case 3:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsNavigationFailed(bVarG);
                    }
                    break;
                case 4:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsNavigationAborted(bVarG);
                    }
                    break;
                case 5:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsTabShown(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    l2.c(aVar.e(), bVarG, aVar.i());
                    break;
                case 6:
                    if (bVarG.X0()) {
                        a1.this.f13507a.k().trackCustomTabsTabHidden(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    l2.a(aVar.e(), bVarG, aVar.i());
                    break;
                default:
                    a1.this.f13507a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        a1.this.f13507a.O().a("CustomTabsManager", "Unknown navigation event: " + i7);
                    }
                    break;
            }
        }

        @Override // o.AbstractC4089a
        public void onRelationshipValidationResult(int i7, Uri uri, boolean z3, Bundle bundle) {
            a1.this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO = a1.this.f13507a.O();
                StringBuilder sb2 = new StringBuilder("Validation ");
                AbstractC3879d.u(i7, z3 ? "succeeded" : "failed", " for session-URL relation(", "), requestedOrigin(", sb2);
                sb2.append(uri);
                sb2.append(")");
                oVarO.a("CustomTabsManager", sb2.toString());
            }
        }
    }

    public a1(com.applovin.impl.sdk.k kVar) {
        this.f13507a = kVar;
    }

    public void b(List list, o.r rVar) {
        if (list.isEmpty()) {
            return;
        }
        if (rVar != null) {
            a("warmup urls", new F0.F(9, this, list, rVar));
            return;
        }
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
        }
    }

    public void a() {
        if (((Boolean) this.f13507a.a(l4.f14611w6)).booleanValue() && this.f13508b == null) {
            String strB = o.h.b(com.applovin.impl.sdk.k.o(), this.f13507a.c(l4.f14618x6), true);
            String strB2 = o.h.b(com.applovin.impl.sdk.k.o(), null, false);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.f13507a.a(l4.f14626y6)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(strB2, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strB, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(strB, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strB2, linkedList);
            }
            if (linkedList.isEmpty()) {
                this.f13507a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13507a.O().b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
                    return;
                }
                return;
            }
            a(linkedList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.LinkedList r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Retrying with next package name..."
            java.lang.String r1 = "CustomTabsManager"
            r2 = 0
            android.content.Context r3 = com.applovin.impl.sdk.k.o()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r7.poll()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L31
            com.applovin.impl.a1$a r5 = new com.applovin.impl.a1$a     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            boolean r2 = o.h.a(r3, r4, r5)     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto L33
            com.applovin.impl.sdk.k r3 = r6.f13507a     // Catch: java.lang.Throwable -> L31
            r3.O()     // Catch: java.lang.Throwable -> L31
            boolean r3 = com.applovin.impl.sdk.o.a()     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L33
            com.applovin.impl.sdk.k r3 = r6.f13507a     // Catch: java.lang.Throwable -> L31
            com.applovin.impl.sdk.o r3 = r3.O()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "Custom Tabs service not available"
            r3.b(r1, r4)     // Catch: java.lang.Throwable -> L31
            goto L33
        L31:
            r3 = move-exception
            goto L47
        L33:
            if (r2 != 0) goto L7f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L7f
            com.applovin.impl.sdk.k r2 = r6.f13507a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L7c
            goto L73
        L47:
            com.applovin.impl.sdk.k r4 = r6.f13507a     // Catch: java.lang.Throwable -> L5e
            r4.O()     // Catch: java.lang.Throwable -> L5e
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L60
            com.applovin.impl.sdk.k r4 = r6.f13507a     // Catch: java.lang.Throwable -> L5e
            com.applovin.impl.sdk.o r4 = r4.O()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Failed to bind to service"
            r4.a(r1, r5, r3)     // Catch: java.lang.Throwable -> L5e
            goto L60
        L5e:
            r3 = move-exception
            goto L80
        L60:
            if (r2 != 0) goto L7f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L7f
            com.applovin.impl.sdk.k r2 = r6.f13507a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L7c
        L73:
            com.applovin.impl.sdk.k r2 = r6.f13507a
            com.applovin.impl.sdk.o r2 = r2.O()
            r2.a(r1, r0)
        L7c:
            r6.a(r7)
        L7f:
            return
        L80:
            if (r2 != 0) goto L9f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L9f
            com.applovin.impl.sdk.k r2 = r6.f13507a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L9c
            com.applovin.impl.sdk.k r2 = r6.f13507a
            com.applovin.impl.sdk.o r2 = r2.O()
            r2.a(r1, r0)
        L9c:
            r6.a(r7)
        L9f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.a1.a(java.util.LinkedList):void");
    }

    public o.r a(com.applovin.impl.adview.a aVar) {
        if (this.f13508b == null) {
            this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13507a.O().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            o.r rVarC = this.f13508b.c(new b(aVar));
            a(rVarC, aVar.g());
            return rVarC;
        } catch (Exception e2) {
            this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13507a.O().a("CustomTabsManager", "Failed to create Custom Tabs session", e2);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List list, o.r rVar) {
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Warming up URLs: " + list);
        }
        boolean zC = false;
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(str2));
            arrayList.add(bundle);
        }
        try {
            zC = ((C0821b) rVar.f35262b).c(rVar.f35263c, Uri.parse(str), rVar.a(null), arrayList);
        } catch (RemoteException unused) {
        }
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Warmup for URLs ".concat(zC ? "succeeded" : "failed"));
        }
    }

    public void a(String str, com.applovin.impl.adview.a aVar, Activity activity) {
        if (a("launch url", new S4.f(this, aVar, activity, str))) {
            this.f13507a.m0().pauseForClick();
        } else {
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_failure"), CollectionUtils.map("url", str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.adview.a aVar, Activity activity, String str) {
        a(aVar, activity).a(activity, Uri.parse(str));
    }

    private void a(o.r rVar, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null || !bVar.H0()) {
            return;
        }
        a("client warmup", new F0.F(8, this, bVar, rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.applovin.impl.sdk.ad.b bVar, o.r rVar) {
        this.f13508b.d();
        b1 b1VarA = bVar.A();
        if (b1VarA == null) {
            return;
        }
        Integer numE = b1VarA.e();
        String strB = b1VarA.b();
        if (numE == null || TextUtils.isEmpty(strB)) {
            return;
        }
        if (rVar == null) {
            this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13507a.O().b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                return;
            }
            return;
        }
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Validating session-URL relation: " + numE + " with digital asset link: " + strB);
        }
        int iIntValue = numE.intValue();
        Uri uri = Uri.parse(strB);
        if (iIntValue < 1 || iIntValue > 2) {
            return;
        }
        try {
            ((C0821b) rVar.f35262b).i(rVar.f35263c, iIntValue, uri, rVar.a(null));
        } catch (RemoteException unused) {
        }
    }

    private o.m a(com.applovin.impl.adview.a aVar, Activity activity) {
        this.f13507a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13507a.O().a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        com.applovin.impl.sdk.ad.b bVarG = aVar.g();
        o.l lVar = new o.l(aVar.h());
        b1 b1VarA = bVarG != null ? bVarG.A() : null;
        boolean zBooleanValue = ((Boolean) this.f13507a.a(l4.f14633z6)).booleanValue();
        Intent intent = lVar.f35246a;
        if (zBooleanValue) {
            int i7 = R.anim.applovin_slide_up_animation;
            int i9 = R.anim.applovin_slide_down_animation;
            lVar.f35248c = ActivityOptions.makeCustomAnimation(activity, i7, i9);
            intent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(activity, i7, i9).toBundle());
        }
        if (b1VarA != null) {
            Integer numH = b1VarA.h();
            if (numH != null) {
                int iIntValue = numH.intValue() | (-16777216);
                Bundle bundle = new Bundle();
                bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", iIntValue);
                lVar.f35250e = bundle;
            }
            Integer numA = b1VarA.a();
            if (numA != null) {
                int iIntValue2 = numA.intValue() | (-16777216);
                if (lVar.f35249d == null) {
                    lVar.f35249d = new SparseArray();
                }
                SparseArray sparseArray = lVar.f35249d;
                Bundle bundle2 = new Bundle();
                bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", iIntValue2);
                sparseArray.put(2, bundle2);
            }
            Boolean boolI = b1VarA.i();
            if (boolI != null) {
                intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", boolI.booleanValue());
            }
            Boolean boolG = b1VarA.g();
            if (boolG != null) {
                intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", boolG.booleanValue() ? 1 : 0);
            }
            Boolean boolC = b1VarA.c();
            if (boolC != null) {
                lVar.f35252g = boolC.booleanValue();
            }
            Integer numF = b1VarA.f();
            if (numF != null) {
                lVar.b(numF.intValue());
            }
        }
        o.m mVarA = lVar.a();
        if (b1VarA != null) {
            String strD = b1VarA.d();
            Intent intent2 = mVarA.f35253a;
            if (strD != null) {
                intent2.putExtra("android.intent.extra.REFERRER", Uri.parse(strD));
            }
            Bundle bundleV = bVarG.v();
            if (!bundleV.isEmpty()) {
                intent2.putExtra("com.android.browser.headers", bundleV);
            }
        }
        return mVarA;
    }

    private boolean a(String str, Runnable runnable) {
        try {
            this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13507a.O().a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.f13507a.O();
            if (!com.applovin.impl.sdk.o.a()) {
                return true;
            }
            this.f13507a.O().a("CustomTabsManager", "Finished operation: " + str);
            return true;
        } catch (Throwable th) {
            this.f13507a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f13507a.O().a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.f13507a.E().a("CustomTabsManager", str, th);
            return false;
        }
    }
}
