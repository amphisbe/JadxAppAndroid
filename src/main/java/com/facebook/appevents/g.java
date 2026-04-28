package com.facebook.appevents;

import Da.EnumC0402z;
import Da.f0;
import Gb.y;
import Va.A;
import Va.x;
import Za.P;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModel;
import androidx.view.ViewModelKt;
import com.facebook.C1135a;
import com.facebook.C2992h;
import com.facebook.EnumC2991g;
import com.facebook.internal.L;
import com.facebook.v;
import com.google.android.gms.ads.AdError;
import com.hjq.bar.TitleBar;
import com.mbridge.msdk.out.MBConfiguration;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import d.AbstractActivityC3295p;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3808c;
import ka.InterfaceC3813h;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import m0.C3902a;
import m0.C3903b;
import mb.AbstractC3930a;
import mb.u;
import n7.C4041c;
import ob.AbstractC4133C;
import ob.M;
import ob.r0;
import org.json.JSONException;
import org.json.JSONObject;
import p0.C4173b;
import p0.C4184m;
import p0.C4185n;
import pa.C4226b;
import pa.C4227c;
import s1.C4405e;
import tb.C4465c;
import vb.C4545e;
import vb.ExecutorC4544d;
import wa.C4568a;
import wa.InterfaceC4572e;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    /* JADX WARN: Removed duplicated region for block: B:32:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void A(android.content.Context r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "locales"
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales: "
            java.lang.String r3 = "Storing App Locales : app-locales: "
            java.lang.String r4 = ""
            boolean r4 = r9.equals(r4)
            java.lang.String r5 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            if (r4 == 0) goto L16
            r8.deleteFile(r5)
            return
        L16:
            r4 = 0
            java.io.FileOutputStream r8 = r8.openFileOutput(r5, r4)     // Catch: java.io.FileNotFoundException -> L66
            org.xmlpull.v1.XmlSerializer r4 = android.util.Xml.newSerializer()
            r5 = 0
            r4.setOutput(r8, r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            java.lang.String r6 = "UTF-8"
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r4.startDocument(r6, r7)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r4.startTag(r5, r0)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            java.lang.String r6 = "application_locales"
            r4.attribute(r5, r6, r9)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r4.endTag(r5, r0)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r4.endDocument()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            r0.append(r9)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            java.lang.String r3 = " persisted successfully."
            r0.append(r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            android.util.Log.d(r1, r0)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            if (r8 == 0) goto L5f
        L4e:
            r8.close()     // Catch: java.io.IOException -> L5f
            goto L5f
        L52:
            r9 = move-exception
            goto L60
        L54:
            r0 = move-exception
            java.lang.String r9 = r2.concat(r9)     // Catch: java.lang.Throwable -> L52
            android.util.Log.w(r1, r9, r0)     // Catch: java.lang.Throwable -> L52
            if (r8 == 0) goto L5f
            goto L4e
        L5f:
            return
        L60:
            if (r8 == 0) goto L65
            r8.close()     // Catch: java.io.IOException -> L65
        L65:
            throw r9
        L66:
            java.lang.String r8 = "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing "
            android.util.Log.w(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.g.A(android.content.Context, java.lang.String):void");
    }

    public static C3903b B(String name, Z6.a aVar) {
        C4545e c4545e = M.f35587a;
        C4465c scope = AbstractC4133C.b(ExecutorC4544d.f38378a.plus(AbstractC4133C.e()));
        Intrinsics.checkNotNullParameter(name, "name");
        C3902a produceMigrations = C3902a.f34441e;
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C3903b(name, aVar, produceMigrations, scope);
    }

    public static final synchronized r C() {
        r rVar;
        Throwable th;
        f fVar;
        String str;
        String str2;
        Object object;
        Context contextA = v.a();
        rVar = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = contextA.openFileInput("AppEventsLogger.persistedevents");
                Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                fVar = new f(new BufferedInputStream(fileInputStreamOpenFileInput));
                try {
                    object = fVar.readObject();
                } catch (FileNotFoundException unused) {
                    L.e(fVar);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e2) {
                        e = e2;
                        str = "com.facebook.appevents.g";
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.w("com.facebook.appevents.g", "Got unexpected exception while reading events: ", e);
                    L.e(fVar);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e11) {
                        e = e11;
                        str = "com.facebook.appevents.g";
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e);
                    }
                }
            } catch (FileNotFoundException unused2) {
                fVar = null;
            } catch (Exception e12) {
                e = e12;
                fVar = null;
            } catch (Throwable th2) {
                th = th2;
                L.e(null);
                try {
                    contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e13) {
                    Log.w("com.facebook.appevents.g", "Got unexpected exception when removing events file: ", e13);
                }
                throw th;
            }
            if (object == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
            }
            r rVar2 = (r) object;
            L.e(fVar);
            try {
                contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            } catch (Exception e14) {
                Log.w("com.facebook.appevents.g", "Got unexpected exception when removing events file: ", e14);
            }
            rVar = rVar2;
            if (rVar == null) {
                rVar = new r();
            }
        } catch (Throwable th3) {
            th = th3;
            L.e(null);
            contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            throw th;
        }
        return rVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r2 = r4.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0045 A[EXC_TOP_SPLITTER, PHI: r2
  0x0045: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:25:0x004e, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String D(android.content.Context r9) {
        /*
            java.lang.String r0 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = ""
            java.io.FileInputStream r3 = r9.openFileInput(r0)     // Catch: java.io.FileNotFoundException -> L6b
            org.xmlpull.v1.XmlPullParser r4 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            java.lang.String r5 = "UTF-8"
            r4.setInput(r3, r5)     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            int r5 = r4.getDepth()     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
        L17:
            int r6 = r4.next()     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            r7 = 1
            if (r6 == r7) goto L43
            r7 = 3
            if (r6 != r7) goto L2a
            int r8 = r4.getDepth()     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            if (r8 <= r5) goto L43
            goto L2a
        L28:
            r9 = move-exception
            goto L65
        L2a:
            if (r6 == r7) goto L17
            r7 = 4
            if (r6 != r7) goto L30
            goto L17
        L30:
            java.lang.String r6 = r4.getName()     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            java.lang.String r7 = "locales"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
            if (r6 == 0) goto L17
            java.lang.String r5 = "application_locales"
            r6 = 0
            java.lang.String r2 = r4.getAttributeValue(r6, r5)     // Catch: java.lang.Throwable -> L28 java.lang.Throwable -> L49
        L43:
            if (r3 == 0) goto L51
        L45:
            r3.close()     // Catch: java.io.IOException -> L51
            goto L51
        L49:
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r1, r4)     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L51
            goto L45
        L51:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L61
            java.lang.String r9 = "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: "
            java.lang.String r9 = r9.concat(r2)
            android.util.Log.d(r1, r9)
            goto L64
        L61:
            r9.deleteFile(r0)
        L64:
            return r2
        L65:
            if (r3 == 0) goto L6a
            r3.close()     // Catch: java.io.IOException -> L6a
        L6a:
            throw r9
        L6b:
            java.lang.String r9 = "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r1, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.g.D(android.content.Context):java.lang.String");
    }

    public static final void E(r rVar) {
        Context contextA = v.a();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextA.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(rVar);
                L.e(objectOutputStream2);
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
                try {
                    Log.w("com.facebook.appevents.g", "Got unexpected exception while persisting events: ", th);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                } finally {
                    L.e(objectOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void F(TitleBar view, String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        view.setTitle(com.example.shortsky.common.language.e.a(key));
    }

    public static Ia.b G(Ia.c topLevelFqName) {
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        return new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
    }

    public static void a(String str, Exception exc) {
        Log.e("OMIDLIB", str, exc);
    }

    public static A5.e b(A5.e eVar, InterfaceC3813h containingDeclaration, qa.n nVar, int i7) {
        if ((i7 & 2) != 0) {
            nVar = null;
        }
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return new A5.e((C4568a) eVar.f190b, nVar != null ? new y(eVar, containingDeclaration, nVar, 0) : (InterfaceC4572e) eVar.f191c, C8.a.k(J9.h.f4469c, new A(15, eVar, containingDeclaration)));
    }

    public static int c(int i7, int i9) {
        return E.a.i(i7, (Color.alpha(i7) * i9) / 255);
    }

    public static final A5.e d(A5.e eVar, InterfaceC3861h additionalAnnotations) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return eVar;
        }
        return new A5.e((C4568a) eVar.f190b, (InterfaceC4572e) eVar.f191c, C8.a.k(J9.h.f4469c, new A(16, eVar, additionalAnnotations)));
    }

    public static C4185n e(Context context) {
        ProviderInfo providerInfo;
        A5.e eVar;
        ApplicationInfo applicationInfo;
        C4041c c4173b = Build.VERSION.SDK_INT >= 28 ? new C4173b() : new C4041c();
        PackageManager packageManager = context.getPackageManager();
        L.f.d(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            eVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrJ = c4173b.j(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrJ) {
                    arrayList.add(signature.toByteArray());
                }
                eVar = new A5.e(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                eVar = null;
            }
        }
        if (eVar == null) {
            return null;
        }
        return new C4185n(new C4184m(context, eVar));
    }

    public static C1135a f(Bundle bundle, String applicationId) {
        String string;
        EnumC2991g enumC2991g = EnumC2991g.FACEBOOK_APPLICATION_SERVICE;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Date dateO = L.o(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date dateO2 = L.o(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new C1135a(string2, applicationId, string, stringArrayList, null, null, enumC2991g, dateO, new Date(), dateO2, bundle.getString("graph_domain"));
    }

    public static C1135a g(Collection collection, Bundle bundle, EnumC2991g enumC2991g, String applicationId) {
        Collection collectionD0;
        ArrayList arrayListD0;
        ArrayList arrayListD02;
        Object[] array;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Date dateO = L.o(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string == null) {
            return null;
        }
        Date dateO2 = L.o(bundle, "data_access_expiration_time", new Date(0L));
        String string2 = bundle.getString("granted_scopes");
        if (string2 == null || string2.length() <= 0) {
            collectionD0 = collection;
        } else {
            Object[] array2 = u.d0(string2, new String[]{","}, 0, 6).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array2;
            collectionD0 = K9.p.d0(Arrays.copyOf(strArr, strArr.length));
        }
        String string3 = bundle.getString("denied_scopes");
        if (string3 == null || string3.length() <= 0) {
            arrayListD0 = null;
        } else {
            Object[] array3 = u.d0(string3, new String[]{","}, 0, 6).toArray(new String[0]);
            if (array3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array3;
            arrayListD0 = K9.p.d0(Arrays.copyOf(strArr2, strArr2.length));
        }
        String string4 = bundle.getString("expired_scopes");
        if (string4 == null || string4.length() <= 0) {
            arrayListD02 = null;
        } else {
            Object[] array4 = u.d0(string4, new String[]{","}, 0, 6).toArray(new String[0]);
            if (array4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr3 = (String[]) array4;
            arrayListD02 = K9.p.d0(Arrays.copyOf(strArr3, strArr3.length));
        }
        if (L.D(string)) {
            return null;
        }
        String string5 = bundle.getString("graph_domain");
        String string6 = bundle.getString("signed_request");
        if (string6 == null || string6.length() == 0) {
            throw new com.facebook.p("Authorization response does not contain the signed_request");
        }
        try {
            array = u.d0(string6, new String[]{"."}, 0, 6).toArray(new String[0]);
        } catch (UnsupportedEncodingException | JSONException unused) {
        }
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr4 = (String[]) array;
        if (strArr4.length == 2) {
            byte[] data = Base64.decode(strArr4[1], 0);
            Intrinsics.checkNotNullExpressionValue(data, "data");
            String string7 = new JSONObject(new String(data, AbstractC3930a.f34522a)).getString(TTVideoEngineInterface.PLAY_API_KEY_USERID);
            Intrinsics.checkNotNullExpressionValue(string7, "jsonObject.getString(\"user_id\")");
            return new C1135a(string, applicationId, string7, collectionD0, arrayListD0, arrayListD02, enumC2991g, dateO, new Date(), dateO2, string5);
        }
        throw new com.facebook.p("Failed to retrieve user_id from signed_request");
    }

    public static AdError h(int i7, String str) {
        return new AdError(i7, str, "com.google.ads.mediation.mintegral");
    }

    public static C2992h i(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("id_token");
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new C2992h(string, str);
        } catch (Exception e2) {
            throw new com.facebook.p(e2.getMessage(), e2);
        }
    }

    public static AdError j(int i7, String str) {
        return new AdError(i7, str, MBConfiguration.LOG_TAG);
    }

    public static final String k(P p7) {
        StringBuilder sb2 = new StringBuilder();
        l("type: " + p7, sb2);
        l("hashCode: " + p7.hashCode(), sb2);
        l("javaClass: " + p7.getClass().getCanonicalName(), sb2);
        for (InterfaceC3817l interfaceC3817lD = p7.d(); interfaceC3817lD != null; interfaceC3817lD = interfaceC3817lD.d()) {
            l("fqName: " + Ka.f.f4909a.w(interfaceC3817lD), sb2);
            l("javaClass: " + interfaceC3817lD.getClass().getCanonicalName(), sb2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void l(String str, StringBuilder sb2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        sb2.append(str);
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
    }

    public static final C3821p m(f0 f0Var) {
        Intrinsics.checkNotNullParameter(Va.k.f8018h, "<this>");
        switch (f0Var == null ? -1 : x.f8055b[f0Var.ordinal()]) {
            case 1:
                C3821p INTERNAL = AbstractC3822q.f34020d;
                Intrinsics.checkNotNullExpressionValue(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C3821p PRIVATE = AbstractC3822q.f34017a;
                Intrinsics.checkNotNullExpressionValue(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C3821p PRIVATE_TO_THIS = AbstractC3822q.f34018b;
                Intrinsics.checkNotNullExpressionValue(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C3821p PROTECTED = AbstractC3822q.f34019c;
                Intrinsics.checkNotNullExpressionValue(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C3821p PUBLIC = AbstractC3822q.f34021e;
                Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C3821p LOCAL = AbstractC3822q.f34022f;
                Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C3821p PRIVATE2 = AbstractC3822q.f34017a;
                Intrinsics.checkNotNullExpressionValue(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final C4226b n(C4227c c4227c, Ia.b classId, Ha.f jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(c4227c, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        V6.c cVarD = c4227c.d(classId, jvmMetadataVersion);
        if (cVarD != null) {
            return (C4226b) cVarD.f7952b;
        }
        return null;
    }

    public static Ia.b o(String string, boolean z3) {
        String strA0;
        Intrinsics.checkNotNullParameter(string, "string");
        int iO = u.O(string, '`', 0, false, 6);
        if (iO == -1) {
            iO = string.length();
        }
        int iT = u.T(string, "/", iO, 4);
        String str = "";
        if (iT == -1) {
            strA0 = u.a0(string, "`", "");
        } else {
            String strSubstring = string.substring(0, iT);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strZ = u.Z(strSubstring, '/', '.');
            String strSubstring2 = string.substring(iT + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strA0 = u.a0(strSubstring2, "`", "");
            str = strZ;
        }
        return new Ia.b(new Ia.c(str), new Ia.c(strA0), z3);
    }

    public static int p(int i7, View view) {
        Context context = view.getContext();
        TypedValue typedValueZ = AbstractC3777b.z(view.getContext(), i7, view.getClass().getCanonicalName());
        int i9 = typedValueZ.resourceId;
        return i9 != 0 ? C.h.getColor(context, i9) : typedValueZ.data;
    }

    public static int q(Context context, int i7, int i9) {
        Integer numValueOf;
        TypedValue typedValueV = AbstractC3777b.v(context, i7);
        if (typedValueV != null) {
            int i10 = typedValueV.resourceId;
            numValueOf = Integer.valueOf(i10 != 0 ? C.h.getColor(context, i10) : typedValueV.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i9;
    }

    public static boolean r(int i7) {
        return i7 != 0 && E.a.e(i7) > 0.5d;
    }

    public static boolean s(P3.c cVar) {
        Exception e2;
        boolean zBooleanValue;
        try {
            TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes((int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get(null));
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
            method.setAccessible(true);
            zBooleanValue = ((Boolean) method.invoke(null, typedArrayObtainStyledAttributes)).booleanValue();
            try {
                method.setAccessible(false);
            } catch (Exception e10) {
                e2 = e10;
                e2.printStackTrace();
            }
        } catch (Exception e11) {
            e2 = e11;
            zBooleanValue = false;
        }
        return zBooleanValue;
    }

    public static int t(float f5, int i7, int i9) {
        return E.a.g(E.a.i(i9, Math.round(Color.alpha(i9) * f5)), i7);
    }

    public static void u(Fragment fragment, W9.q block) {
        LifecycleCoroutineScope lifecycleScope;
        C4545e c4545e = M.f35587a;
        r0 dispatcher = tb.r.f37683a;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        LifecycleOwner lifecycleOwnerS = com.bumptech.glide.c.s(fragment);
        if (lifecycleOwnerS == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerS)) == null) {
            return;
        }
        AbstractC4133C.w(lifecycleScope, dispatcher, null, new T3.i(fragment, null, block, null), 2).k(new A4.e(19));
    }

    public static void v(ViewModel viewModel, W9.q block) {
        Activity activityI = AbstractC4667b.i();
        Intrinsics.checkNotNullExpressionValue(activityI, "getTopActivity(...)");
        S3.g popup = new S3.g(activityI);
        C4545e c4545e = M.f35587a;
        r0 dispatcher = tb.r.f37683a;
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC4133C.w(ViewModelKt.getViewModelScope(viewModel), dispatcher, null, new T3.j(popup, block, null), 2).k(new T3.g(popup, 2));
    }

    public static void w(AbstractActivityC3295p abstractActivityC3295p, W9.q block) {
        S3.g popup = new S3.g(abstractActivityC3295p);
        C4545e c4545e = M.f35587a;
        r0 dispatcher = tb.r.f37683a;
        Intrinsics.checkNotNullParameter(abstractActivityC3295p, "<this>");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(abstractActivityC3295p), dispatcher, null, new T3.h(popup, block, null), 2).k(new T3.g(popup, 0));
    }

    public static void x(t8.f fVar, W9.q block) {
        Context context = fVar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        S3.g popup = new S3.g(context);
        C4545e c4545e = M.f35587a;
        r0 dispatcher = tb.r.f37683a;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(fVar), dispatcher, null, new T3.k(popup, block, null), 2).k(new T3.g(popup, 1));
    }

    public static final EnumC3808c y(EnumC0402z enumC0402z) {
        Intrinsics.checkNotNullParameter(Va.k.f8018h, "<this>");
        int i7 = enumC0402z == null ? -1 : x.f8054a[enumC0402z.ordinal()];
        EnumC3808c enumC3808c = EnumC3808c.f33990a;
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? enumC3808c : EnumC3808c.f33993d : EnumC3808c.f33992c : EnumC3808c.f33991b : enumC3808c;
    }

    public static C4405e z(R0.k kVar) {
        long j;
        byte[] bArr;
        kVar.getClass();
        A0.u uVar = new A0.u(16);
        if (O0.g.a(kVar, uVar).f6028a != 1380533830) {
            return null;
        }
        kVar.peekFully(uVar.f70c, 0, 4, false);
        uVar.y(0);
        int iD = uVar.d();
        if (iD != 1463899717) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("Unsupported RIFF format: ");
            sb2.append(iD);
            Log.e("WavHeaderReader", sb2.toString());
            return null;
        }
        O0.g gVarA = O0.g.a(kVar, uVar);
        while (true) {
            int i7 = gVarA.f6028a;
            j = gVarA.f6029b;
            if (i7 == 1718449184) {
                break;
            }
            kVar.c((int) j, false);
            gVarA = O0.g.a(kVar, uVar);
        }
        A0.b.g(j >= 16);
        kVar.peekFully(uVar.f70c, 0, 16, false);
        uVar.y(0);
        int i9 = uVar.i();
        int i10 = uVar.i();
        int iH = uVar.h();
        uVar.h();
        int i11 = uVar.i();
        int i12 = uVar.i();
        int i13 = ((int) j) - 16;
        if (i13 > 0) {
            byte[] bArr2 = new byte[i13];
            kVar.peekFully(bArr2, 0, i13, false);
            bArr = bArr2;
        } else {
            bArr = A0.A.f12f;
        }
        return new C4405e(i9, i10, iH, i11, i12, bArr);
    }
}
