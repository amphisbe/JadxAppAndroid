package com.facebook.applinks;

import A0.A;
import A0.o;
import Aa.t;
import D2.s;
import E2.f;
import E4.D;
import H0.C0482c;
import H0.E;
import H0.G;
import H0.InterfaceC0484e;
import H0.z;
import I6.b;
import I6.d;
import J0.l;
import J9.n;
import K2.C0512c;
import K2.x;
import L.c;
import L6.e;
import R0.k;
import X6.C0638a;
import X6.C0639b;
import Za.AbstractC0685y;
import Za.B;
import Za.C0667f;
import Za.T;
import Za.e0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import bb.i;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.h;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.data.JinbiInfoData;
import com.facebook.appevents.g;
import com.facebook.p;
import com.facebook.v;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import h8.EnumC3630a;
import j8.InterfaceC3710a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import l8.InterfaceC3851a;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p8.InterfaceC4223a;
import r5.C4342a;
import y0.AbstractC4653o;
import ya.C4724a;
import ya.C4728e;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements N3.a, InterfaceC4223a, l, MaxAdListener, NewInterstitialListener, RewardVideoListener, P2.a, c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19555e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19559d;

    public a(int i7) {
        this.f19556a = i7;
        switch (i7) {
            case 22:
                this.f19558c = new ArrayDeque();
                this.f19559d = null;
                this.f19557b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            case 26:
                this.f19558c = new ArrayDeque();
                this.f19559d = null;
                this.f19557b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            default:
                this.f19558c = new ArrayDeque();
                this.f19559d = null;
                this.f19557b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
        }
    }

    public static String A(String str, HashMap map) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb2.append((String) entry.getKey());
        sb2.append("=");
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb2.append("&");
            sb2.append((String) entry2.getKey());
            sb2.append("=");
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String string = sb2.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return AbstractC3879d.n(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return AbstractC3879d.m(str, string);
    }

    private final void L(String str) {
    }

    private final void M(String str) {
    }

    private final void N(String str) {
    }

    public static void O(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    private final void Q() {
    }

    public static Bundle S(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, S((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i7 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i7 < jSONArray.length()) {
                            bundleArr[i7] = S(jSONArray.getJSONObject(i7));
                            i7++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new p("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i7 < jSONArray.length()) {
                            strArr[i7] = jSONArray.get(i7).toString();
                            i7++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void x(android.content.Context r7, java.lang.String r8, E4.C0412j r9) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.applinks.a.x(android.content.Context, java.lang.String, E4.j):void");
    }

    public static final URL y(a aVar) {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority((String) aVar.f19559d).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        C0639b c0639b = (C0639b) aVar.f19557b;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(c0639b.f8398a).appendPath("settings");
        C0638a c0638a = c0639b.f8401d;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", c0638a.f8394c).appendQueryParameter("display_version", c0638a.f8393b).build().toString());
    }

    public static a z(String str) {
        int i7 = 0;
        byte b8 = 0;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString("method").equals("applink") && string.equals("2")) {
                a aVar = new a(i7, (boolean) (b8 == true ? 1 : 0));
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                aVar.f19558c = jSONObject2;
                if (jSONObject2.has("ref")) {
                    ((JSONObject) aVar.f19558c).getString("ref");
                } else if (((JSONObject) aVar.f19558c).has("referer_data")) {
                    JSONObject jSONObject3 = ((JSONObject) aVar.f19558c).getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        jSONObject3.getString("fb_ref");
                    }
                }
                if (((JSONObject) aVar.f19558c).has("target_url")) {
                    Uri uri = Uri.parse(((JSONObject) aVar.f19558c).getString("target_url"));
                    aVar.f19557b = uri;
                    if (!Y4.a.b(a.class) && uri != null) {
                        try {
                            String queryParameter = uri.getQueryParameter("al_applink_data");
                            if (queryParameter != null) {
                                try {
                                    new JSONObject(queryParameter);
                                } catch (JSONException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            Y4.a.a(a.class, th);
                        }
                    }
                }
                if (((JSONObject) aVar.f19558c).has("extras")) {
                    JSONObject jSONObject4 = ((JSONObject) aVar.f19558c).getJSONObject("extras");
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            jSONObject5.getString("promo_code");
                        }
                    }
                }
                aVar.f19559d = S((JSONObject) aVar.f19558c);
                return aVar;
            }
        } catch (p unused2) {
            v vVar = v.f19952a;
        } catch (JSONException unused3) {
            v vVar2 = v.f19952a;
        }
        return null;
    }

    public Bitmap B(BitmapFactory.Options options) {
        switch (this.f19556a) {
            case 15:
                x xVar = (x) ((h) this.f19557b).f16624b;
                xVar.reset();
                return BitmapFactory.decodeStream(xVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((h) this.f19559d).e().getFileDescriptor(), null, options);
        }
    }

    public void C(C4342a c4342a, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f19558c;
        HashMap map2 = (HashMap) this.f19557b;
        e eVar = new e(byteArrayOutputStream, map2, map, (K6.a) this.f19559d);
        d dVar = (d) map2.get(C4342a.class);
        if (dVar == null) {
            throw new b(Z1.a.i(C4342a.class, "No encoder for "));
        }
        dVar.a(c4342a, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public A6.a D() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.applinks.a.D():A6.a");
    }

    public void E(FileOutputStream fileOutputStream) {
        boolean z3;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
            z3 = true;
        } catch (IOException unused) {
            z3 = false;
        }
        if (!z3) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e2) {
            Log.e("AtomicFile", "Failed to close file output stream", e2);
        }
        File file = (File) this.f19558c;
        if (file.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + file);
    }

    public void F(FileOutputStream fileOutputStream) {
        boolean z3;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
            z3 = true;
        } catch (IOException unused) {
            z3 = false;
        }
        if (!z3) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e2) {
            Log.e("AtomicFile", "Failed to close file output stream", e2);
        }
        O((File) this.f19558c, (File) this.f19557b);
    }

    public long G() {
        k kVar = (k) this.f19559d;
        if (kVar != null) {
            return kVar.f6869d;
        }
        return -1L;
    }

    public e0 H(C4724a c4724a) {
        e0 e0VarF;
        B b8 = c4724a.f39812f;
        return (b8 == null || (e0VarF = com.bumptech.glide.e.F(b8)) == null) ? (i) ((n) this.f19558c).getValue() : e0VarF;
    }

    public AbstractC0685y I(W typeParameter, C4724a typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Object objInvoke = ((Ya.e) this.f19559d).invoke(new T(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (AbstractC0685y) objInvoke;
    }

    public ImageHeaderParser$ImageType J() throws Throwable {
        x xVar;
        switch (this.f19556a) {
            case 15:
                x xVar2 = (x) ((h) this.f19557b).f16624b;
                xVar2.reset();
                return T8.a.n((f) this.f19558c, xVar2, (ArrayList) this.f19559d);
            default:
                h hVar = (h) this.f19559d;
                f fVar = (f) this.f19557b;
                ArrayList arrayList = (ArrayList) this.f19558c;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    B2.d dVar = (B2.d) arrayList.get(i7);
                    x xVar3 = null;
                    try {
                        xVar = new x(new FileInputStream(hVar.e().getFileDescriptor()), fVar);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = dVar.b(xVar);
                        try {
                            xVar.close();
                            break;
                        } catch (IOException unused) {
                        }
                        hVar.e();
                        if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.UNKNOWN) {
                            return imageHeaderParser$ImageTypeB;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        xVar3 = xVar;
                        if (xVar3 != null) {
                            try {
                                xVar3.close();
                                break;
                            } catch (IOException unused2) {
                            }
                        }
                        hVar.e();
                        throw th;
                    }
                    break;
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K(C0.j r21, android.net.Uri r22, java.util.Map r23, long r24, long r26, L0.K r28) throws L0.X {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.applinks.a.K(C0.j, android.net.Uri, java.util.Map, long, long, L0.K):void");
    }

    public FileOutputStream P() throws IOException {
        File file = (File) this.f19558c;
        File file2 = (File) this.f19559d;
        if (file2.exists()) {
            O(file2, (File) this.f19557b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + file);
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public L9.l R(Za.Z r19, java.util.List r20, ya.C4724a r21) {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.applinks.a.R(Za.Z, java.util.List, ya.a):L9.l");
    }

    @Override // L.c
    public boolean a(Object obj) {
        if (obj instanceof Y2.b) {
            ((Y2.b) obj).a().f8623a = true;
        }
        ((Y2.c) this.f19558c).e(obj);
        return ((L.e) this.f19559d).a(obj);
    }

    @Override // J0.l
    public MediaFormat b() {
        return ((MediaCodec) this.f19557b).getOutputFormat();
    }

    @Override // L.c
    public Object c() {
        Object objC = ((L.e) this.f19559d).c();
        if (objC == null) {
            objC = ((Y2.a) this.f19557b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objC.getClass());
            }
        }
        if (objC instanceof Y2.b) {
            ((Y2.b) objC).a().f8623a = false;
        }
        return objC;
    }

    @Override // J0.l
    public ByteBuffer d(int i7) {
        return A.f7a >= 21 ? ((MediaCodec) this.f19557b).getInputBuffer(i7) : ((ByteBuffer[]) this.f19558c)[i7];
    }

    @Override // J0.l
    public void e(Surface surface) {
        ((MediaCodec) this.f19557b).setOutputSurface(surface);
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    @Override // J0.l
    public void flush() {
        ((MediaCodec) this.f19557b).flush();
    }

    @Override // J0.l
    public void g(int i7, E0.b bVar, long j) {
        ((MediaCodec) this.f19557b).queueSecureInputBuffer(i7, 0, bVar.f2057i, j, 0);
    }

    @Override // J0.l
    public void h(Bundle bundle) {
        ((MediaCodec) this.f19557b).setParameters(bundle);
    }

    @Override // J0.l
    public void i(int i7, long j) {
        ((MediaCodec) this.f19557b).releaseOutputBuffer(i7, j);
    }

    @Override // J0.l
    public int j() {
        return ((MediaCodec) this.f19557b).dequeueInputBuffer(0L);
    }

    @Override // J0.l
    public int k(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = (MediaCodec) this.f19557b;
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && A.f7a < 21) {
                this.f19559d = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // P2.a
    public D2.B l(D2.B b8, B2.h hVar) {
        Drawable drawable = (Drawable) b8.get();
        if (drawable instanceof BitmapDrawable) {
            return ((o) this.f19558c).l(C0512c.a((E2.a) this.f19557b, ((BitmapDrawable) drawable).getBitmap()), hVar);
        }
        if (drawable instanceof O2.b) {
            return ((P2.d) this.f19559d).l(b8, hVar);
        }
        return null;
    }

    @Override // J0.l
    public void m(int i7, int i9, int i10, long j) {
        ((MediaCodec) this.f19557b).queueInputBuffer(i7, 0, i9, j, i10);
    }

    @Override // J0.l
    public void n(int i7, boolean z3) {
        ((MediaCodec) this.f19557b).releaseOutputBuffer(i7, z3);
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        JinbiInfoData jinbiInfoData = (JinbiInfoData) this.f19558c;
        t8.f fVar = (t8.f) this.f19557b;
        g.x(fVar, new D(jinbiInfoData, fVar, (W9.a) this.f19559d, null, 1));
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd ad) {
        switch (this.f19556a) {
            case 13:
                Intrinsics.checkNotNullParameter(ad, "ad");
                N3.a aVar = ((I3.a) this.f19559d).f3913c;
                if (aVar != null) {
                    aVar.w((AdInfoModel) this.f19558c);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                N3.a aVar2 = (N3.a) ((t) this.f19559d).f313d;
                if (aVar2 != null) {
                    aVar2.w((AdInfoModel) this.f19558c);
                }
                break;
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdClose(MBridgeIds ids, RewardInfo info) {
        switch (this.f19556a) {
            case 17:
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(info, "info");
                ((M3.a) this.f19557b).t((AdInfoModel) this.f19558c);
                break;
            default:
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(info, "rewardInfo");
                ((J0.c) this.f19557b).t((AdInfoModel) this.f19558c);
                break;
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdCloseWithNIReward(MBridgeIds ids, RewardInfo info) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd ad, MaxError error) {
        switch (this.f19556a) {
            case 13:
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(error, "error");
                I3.a aVar = (I3.a) this.f19559d;
                N3.a aVar2 = aVar.f3913c;
                if (aVar2 != null) {
                    StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
                    AdInfoModel adInfoModel = (AdInfoModel) this.f19558c;
                    sbP.append(adInfoModel);
                    aVar2.q(adInfoModel, sbP.toString());
                }
                aVar.f3914d = null;
                aVar.f3912b = null;
                aVar.f3913c = null;
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(error, "error");
                t tVar = (t) this.f19559d;
                tVar.f314e = null;
                tVar.f310a = false;
                tVar.f311b = false;
                N3.a aVar3 = (N3.a) tVar.f313d;
                if (aVar3 != null) {
                    String message = error.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                    aVar3.q((AdInfoModel) this.f19558c, message);
                }
                tVar.f313d = null;
                break;
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd ad) {
        switch (this.f19556a) {
            case 13:
                Intrinsics.checkNotNullParameter(ad, "ad");
                N3.a aVar = ((I3.a) this.f19559d).f3913c;
                if (aVar != null) {
                    aVar.f((AdInfoModel) this.f19558c);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                N3.a aVar2 = (N3.a) ((t) this.f19559d).f313d;
                if (aVar2 != null) {
                    aVar2.f((AdInfoModel) this.f19558c);
                }
                break;
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd ad) {
        switch (this.f19556a) {
            case 13:
                Intrinsics.checkNotNullParameter(ad, "ad");
                I3.a aVar = (I3.a) this.f19559d;
                N3.a aVar2 = aVar.f3913c;
                if (aVar2 != null) {
                    aVar2.t((AdInfoModel) this.f19558c);
                }
                aVar.f3914d = null;
                aVar.f3912b = null;
                aVar.f3913c = null;
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                t tVar = (t) this.f19559d;
                tVar.f314e = null;
                tVar.f310a = false;
                tVar.f311b = false;
                N3.a aVar3 = (N3.a) tVar.f313d;
                if (aVar3 != null) {
                    aVar3.t((AdInfoModel) this.f19558c);
                }
                tVar.f313d = null;
                break;
        }
    }

    @Override // p8.InterfaceC4223a
    public void onAdLoadFailed(String str, EnumC3630a kwaiError) {
        switch (this.f19556a) {
            case 9:
                Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
                StringBuilder sbP = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
                AdInfoModel adInfoModel = (AdInfoModel) this.f19557b;
                sbP.append(adInfoModel);
                y2.g.a("kwai", sbP.toString());
                M3.a aVar = (M3.a) this.f19558c;
                String str2 = kwaiError.f32820b;
                StringBuilder sb2 = new StringBuilder("code=");
                AbstractC4653o.c(kwaiError.f32819a, " msg=", str2, " - ", sb2);
                sb2.append(adInfoModel);
                aVar.q(adInfoModel, sb2.toString());
                break;
            case 10:
                Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
                StringBuilder sbP2 = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
                AdInfoModel adInfoModel2 = (AdInfoModel) this.f19557b;
                sbP2.append(adInfoModel2);
                y2.g.a("kwai", sbP2.toString());
                M3.a aVar2 = (M3.a) this.f19558c;
                String str3 = kwaiError.f32820b;
                StringBuilder sb3 = new StringBuilder("code=");
                AbstractC4653o.c(kwaiError.f32819a, " msg=", str3, " - ", sb3);
                sb3.append(adInfoModel2);
                aVar2.q(adInfoModel2, sb3.toString());
                break;
            default:
                Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
                StringBuilder sbP3 = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
                AdInfoModel adInfoModel3 = (AdInfoModel) this.f19557b;
                sbP3.append(adInfoModel3);
                y2.g.a("kwai", sbP3.toString());
                J0.c cVar = (J0.c) this.f19558c;
                String str4 = kwaiError.f32820b;
                StringBuilder sb4 = new StringBuilder("code=");
                AbstractC4653o.c(kwaiError.f32819a, " msg=", str4, " - ", sb4);
                sb4.append(adInfoModel3);
                cVar.q(adInfoModel3, sb4.toString());
                break;
        }
    }

    @Override // p8.InterfaceC4223a
    public void onAdLoadStart(String str) {
        int i7 = this.f19556a;
    }

    @Override // p8.InterfaceC4223a
    public void onAdLoadSuccess(String str, Object obj) {
        switch (this.f19556a) {
            case 9:
                InterfaceC3710a kwaiInterstitialAd = (InterfaceC3710a) obj;
                Intrinsics.checkNotNullParameter(kwaiInterstitialAd, "kwaiInterstitialAd");
                Activity activity = (Activity) this.f19559d;
                if (activity.isFinishing() || activity.isDestroyed() || !kwaiInterstitialAd.isReady()) {
                    ((M3.a) this.f19558c).q((AdInfoModel) this.f19557b, "not ready");
                } else {
                    kwaiInterstitialAd.show(activity);
                }
                break;
            case 10:
                InterfaceC3710a kwaiInterstitialAd2 = (InterfaceC3710a) obj;
                Intrinsics.checkNotNullParameter(kwaiInterstitialAd2, "kwaiInterstitialAd");
                I3.a aVar = (I3.a) this.f19559d;
                aVar.f3914d = kwaiInterstitialAd2;
                AdInfoModel adInfoModel = (AdInfoModel) this.f19557b;
                aVar.f3912b = adInfoModel;
                boolean z3 = M3.b.f5630a;
                M3.b.e(adInfoModel.getPosition(), aVar);
                break;
            default:
                InterfaceC3851a kwaiRewardAd = (InterfaceC3851a) obj;
                Intrinsics.checkNotNullParameter(kwaiRewardAd, "kwaiRewardAd");
                Activity activity2 = (Activity) this.f19559d;
                if (activity2.isFinishing() || activity2.isDestroyed() || !kwaiRewardAd.isReady()) {
                    ((J0.c) this.f19558c).q((AdInfoModel) this.f19557b, "not ready");
                } else {
                    kwaiRewardAd.show(activity2);
                }
                break;
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd ad) {
        int i7 = this.f19556a;
        Intrinsics.checkNotNullParameter(ad, "ad");
        switch (i7) {
            case 13:
                M3.a aVar = (M3.a) this.f19557b;
                AdInfoModel adInfoModel = (AdInfoModel) this.f19558c;
                aVar.v(adInfoModel);
                I3.a aVar2 = (I3.a) this.f19559d;
                aVar2.f3912b = adInfoModel;
                boolean z3 = M3.b.f5630a;
                M3.b.e(adInfoModel.getPosition(), aVar2);
                break;
            default:
                ((N6.e) this.f19557b).v((AdInfoModel) this.f19558c);
                ((t) this.f19559d).f310a = false;
                break;
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdShow(MBridgeIds ids) {
        switch (this.f19556a) {
            case 17:
                Intrinsics.checkNotNullParameter(ids, "ids");
                ((M3.a) this.f19557b).f((AdInfoModel) this.f19558c);
                break;
            default:
                Intrinsics.checkNotNullParameter(ids, "ids");
                ((J0.c) this.f19557b).f((AdInfoModel) this.f19558c);
                break;
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onEndcardShow(MBridgeIds ids) {
        switch (this.f19556a) {
            case 17:
                Intrinsics.checkNotNullParameter(ids, "ids");
                break;
            default:
                Intrinsics.checkNotNullParameter(ids, "ids");
                break;
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onLoadCampaignSuccess(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onLoadSuccess(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadFail(MBridgeIds ids, String errorMsg) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((M3.a) this.f19557b).q((AdInfoModel) this.f19558c, errorMsg);
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadSuccess(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ((M3.a) this.f19557b).v((AdInfoModel) this.f19558c);
        ((MBNewInterstitialHandler) this.f19559d).show();
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onShowFail(MBridgeIds ids, String errorMsg) {
        switch (this.f19556a) {
            case 17:
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                ((M3.a) this.f19557b).q((AdInfoModel) this.f19558c, errorMsg);
                break;
            default:
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                ((J0.c) this.f19557b).q((AdInfoModel) this.f19558c, errorMsg);
                break;
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onVideoAdClicked(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ((J0.c) this.f19557b).w((AdInfoModel) this.f19558c);
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onVideoComplete(MBridgeIds ids) {
        switch (this.f19556a) {
            case 17:
                Intrinsics.checkNotNullParameter(ids, "ids");
                ((M3.a) this.f19557b).r((AdInfoModel) this.f19558c);
                break;
            default:
                Intrinsics.checkNotNullParameter(ids, "ids");
                ((J0.c) this.f19557b).r((AdInfoModel) this.f19558c);
                break;
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onVideoLoadFail(MBridgeIds ids, String errorMsg) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((J0.c) this.f19557b).q((AdInfoModel) this.f19558c, errorMsg);
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onVideoLoadSuccess(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ((J0.c) this.f19557b).v((AdInfoModel) this.f19558c);
        ((MBRewardVideoHandler) this.f19559d).show();
    }

    @Override // J0.l
    public void p(P0.g gVar, Handler handler) {
        ((MediaCodec) this.f19557b).setOnFrameRenderedListener(new J0.a(this, gVar, 1), handler);
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        com.bumptech.glide.d.k0(adInfoModel, str);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // J0.l
    public void release() {
        this.f19558c = null;
        this.f19559d = null;
        ((MediaCodec) this.f19557b).release();
    }

    @Override // J0.l
    public ByteBuffer s(int i7) {
        return A.f7a >= 21 ? ((MediaCodec) this.f19557b).getOutputBuffer(i7) : ((ByteBuffer[]) this.f19559d)[i7];
    }

    @Override // J0.l
    public void setVideoScalingMode(int i7) {
        ((MediaCodec) this.f19557b).setVideoScalingMode(i7);
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    public void u() {
        switch (this.f19556a) {
            case 5:
                D7.a aVar = (D7.a) ((ArrayDeque) this.f19558c).poll();
                this.f19559d = aVar;
                if (aVar != null) {
                    aVar.executeOnExecutor((ThreadPoolExecutor) this.f19557b, new Object[0]);
                }
                break;
            case 22:
                N7.a aVar2 = (N7.a) ((ArrayDeque) this.f19558c).poll();
                this.f19559d = aVar2;
                if (aVar2 != null) {
                    aVar2.executeOnExecutor((ThreadPoolExecutor) this.f19557b, new Object[0]);
                }
                break;
            default:
                X7.a aVar3 = (X7.a) ((ArrayDeque) this.f19558c).poll();
                this.f19559d = aVar3;
                if (aVar3 != null) {
                    aVar3.executeOnExecutor((ThreadPoolExecutor) this.f19557b, new Object[0]);
                }
                break;
        }
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }

    public /* synthetic */ a(int i7, Object obj, Object obj2, Object obj3) {
        this.f19556a = i7;
        this.f19557b = obj;
        this.f19558c = obj2;
        this.f19559d = obj3;
    }

    public /* synthetic */ a(int i7, boolean z3) {
        this.f19556a = i7;
    }

    public a(C0639b appInfo, N9.i blockingDispatcher) {
        this.f19556a = 28;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter("firebase-settings.crashlytics.com", "baseUrl");
        this.f19557b = appInfo;
        this.f19558c = blockingDispatcher;
        this.f19559d = "firebase-settings.crashlytics.com";
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdClicked(MBridgeIds ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ((M3.a) this.f19557b).w((AdInfoModel) this.f19558c);
    }

    public a(C4728e projectionComputer) {
        this.f19556a = 29;
        C0667f options = new C0667f();
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f19557b = options;
        Ya.l lVar = new Ya.l("Type parameter upper bound erasure results");
        this.f19558c = C8.a.l(new Ka.g(this, 12));
        Ya.e eVarB = lVar.b(new Aa.b(this, 13));
        Intrinsics.checkNotNullExpressionValue(eVarB, "createMemoizedFunction(...)");
        this.f19559d = eVarB;
    }

    public a(f fVar, InputStream inputStream, ArrayList arrayList) {
        this.f19556a = 15;
        X2.g.c(fVar, "Argument must not be null");
        this.f19558c = fVar;
        X2.g.c(arrayList, "Argument must not be null");
        this.f19559d = arrayList;
        this.f19557b = new h(inputStream, fVar);
    }

    public a(String str, HashMap map) {
        this.f19556a = 1;
        this.f19557b = str;
        this.f19558c = map;
        this.f19559d = new HashMap();
    }

    public a(T5.b bVar, View view) {
        Object dVar;
        this.f19556a = 25;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            dVar = new T5.f();
        } else {
            dVar = i7 >= 33 ? new T5.d() : null;
        }
        this.f19557b = dVar;
        this.f19558c = bVar;
        this.f19559d = view;
    }

    public a(R0.l lVar) {
        this.f19556a = 20;
        this.f19557b = lVar;
    }

    public a(File file) {
        this.f19556a = 19;
        this.f19557b = file;
        this.f19558c = new File(file.getPath() + ".new");
        this.f19559d = new File(file.getPath() + ".bak");
    }

    public a(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, f fVar) {
        this.f19556a = 16;
        X2.g.c(fVar, "Argument must not be null");
        this.f19557b = fVar;
        X2.g.c(arrayList, "Argument must not be null");
        this.f19558c = arrayList;
        this.f19559d = new h(parcelFileDescriptor);
    }

    public a(MediaCodec mediaCodec) {
        this.f19556a = 12;
        this.f19557b = mediaCodec;
        if (A.f7a < 21) {
            this.f19558c = mediaCodec.getInputBuffers();
            this.f19559d = mediaCodec.getOutputBuffers();
        }
    }

    public a(L.e eVar, Y2.a aVar, Y2.c cVar) {
        this.f19556a = 27;
        this.f19559d = eVar;
        this.f19557b = aVar;
        this.f19558c = cVar;
    }

    public a(InterfaceC0484e[] interfaceC0484eArr) {
        this.f19556a = 7;
        E e2 = new E();
        G g10 = new G();
        g10.f3577c = 1.0f;
        g10.f3578d = 1.0f;
        C0482c c0482c = C0482c.f3599e;
        g10.f3579e = c0482c;
        g10.f3580f = c0482c;
        g10.f3581g = c0482c;
        g10.f3582h = c0482c;
        ByteBuffer byteBuffer = InterfaceC0484e.f3604a;
        g10.k = byteBuffer;
        g10.f3584l = byteBuffer.asShortBuffer();
        g10.f3585m = byteBuffer;
        g10.f3576b = -1;
        InterfaceC0484e[] interfaceC0484eArr2 = new InterfaceC0484e[interfaceC0484eArr.length + 2];
        this.f19557b = interfaceC0484eArr2;
        System.arraycopy(interfaceC0484eArr, 0, interfaceC0484eArr2, 0, interfaceC0484eArr.length);
        this.f19558c = e2;
        this.f19559d = g10;
        interfaceC0484eArr2[interfaceC0484eArr.length] = e2;
        interfaceC0484eArr2[interfaceC0484eArr.length + 1] = g10;
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String adUnitId, MaxError error) {
        switch (this.f19556a) {
            case 13:
                Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
                Intrinsics.checkNotNullParameter(error, "error");
                M3.a aVar = (M3.a) this.f19557b;
                StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
                AdInfoModel adInfoModel = (AdInfoModel) this.f19558c;
                sbP.append(adInfoModel);
                aVar.q(adInfoModel, sbP.toString());
                break;
            default:
                Intrinsics.checkNotNullParameter(adUnitId, "ad");
                Intrinsics.checkNotNullParameter(error, "error");
                t tVar = (t) this.f19559d;
                tVar.f314e = null;
                tVar.f310a = false;
                tVar.f311b = false;
                N6.e eVar = (N6.e) this.f19557b;
                String message = error.getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                eVar.q((AdInfoModel) this.f19558c, message);
                break;
        }
    }

    public a(D2.o oVar, T2.f fVar, s sVar) {
        this.f19556a = 4;
        this.f19559d = oVar;
        this.f19558c = fVar;
        this.f19557b = sVar;
    }

    public a(H0.A a3) {
        this.f19556a = 8;
        this.f19559d = a3;
        this.f19557b = new Handler();
        this.f19558c = new z(this);
    }
}
