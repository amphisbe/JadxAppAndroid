package com.facebook.internal;

import K9.AbstractC0528l;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.login.EnumC3020e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f19629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f19630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f19631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer[] f19632d;

    static {
        G g10 = new G();
        f19629a = g10;
        f19630b = g10.a();
        ArrayList arrayList = null;
        if (!Y4.a.b(g10)) {
            try {
                ArrayList arrayListD0 = K9.p.d0(new F(0));
                arrayListD0.addAll(g10.a());
                arrayList = arrayListD0;
            } catch (Throwable th) {
                Y4.a.a(g10, th);
            }
        }
        G g11 = f19629a;
        if (!Y4.a.b(g11)) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new F(3));
                ArrayList arrayList3 = f19630b;
                map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                map.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                Y4.a.a(g11, th2);
            }
        }
        f19631c = new AtomicBoolean(false);
        f19632d = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final int b(TreeSet treeSet, int i7, int[] versionSpec) {
        if (Y4.a.b(G.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(versionSpec, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = versionSpec.length - 1;
            Iterator itDescendingIterator = treeSet.descendingIterator();
            int iMax = -1;
            while (itDescendingIterator.hasNext()) {
                Integer fbAppVersion = (Integer) itDescendingIterator.next();
                Intrinsics.checkNotNullExpressionValue(fbAppVersion, "fbAppVersion");
                iMax = Math.max(iMax, fbAppVersion.intValue());
                while (length >= 0 && versionSpec[length] > fbAppVersion.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (versionSpec[length] == fbAppVersion.intValue()) {
                    if (length % 2 == 0) {
                        return Math.min(iMax, i7);
                    }
                    return -1;
                }
            }
            return -1;
        } catch (Throwable th) {
            Y4.a.a(G.class, th);
            return 0;
        }
    }

    public static final Intent d(Context context) {
        ResolveInfo resolveInfoResolveService;
        if (Y4.a.b(G.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Iterator it = f19630b.iterator();
            while (it.hasNext()) {
                Intent intentAddCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((F) it.next()).b()).addCategory("android.intent.category.DEFAULT");
                if (Y4.a.b(G.class)) {
                    intentAddCategory = null;
                } else {
                    try {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (intentAddCategory != null && (resolveInfoResolveService = context.getPackageManager().resolveService(intentAddCategory, 0)) != null) {
                            HashSet hashSet = AbstractC3008o.f19702a;
                            String str = resolveInfoResolveService.serviceInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(str, "resolveInfo.serviceInfo.packageName");
                            if (!AbstractC3008o.a(context, str)) {
                            }
                        }
                    } catch (Throwable th) {
                        Y4.a.a(G.class, th);
                    }
                    intentAddCategory = null;
                }
                if (intentAddCategory != null) {
                    return intentAddCategory;
                }
            }
            return null;
        } catch (Throwable th2) {
            Y4.a.a(G.class, th2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.content.Intent e(android.content.Intent r8, android.os.Bundle r9, com.facebook.p r10) {
        /*
            java.lang.Class<com.facebook.internal.G> r0 = com.facebook.internal.G.class
            boolean r1 = Y4.a.b(r0)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.lang.String r1 = "requestIntent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)     // Catch: java.lang.Throwable -> L94
            boolean r1 = Y4.a.b(r0)     // Catch: java.lang.Throwable -> L94
            java.lang.String r3 = "action_id"
            java.lang.String r4 = "com.facebook.platform.protocol.BRIDGE_ARGS"
            if (r1 == 0) goto L1b
        L19:
            r1 = r2
            goto L48
        L1b:
            if (r8 != 0) goto L1e
            goto L19
        L1e:
            int r1 = i(r8)     // Catch: java.lang.Throwable -> L33
            boolean r1 = j(r1)     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L37
            android.os.Bundle r1 = r8.getBundleExtra(r4)     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L35
            java.lang.String r1 = r1.getString(r3)     // Catch: java.lang.Throwable -> L33
            goto L3d
        L33:
            r1 = move-exception
            goto L44
        L35:
            r1 = r2
            goto L3d
        L37:
            java.lang.String r1 = "com.facebook.platform.protocol.CALL_ID"
            java.lang.String r1 = r8.getStringExtra(r1)     // Catch: java.lang.Throwable -> L33
        L3d:
            if (r1 == 0) goto L19
            java.util.UUID r1 = java.util.UUID.fromString(r1)     // Catch: java.lang.IllegalArgumentException -> L19 java.lang.Throwable -> L33
            goto L48
        L44:
            Y4.a.a(r0, r1)     // Catch: java.lang.Throwable -> L94
            goto L19
        L48:
            if (r1 != 0) goto L4b
            return r2
        L4b:
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Throwable -> L94
            r5.<init>()     // Catch: java.lang.Throwable -> L94
            java.lang.String r6 = "com.facebook.platform.protocol.PROTOCOL_VERSION"
            int r8 = i(r8)     // Catch: java.lang.Throwable -> L94
            r5.putExtra(r6, r8)     // Catch: java.lang.Throwable -> L94
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L94
            r8.<init>()     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L94
            r8.putString(r3, r1)     // Catch: java.lang.Throwable -> L94
            if (r10 == 0) goto L96
            java.lang.String r1 = "error"
            boolean r3 = Y4.a.b(r0)     // Catch: java.lang.Throwable -> L94
            if (r3 == 0) goto L71
        L6f:
            r3 = r2
            goto L90
        L71:
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8b
            r3.<init>()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r6 = "error_description"
            java.lang.String r7 = r10.toString()     // Catch: java.lang.Throwable -> L8b
            r3.putString(r6, r7)     // Catch: java.lang.Throwable -> L8b
            boolean r10 = r10 instanceof com.facebook.r     // Catch: java.lang.Throwable -> L8b
            if (r10 == 0) goto L90
            java.lang.String r10 = "error_type"
            java.lang.String r6 = "UserCanceled"
            r3.putString(r10, r6)     // Catch: java.lang.Throwable -> L8b
            goto L90
        L8b:
            r10 = move-exception
            Y4.a.a(r0, r10)     // Catch: java.lang.Throwable -> L94
            goto L6f
        L90:
            r8.putBundle(r1, r3)     // Catch: java.lang.Throwable -> L94
            goto L96
        L94:
            r8 = move-exception
            goto La1
        L96:
            r5.putExtra(r4, r8)     // Catch: java.lang.Throwable -> L94
            if (r9 == 0) goto La0
            java.lang.String r8 = "com.facebook.platform.protocol.RESULT_ARGS"
            r5.putExtra(r8, r9)     // Catch: java.lang.Throwable -> L94
        La0:
            return r5
        La1:
            Y4.a.a(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.G.e(android.content.Intent, android.os.Bundle, com.facebook.p):android.content.Intent");
    }

    public static final Bundle h(Intent intent) {
        if (Y4.a.b(G.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return !j(i(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            Y4.a.a(G.class, th);
            return null;
        }
    }

    public static final int i(Intent intent) {
        if (Y4.a.b(G.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            Y4.a.a(G.class, th);
            return 0;
        }
    }

    public static final boolean j(int i7) {
        if (Y4.a.b(G.class)) {
            return false;
        }
        try {
            return AbstractC0528l.q0(f19632d, Integer.valueOf(i7)) && i7 >= 20140701;
        } catch (Throwable th) {
            Y4.a.a(G.class, th);
            return false;
        }
    }

    public static final void k() {
        if (Y4.a.b(G.class)) {
            return;
        }
        try {
            if (f19631c.compareAndSet(false, true)) {
                com.facebook.v.c().execute(new H4.a(17));
            }
        } catch (Throwable th) {
            Y4.a.a(G.class, th);
        }
    }

    public final ArrayList a() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            return K9.p.d0(new F(2), new F(4));
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final Intent c(F f5, String str, Collection collection, String str2, boolean z3, EnumC3020e enumC3020e, String str3, String str4, boolean z7, String str5, boolean z10, com.facebook.login.D d9, boolean z11, boolean z12, String str6) {
        String str7;
        String str8 = "com.facebook.katana.ProxyAuth";
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            switch (f5.f19628b) {
                case 0:
                case 3:
                    str8 = null;
                    break;
                case 1:
                    str8 = "com.instagram.platform.AppAuthorizeActivity";
                    break;
            }
            if (str8 == null) {
                return null;
            }
            Intent intentPutExtra = new Intent().setClassName(f5.b(), str8).putExtra("client_id", str);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");
            com.facebook.v vVar = com.facebook.v.f19952a;
            intentPutExtra.putExtra("facebook_sdk_version", "17.0.1");
            if (!(collection == null || collection.isEmpty())) {
                intentPutExtra.putExtra("scope", TextUtils.join(",", collection));
            }
            if (!L.D(str2)) {
                intentPutExtra.putExtra("e2e", str2);
            }
            intentPutExtra.putExtra("state", str3);
            switch (f5.f19628b) {
                case 1:
                    str7 = "token,signed_request,graph_domain,granted_scopes";
                    break;
                default:
                    str7 = "id_token,token,signed_request,graph_domain";
                    break;
            }
            intentPutExtra.putExtra("response_type", str7);
            intentPutExtra.putExtra("nonce", str6);
            intentPutExtra.putExtra("return_scopes", "true");
            if (z3) {
                intentPutExtra.putExtra("default_audience", enumC3020e.f19829a);
            }
            intentPutExtra.putExtra("legacy_override", com.facebook.v.d());
            intentPutExtra.putExtra("auth_type", str4);
            if (z7) {
                intentPutExtra.putExtra("fail_on_logged_out", true);
            }
            intentPutExtra.putExtra("messenger_page_id", str5);
            intentPutExtra.putExtra("reset_messenger_state", z10);
            if (z11) {
                intentPutExtra.putExtra("fx_app", d9.f19798a);
            }
            if (z12) {
                intentPutExtra.putExtra("skip_dedupe", true);
            }
            return intentPutExtra;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6 A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #3 {all -> 0x00aa, blocks: (B:5:0x000e, B:48:0x00b2, B:47:0x00af, B:41:0x00a6, B:11:0x004a, B:8:0x0029), top: B:54:0x000e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0087 A[EXC_TOP_SPLITTER, LOOP:0: B:55:0x0087->B:34:0x008d, LOOP_START, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.TreeSet f(com.facebook.internal.F r14) {
        /*
            r13 = this;
            java.lang.String r0 = "version"
            java.lang.String r1 = "Failed to query content resolver."
            java.lang.String r2 = "com.facebook.internal.G"
            boolean r3 = Y4.a.b(r13)
            r4 = 0
            if (r3 == 0) goto Le
            return r4
        Le:
            java.util.TreeSet r3 = new java.util.TreeSet     // Catch: java.lang.Throwable -> Laa
            r3.<init>()     // Catch: java.lang.Throwable -> Laa
            android.content.Context r5 = com.facebook.v.a()     // Catch: java.lang.Throwable -> Laa
            android.content.ContentResolver r6 = r5.getContentResolver()     // Catch: java.lang.Throwable -> Laa
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Laa
            java.lang.String r5 = "content://"
            boolean r7 = Y4.a.b(r13)     // Catch: java.lang.Throwable -> Laa
            if (r7 == 0) goto L29
        L27:
            r7 = r4
            goto L4e
        L29:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = r14.b()     // Catch: java.lang.Throwable -> L49
            r7.append(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = ".provider.PlatformProvider/versions"
            r7.append(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Throwable -> L49
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.String r7 = "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)     // Catch: java.lang.Throwable -> L49
            r7 = r5
            goto L4e
        L49:
            r5 = move-exception
            Y4.a.a(r13, r5)     // Catch: java.lang.Throwable -> Laa
            goto L27
        L4e:
            android.content.Context r5 = com.facebook.v.a()     // Catch: java.lang.Throwable -> L66
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L66
            java.lang.String r14 = r14.b()     // Catch: java.lang.Throwable -> L66
            java.lang.String r9 = ".provider.PlatformProvider"
            java.lang.String r14 = kotlin.jvm.internal.Intrinsics.stringPlus(r14, r9)     // Catch: java.lang.Throwable -> L66
            r9 = 0
            android.content.pm.ProviderInfo r14 = r5.resolveContentProvider(r14, r9)     // Catch: java.lang.Throwable -> L66 java.lang.RuntimeException -> L69
            goto L6e
        L66:
            r14 = move-exception
            r0 = r4
            goto Lac
        L69:
            r14 = move-exception
            android.util.Log.e(r2, r1, r14)     // Catch: java.lang.Throwable -> L66
            r14 = r4
        L6e:
            if (r14 == 0) goto La2
            r11 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r14 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L66 java.lang.IllegalArgumentException -> L78 java.lang.SecurityException -> L7d java.lang.NullPointerException -> L81
            goto L85
        L78:
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L66
        L7b:
            r14 = r4
            goto L85
        L7d:
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L66
            goto L7b
        L81:
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L66
            goto L7b
        L85:
            if (r14 == 0) goto La3
        L87:
            boolean r1 = r14.moveToNext()     // Catch: java.lang.Throwable -> L9d
            if (r1 == 0) goto La3
            int r1 = r14.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L9d
            int r1 = r14.getInt(r1)     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L9d
            r3.add(r1)     // Catch: java.lang.Throwable -> L9d
            goto L87
        L9d:
            r0 = move-exception
            r12 = r0
            r0 = r14
            r14 = r12
            goto Lac
        La2:
            r14 = r4
        La3:
            if (r14 != 0) goto La6
            goto La9
        La6:
            r14.close()     // Catch: java.lang.Throwable -> Laa
        La9:
            return r3
        Laa:
            r14 = move-exception
            goto Lb3
        Lac:
            if (r0 != 0) goto Laf
            goto Lb2
        Laf:
            r0.close()     // Catch: java.lang.Throwable -> Laa
        Lb2:
            throw r14     // Catch: java.lang.Throwable -> Laa
        Lb3:
            Y4.a.a(r13, r14)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.G.f(com.facebook.internal.F):java.util.TreeSet");
    }

    public final androidx.work.r g(int[] iArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            k();
            ArrayList<F> arrayList = f19630b;
            if (arrayList == null) {
                androidx.work.r rVar = new androidx.work.r();
                rVar.f10429a = -1;
                return rVar;
            }
            for (F f5 : arrayList) {
                TreeSet treeSet = f5.f19627a;
                int iIntValue = 0;
                if (treeSet == null || !Intrinsics.areEqual(Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                    f5.a(false);
                }
                TreeSet treeSet2 = f5.f19627a;
                if (!Y4.a.b(G.class)) {
                    try {
                        iIntValue = f19632d[0].intValue();
                    } catch (Throwable th) {
                        Y4.a.a(G.class, th);
                    }
                }
                int iB = b(treeSet2, iIntValue, iArr);
                if (iB != -1) {
                    androidx.work.r rVar2 = new androidx.work.r();
                    rVar2.f10429a = iB;
                    return rVar2;
                }
            }
            androidx.work.r rVar3 = new androidx.work.r();
            rVar3.f10429a = -1;
            return rVar3;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }
}
