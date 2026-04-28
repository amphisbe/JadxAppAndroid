package J4;

import Eb.X;
import F4.n;
import F4.o;
import K9.F;
import K9.q;
import K9.t;
import K9.w;
import M.AbstractC0561e0;
import M.C0559d0;
import M.InterfaceC0572k;
import Pb.A;
import Pb.C0606n;
import Pb.d0;
import X6.C0655s;
import Za.B;
import Za.C0667f;
import Za.Q;
import Za.S;
import Za.a0;
import a5.AbstractC0702b;
import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import ba.InterfaceC0999d;
import ba.InterfaceC1002g;
import ba.z;
import com.adjust.sdk.AdjustAttribution;
import com.example.shortsky.Config;
import com.example.shortsky.model.AdjInfoModel;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import ea.B0;
import ea.o0;
import ea.r;
import fa.InterfaceC3487g;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.InterfaceC3811f;
import ka.W;
import ka.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import mb.u;
import ob.AbstractC4133C;
import ta.p;
import xa.C4610E;
import y2.AbstractC4670e;
import ya.C4724a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AdjustAttribution f4381a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f4382b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f4383c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f4384d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f4385e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Field f4386f;

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final Q b(InterfaceC3811f from, InterfaceC3811f to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        from.g().size();
        to.g().size();
        C0667f c0667f = S.f8956b;
        List listG = from.g();
        Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
        List list = listG;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((W) it.next()).l());
        }
        List listG2 = to.g();
        Intrinsics.checkNotNullExpressionValue(listG2, "getDeclaredTypeParameters(...)");
        List list2 = listG2;
        ArrayList arrayList2 = new ArrayList(q.k0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            B bF = ((W) it2.next()).f();
            Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
            arrayList2.add(com.bumptech.glide.e.c(bF));
        }
        return C0667f.f(c0667f, F.H(t.i1(arrayList, arrayList2)));
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        int iIndexOfKey;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0559d0.f5510d;
        C0559d0 c0559d0 = (C0559d0) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c0559d0 == null) {
            c0559d0 = new C0559d0();
            c0559d0.f5511a = null;
            c0559d0.f5512b = null;
            c0559d0.f5513c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0559d0);
        }
        WeakReference weakReference2 = c0559d0.f5513c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c0559d0.f5513c = new WeakReference(keyEvent);
        if (c0559d0.f5512b == null) {
            c0559d0.f5512b = new SparseArray();
        }
        SparseArray sparseArray = c0559d0.f5512b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 != null && view2.isAttachedToWindow()) {
            C0559d0.b(view2, keyEvent);
        }
        return true;
    }

    public static boolean d(InterfaceC0572k interfaceC0572k, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (interfaceC0572k == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return interfaceC0572k.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window = activity.getWindow();
            if (window.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!f4383c) {
                        try {
                            f4384d = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        f4383c = true;
                    }
                    Method method = f4384d;
                    if (method != null) {
                        try {
                            Object objInvoke = method.invoke(actionBar, keyEvent);
                            if (objInvoke != null) {
                                zBooleanValue = ((Boolean) objInvoke).booleanValue();
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                    if (zBooleanValue) {
                        return true;
                    }
                }
            }
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (AbstractC0561e0.c(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && AbstractC0561e0.c(view, keyEvent)) || interfaceC0572k.superDispatchKeyEvent(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!f4385e) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f4386f = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            f4385e = true;
        }
        Field field = f4386f;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
                onKeyListener = null;
            }
        } else {
            onKeyListener = null;
        }
        if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window2 = dialog.getWindow();
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (AbstractC0561e0.c(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
    }

    public static int e(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i7 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < 6; i9++) {
            int iCeil = (int) Math.ceil(fArr[i9]);
            iArr[i9] = iCeil;
            if (i7 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i7 = iCeil;
            }
            if (i7 == iCeil) {
                bArr[i9] = (byte) (bArr[i9] + 1);
            }
        }
        return i7;
    }

    public static final void f(Ab.g gVar, Db.d encoder, Object value) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        gVar.getClass();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.a().getClass();
        InterfaceC0999d baseClass = gVar.f331a;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(value, "<this>");
        Intrinsics.checkNotNullParameter(baseClass, "kclass");
        if (com.bumptech.glide.d.z(baseClass).isInstance(value)) {
            TypeIntrinsics.isFunctionOfArity(null, 1);
        }
        InterfaceC0999d subClass = Reflection.getOrCreateKotlinClass(value.getClass());
        Intrinsics.checkNotNullParameter(subClass, "subClass");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String simpleName = subClass.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(subClass);
        }
        X.i(simpleName, baseClass);
        throw null;
    }

    public static Pb.B g(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listK = w.f4882a;
        Intrinsics.checkNotNullParameter(sSLSession, "<this>");
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (Intrinsics.areEqual(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : Intrinsics.areEqual(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        C0606n c0606nE = C0606n.f6604b.e(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if (Intrinsics.areEqual("NONE", protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        d0 d0VarX = Yb.d.X(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listK2 = peerCertificates != null ? Qb.c.k(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listK;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listK = Qb.c.k(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new Pb.B(d0VarX, c0606nE, listK, new A(listK2, 1));
    }

    public static ArrayList h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i7 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = w.f4882a;
        }
        ArrayList arrayListA0 = t.A0(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListA0) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i7) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            String str2 = runningAppProcessInfo.processName;
            Intrinsics.checkNotNullExpressionValue(str2, "runningAppProcessInfo.processName");
            arrayList2.add(new C0655s(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, Intrinsics.areEqual(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [J9.g, java.lang.Object] */
    public static final Field i(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        o0 o0VarC = B0.c(zVar);
        if (o0VarC != null) {
            return (Field) o0VarC.k.getValue();
        }
        return null;
    }

    public static final Method j(InterfaceC1002g interfaceC1002g) {
        InterfaceC3487g interfaceC3487gC;
        Intrinsics.checkNotNullParameter(interfaceC1002g, "<this>");
        r rVarA = B0.a(interfaceC1002g);
        Member memberB = (rVarA == null || (interfaceC3487gC = rVarA.c()) == null) ? null : interfaceC3487gC.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static void k(AdjustAttribution adjustAttribution, String str) {
        Intrinsics.checkNotNullParameter("handleTgData", "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        o data = new o();
        data.f2957a = null;
        data.f2958b = null;
        data.f2959c = null;
        String trackerToken = adjustAttribution.trackerToken;
        Intrinsics.checkNotNullExpressionValue(trackerToken, "trackerToken");
        String trackerName = adjustAttribution.trackerName;
        Intrinsics.checkNotNullExpressionValue(trackerName, "trackerName");
        String network = adjustAttribution.network;
        Intrinsics.checkNotNullExpressionValue(network, "network");
        String campaign = adjustAttribution.campaign;
        Intrinsics.checkNotNullExpressionValue(campaign, "campaign");
        String adgroup = adjustAttribution.adgroup;
        Intrinsics.checkNotNullExpressionValue(adgroup, "adgroup");
        String creative = adjustAttribution.creative;
        Intrinsics.checkNotNullExpressionValue(creative, "creative");
        String clickLabel = adjustAttribution.clickLabel;
        Intrinsics.checkNotNullExpressionValue(clickLabel, "clickLabel");
        String costType = adjustAttribution.costType;
        Intrinsics.checkNotNullExpressionValue(costType, "costType");
        String string = adjustAttribution.costAmount.toString();
        String costCurrency = adjustAttribution.costCurrency;
        Intrinsics.checkNotNullExpressionValue(costCurrency, "costCurrency");
        String fbInstallReferrer = adjustAttribution.fbInstallReferrer;
        Intrinsics.checkNotNullExpressionValue(fbInstallReferrer, "fbInstallReferrer");
        String jsonResponse = adjustAttribution.jsonResponse;
        Intrinsics.checkNotNullExpressionValue(jsonResponse, "jsonResponse");
        data.f2958b = AbstractC4670e.b().h(AdjInfoModel.class, new AdjInfoModel(trackerToken, trackerName, network, campaign, adgroup, creative, clickLabel, costType, string, costCurrency, fbInstallReferrer, jsonResponse));
        List listD0 = u.d0(str, new String[]{"_"}, 0, 6);
        if (listD0.size() > 1) {
            data.f2959c = (String) listD0.get(1);
            String network2 = adjustAttribution.network;
            Intrinsics.checkNotNullExpressionValue(network2, "network");
            if (!u.F(network2, "TikTok", true)) {
                Config.INSTANCE.setChannelId((String) listD0.get(1));
            }
        }
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new n(data, null), 3);
    }

    public static void l(String str) {
        Intrinsics.checkNotNullParameter("handleTz", "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        Config config = Config.INSTANCE;
        if (config.getSgLink() != null) {
            return;
        }
        List listD0 = u.d0(str, new String[]{"_"}, 0, 6);
        if (listD0.size() < 3) {
            return;
        }
        String str2 = (String) listD0.get(2);
        if (str2.length() > 0) {
            if (Intrinsics.areEqual(str2, "recommend")) {
                config.setSgLink(new F4.l(str2, null, null));
                return;
            }
            if (!Intrinsics.areEqual(str2, "playpage") || listD0.size() < 5) {
                return;
            }
            String str3 = (String) listD0.get(3);
            if (str3.length() == 0) {
                return;
            }
            String str4 = (String) listD0.get(4);
            if (str4.length() == 0) {
                str4 = "1";
            }
            config.setSgLink(new F4.l(str2, str3, str4));
        }
    }

    public static void m(char c5) {
        String hexString = Integer.toHexString(c5);
        throw new IllegalArgumentException("Illegal character: " + c5 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n(Pb.X r3, Pb.Q r4) {
        /*
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r3.f6531d
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5b
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5b
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5b
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5b
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5b
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5b
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L39
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5b
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5b
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5b
            switch(r0) {
                case 300: goto L5b;
                case 301: goto L5b;
                case 302: goto L39;
                default: goto L38;
            }
        L38:
            return r2
        L39:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = Pb.X.f(r3, r0)
            if (r0 != 0) goto L5b
            Pb.h r0 = r3.d()
            r1 = -1
            int r0 = r0.f6592c
            if (r0 != r1) goto L5b
            Pb.h r0 = r3.d()
            boolean r0 = r0.f6595f
            if (r0 != 0) goto L5b
            Pb.h r0 = r3.d()
            boolean r0 = r0.f6594e
            if (r0 != 0) goto L5b
            return r2
        L5b:
            Pb.h r3 = r3.d()
            boolean r3 = r3.f6591b
            if (r3 != 0) goto L6c
            Pb.h r3 = r4.a()
            boolean r3 = r3.f6591b
            if (r3 != 0) goto L6c
            r2 = 1
        L6c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.i.n(Pb.X, Pb.Q):boolean");
    }

    public static boolean o(char c5) {
        return c5 >= '0' && c5 <= '9';
    }

    public static boolean p(char c5) {
        return c5 >= 128 && c5 <= 255;
    }

    public static boolean q(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean r(char c5) {
        if (c5 == '\r' || c5 == '*' || c5 == '>' || c5 == ' ') {
            return true;
        }
        if (c5 < '0' || c5 > '9') {
            return c5 >= 'A' && c5 <= 'Z';
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x01e1, code lost:
    
        return 5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int s(java.lang.CharSequence r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.i.s(java.lang.CharSequence, int, int):int");
    }

    public static void t(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
        Intent intent = new Intent(context, (Class<?>) InviteFriendsActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public static void u(AdjustAttribution adjustAttribution) {
        try {
            if (f4382b) {
                return;
            }
            f4382b = true;
            String network = adjustAttribution.network;
            Intrinsics.checkNotNullExpressionValue(network, "network");
            if (u.F(network, "Mintegral", true)) {
                Intrinsics.checkNotNullParameter("parseAttribution Mintegral", "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                String str = adjustAttribution.campaign;
                if (str != null && str.length() != 0) {
                    AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new F4.m(adjustAttribution, null), 3);
                    return;
                }
                return;
            }
            String str2 = adjustAttribution.campaign;
            String network2 = adjustAttribution.network;
            Intrinsics.checkNotNullExpressionValue(network2, "network");
            if (u.F(network2, "Applovin", true)) {
                str2 = adjustAttribution.creative;
                Intrinsics.checkNotNull(str2);
                l(str2);
            }
            Intrinsics.checkNotNull(str2);
            k(adjustAttribution, str2);
        } catch (Exception e2) {
            String msg = "parseAttribution error " + e2.getMessage();
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            e2.printStackTrace();
        }
    }

    public static final boolean v(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return (Intrinsics.areEqual(method, "GET") || Intrinsics.areEqual(method, "HEAD")) ? false : true;
    }

    public static final J9.j w(String str, String str2) {
        return new J9.j(str, str2);
    }

    public static C4724a x(a0 a0Var, boolean z3, boolean z7, C4610E c4610e, int i7) {
        boolean z10 = (i7 & 1) != 0 ? false : z3;
        boolean z11 = (i7 & 2) != 0 ? false : z7;
        if ((i7 & 4) != 0) {
            c4610e = null;
        }
        Intrinsics.checkNotNullParameter(a0Var, "<this>");
        return new C4724a(a0Var, z11, z10, c4610e != null ? AbstractC0702b.A(c4610e) : null, 34);
    }

    public static final C3821p y(k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "<this>");
        if (k0Var == null) {
            p.a(4);
            throw null;
        }
        C3821p c3821pF = (C3821p) p.f37590d.get(k0Var);
        if (c3821pF == null) {
            c3821pF = AbstractC3822q.f(k0Var);
        }
        Intrinsics.checkNotNullExpressionValue(c3821pF, "toDescriptorVisibility(...)");
        return c3821pF;
    }
}
