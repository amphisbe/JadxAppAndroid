package d4;

import A0.u;
import J9.A;
import R0.D;
import R0.k;
import R0.r;
import Za.AbstractC0685y;
import Za.J;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.widget.EditText;
import b2.p;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.example.shortsky.modules.classify.ClassifyActivity;
import com.example.shortsky.modules.giftcard.GiftCardActivity;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.help.HelpCenterActivity;
import com.example.shortsky.modules.point.PointInfoActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.example.shortsky.modules.rewards.RewardActivity;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import e1.C3348c;
import e1.C3349d;
import e1.C3350e;
import ea.C3384b0;
import ea.G;
import ea.I;
import ea.K;
import ea.M;
import ea.O;
import ea.e0;
import ea.h0;
import h6.AbstractC3622t;
import h6.g0;
import ja.C3728p;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import k5.C3774h;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3819n;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import m.C3881f;
import m.C3890o;
import m.MenuC3888m;
import m.ViewOnKeyListenerC3882g;
import n.I0;
import n.InterfaceC3957c0;
import n.InterfaceC3979n0;
import n.k1;
import n2.i;
import na.C4051G;
import na.C4052H;
import na.C4053I;
import na.C4070h;
import org.json.JSONException;
import org.json.JSONObject;
import rb.InterfaceC4368e;
import u6.InterfaceC4503a;
import v6.j;
import v6.l;
import v6.n;
import v6.o;
import y0.C4646h;
import y0.H;

/* JADX INFO: renamed from: d4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3303a implements OnTitleBarListener, InterfaceC3819n, OnUserEarnedRewardListener, InterfaceC3979n0, k1, jb.b, PAGInterstitialAdInteractionListener, I0, InterfaceC3957c0, n2.h, org.chromium.net.c, q5.b, InterfaceC4368e, t6.b, InterfaceC4503a, SuccessContinuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31009b;

    public /* synthetic */ C3303a(int i7) {
        this.f31008a = i7;
    }

    public static String t(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // n2.h
    public void a(int i7) {
    }

    @Override // n2.h
    public n2.c b(n2.b bVar) {
        return null;
    }

    @Override // n.I0
    public void c(MenuC3888m menuC3888m, C3890o c3890o) {
        ViewOnKeyListenerC3882g viewOnKeyListenerC3882g = (ViewOnKeyListenerC3882g) this.f31009b;
        viewOnKeyListenerC3882g.f34333f.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC3882g.f34335h;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (menuC3888m == ((C3881f) arrayList.get(i7)).f34327b) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 == -1) {
            return;
        }
        int i9 = i7 + 1;
        viewOnKeyListenerC3882g.f34333f.postAtTime(new p(1, this, i9 < arrayList.size() ? (C3881f) arrayList.get(i9) : null, c3890o, menuC3888m), menuC3888m, SystemClock.uptimeMillis() + 200);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r8v12, types: [P9.j, W9.p] */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object collect(rb.InterfaceC4369f r8, N9.d r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.C3303a.collect(rb.f, N9.d):java.lang.Object");
    }

    @Override // n2.h
    public void d(n2.b bVar, Bitmap bitmap, Map map) {
        ((i) this.f31009b).c(bVar, bitmap, map, T8.a.k(bitmap));
    }

    @Override // u6.InterfaceC4503a
    public void f(n nVar) {
        this.f31009b = nVar;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // ka.InterfaceC3819n
    public Object g(C4052H c4052h, Object obj) {
        return h(c4052h, obj);
    }

    @Override // I9.a
    public Object get() {
        return this.f31009b;
    }

    @Override // org.chromium.net.c
    public FileChannel getChannel() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f31009b;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor);
    }

    @Override // ka.InterfaceC3819n
    public Object h(InterfaceC3827v descriptor, Object obj) {
        A data = (A) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        return new I((G) this.f31009b, descriptor);
    }

    @Override // n.InterfaceC3957c0
    public void i(int i7) {
    }

    @Override // jb.b
    public Iterable k(Object obj) {
        C3728p this$0 = (C3728p) this.f31009b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Collection collectionE = ((InterfaceC3811f) obj).l().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            InterfaceC3814i interfaceC3814iD = ((AbstractC0685y) it.next()).h0().d();
            InterfaceC3811f interfaceC3811fF = null;
            InterfaceC3814i interfaceC3814iA = interfaceC3814iD != null ? interfaceC3814iD.a() : null;
            InterfaceC3811f interfaceC3811f = interfaceC3814iA instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iA : null;
            if (interfaceC3811f != null && (interfaceC3811fF = this$0.f(interfaceC3811f)) == null) {
                interfaceC3811fF = interfaceC3811f;
            }
            if (interfaceC3811fF != null) {
                arrayList.add(interfaceC3811fF);
            }
        }
        return arrayList;
    }

    @Override // n.InterfaceC3957c0
    public void l(int i7) {
    }

    public void m(int i7, int i9, k kVar) throws H, EOFException, InterruptedIOException {
        C3348c c3348c;
        C3348c c3348c2;
        C3348c c3348c3;
        long j;
        int i10;
        int i11;
        int i12;
        C3349d c3349d = (C3349d) this.f31009b;
        SparseArray sparseArray = c3349d.f31379c;
        int i13 = 4;
        int i14 = 0;
        int i15 = 1;
        if (i7 != 161 && i7 != 163) {
            if (i7 == 165) {
                if (c3349d.f31357G != 2) {
                    return;
                }
                C3348c c3348c4 = (C3348c) sparseArray.get(c3349d.f31362M);
                if (c3349d.f31365P != 4 || !"V_VP9".equals(c3348c4.f31323b)) {
                    kVar.skipFully(i9);
                    return;
                }
                u uVar = c3349d.f31388n;
                uVar.v(i9);
                kVar.readFully(uVar.f70c, 0, i9, false);
                return;
            }
            if (i7 == 16877) {
                c3349d.e(i7);
                C3348c c3348c5 = c3349d.f31395u;
                int i16 = c3348c5.f31328g;
                if (i16 != 1685485123 && i16 != 1685480259) {
                    kVar.skipFully(i9);
                    return;
                }
                byte[] bArr = new byte[i9];
                c3348c5.f31310N = bArr;
                kVar.readFully(bArr, 0, i9, false);
                return;
            }
            if (i7 == 16981) {
                c3349d.e(i7);
                C3348c c3348c6 = c3349d.f31395u;
                byte[] bArr2 = new byte[i9];
                c3348c6.f31330i = bArr2;
                kVar.readFully(bArr2, 0, i9, false);
                return;
            }
            if (i7 == 18402) {
                byte[] bArr3 = new byte[i9];
                kVar.readFully(bArr3, 0, i9, false);
                c3349d.e(i7);
                c3349d.f31395u.j = new D(1, bArr3, 0, 0);
                return;
            }
            if (i7 == 21419) {
                u uVar2 = c3349d.f31385i;
                Arrays.fill(uVar2.f70c, (byte) 0);
                kVar.readFully(uVar2.f70c, 4 - i9, i9, false);
                uVar2.y(0);
                c3349d.f31397w = (int) uVar2.p();
                return;
            }
            if (i7 == 25506) {
                c3349d.e(i7);
                C3348c c3348c7 = c3349d.f31395u;
                byte[] bArr4 = new byte[i9];
                c3348c7.k = bArr4;
                kVar.readFully(bArr4, 0, i9, false);
                return;
            }
            if (i7 != 30322) {
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unexpected id: ");
                sb2.append(i7);
                throw H.a(sb2.toString(), null);
            }
            c3349d.e(i7);
            C3348c c3348c8 = c3349d.f31395u;
            byte[] bArr5 = new byte[i9];
            c3348c8.f31341v = bArr5;
            kVar.readFully(bArr5, 0, i9, false);
            return;
        }
        int i17 = c3349d.f31357G;
        u uVar3 = c3349d.f31383g;
        if (i17 == 0) {
            C3350e c3350e = c3349d.f31378b;
            c3349d.f31362M = (int) c3350e.c(kVar, false, true, 8);
            c3349d.f31363N = c3350e.f31404c;
            c3349d.f31358I = -9223372036854775807L;
            c3349d.f31357G = 1;
            uVar3.v(0);
        }
        C3348c c3348c9 = (C3348c) sparseArray.get(c3349d.f31362M);
        if (c3348c9 == null) {
            kVar.skipFully(i9 - c3349d.f31363N);
            c3349d.f31357G = 0;
            return;
        }
        c3348c9.f31320X.getClass();
        if (c3349d.f31357G == 1) {
            c3349d.h(kVar, 3);
            int i18 = (uVar3.f70c[2] & 6) >> 1;
            byte b8 = 255;
            if (i18 == 0) {
                c3349d.f31360K = 1;
                int[] iArr = c3349d.f31361L;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                c3349d.f31361L = iArr;
                iArr[0] = (i9 - c3349d.f31363N) - 3;
            } else {
                c3349d.h(kVar, 4);
                int i19 = (uVar3.f70c[3] & 255) + 1;
                c3349d.f31360K = i19;
                int[] iArr2 = c3349d.f31361L;
                if (iArr2 == null) {
                    iArr2 = new int[i19];
                } else if (iArr2.length < i19) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i19)];
                }
                c3349d.f31361L = iArr2;
                if (i18 == 2) {
                    int i20 = (i9 - c3349d.f31363N) - 4;
                    int i21 = c3349d.f31360K;
                    Arrays.fill(iArr2, 0, i21, i20 / i21);
                } else {
                    if (i18 != 1) {
                        if (i18 != 3) {
                            StringBuilder sb3 = new StringBuilder(36);
                            sb3.append("Unexpected lacing value: ");
                            sb3.append(i18);
                            throw H.a(sb3.toString(), null);
                        }
                        int i22 = 0;
                        int i23 = 0;
                        while (true) {
                            int i24 = c3349d.f31360K - i15;
                            if (i22 >= i24) {
                                c3348c2 = c3348c9;
                                c3349d.f31361L[i24] = ((i9 - c3349d.f31363N) - i13) - i23;
                                break;
                            }
                            c3349d.f31361L[i22] = i14;
                            int i25 = i13 + 1;
                            c3349d.h(kVar, i25);
                            if (uVar3.f70c[i13] == 0) {
                                throw H.a("No valid varint length mask found", null);
                            }
                            int i26 = i14;
                            while (true) {
                                if (i26 >= 8) {
                                    c3348c3 = c3348c9;
                                    j = 0;
                                    i13 = i25;
                                    break;
                                }
                                int i27 = i15 << (7 - i26);
                                if ((uVar3.f70c[i13] & i27) != 0) {
                                    int i28 = i25 + i26;
                                    c3349d.h(kVar, i28);
                                    C3348c c3348c10 = c3348c9;
                                    j = uVar3.f70c[i13] & b8 & (~i27);
                                    while (i25 < i28) {
                                        j = (j << 8) | ((long) (uVar3.f70c[i25] & 255));
                                        i25++;
                                        c3348c10 = c3348c10;
                                    }
                                    c3348c3 = c3348c10;
                                    if (i22 > 0) {
                                        j -= (1 << ((i26 * 7) + 6)) - 1;
                                    }
                                    i13 = i28;
                                } else {
                                    i26++;
                                    b8 = 255;
                                    i15 = 1;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int i29 = (int) j;
                            int[] iArr3 = c3349d.f31361L;
                            if (i22 != 0) {
                                i29 += iArr3[i22 - 1];
                            }
                            iArr3[i22] = i29;
                            i23 += i29;
                            i22++;
                            c3348c9 = c3348c3;
                            b8 = 255;
                            i14 = 0;
                            i15 = 1;
                        }
                        throw H.a("EBML lacing sample size out of range.", null);
                    }
                    int i30 = 0;
                    int i31 = 0;
                    while (true) {
                        i10 = c3349d.f31360K - 1;
                        if (i30 >= i10) {
                            break;
                        }
                        c3349d.f31361L[i30] = 0;
                        while (true) {
                            i11 = i13 + 1;
                            c3349d.h(kVar, i11);
                            int i32 = uVar3.f70c[i13] & 255;
                            int[] iArr4 = c3349d.f31361L;
                            i12 = iArr4[i30] + i32;
                            iArr4[i30] = i12;
                            if (i32 != 255) {
                                break;
                            } else {
                                i13 = i11;
                            }
                        }
                        i31 += i12;
                        i30++;
                        i13 = i11;
                    }
                    c3349d.f31361L[i10] = ((i9 - c3349d.f31363N) - i13) - i31;
                }
            }
            c3348c2 = c3348c9;
            byte[] bArr6 = uVar3.f70c;
            c3349d.H = c3349d.j((bArr6[1] & 255) | (bArr6[0] << 8)) + c3349d.f31352B;
            c3348c = c3348c2;
            c3349d.f31364O = (c3348c.f31325d == 2 || (i7 == 163 && (uVar3.f70c[2] & ByteCompanionObject.MIN_VALUE) == 128)) ? 1 : 0;
            c3349d.f31357G = 2;
            c3349d.f31359J = 0;
        } else {
            c3348c = c3348c9;
        }
        if (i7 == 163) {
            while (true) {
                int i33 = c3349d.f31359J;
                if (i33 >= c3349d.f31360K) {
                    c3349d.f31357G = 0;
                    return;
                }
                c3349d.f(c3348c, ((long) ((c3349d.f31359J * c3348c.f31326e) / 1000)) + c3349d.H, c3349d.f31364O, c3349d.k(kVar, c3348c, c3349d.f31361L[i33]), 0);
                c3349d.f31359J++;
                c3348c = c3348c;
            }
        } else {
            C3348c c3348c11 = c3348c;
            while (true) {
                int i34 = c3349d.f31359J;
                if (i34 >= c3349d.f31360K) {
                    return;
                }
                int[] iArr5 = c3349d.f31361L;
                iArr5[i34] = c3349d.k(kVar, c3348c11, iArr5[i34]);
                c3349d.f31359J++;
            }
        }
    }

    @Override // ka.InterfaceC3819n
    public Object n(C4053I c4053i, Object obj) {
        return h(c4053i, obj);
    }

    @Override // ka.InterfaceC3819n
    public Object o(C4051G descriptor, Object obj) {
        A data = (A) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        int i7 = (descriptor.f35069t != null ? 1 : 0) + (descriptor.f35070u != null ? 1 : 0);
        boolean z3 = descriptor.f35057f;
        G g10 = (G) this.f31009b;
        if (z3) {
            if (i7 == 0) {
                return new K(g10, descriptor);
            }
            if (i7 == 1) {
                return new M(g10, descriptor);
            }
            if (i7 == 2) {
                return new O(g10, descriptor);
            }
        } else {
            if (i7 == 0) {
                return new C3384b0(g10, descriptor);
            }
            if (i7 == 1) {
                return new e0(g10, descriptor);
            }
            if (i7 == 2) {
                return new h0(g10, descriptor);
            }
        }
        throw new V9.a("Unsupported property: " + descriptor);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = ((C3774h) this.f31009b).f33901e;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = ((C3774h) this.f31009b).f33901e;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        C3774h c3774h = (C3774h) this.f31009b;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = c3774h.f33901e;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdOpened();
            c3774h.f33901e.reportAdImpression();
        }
    }

    @Override // t6.b
    public void onEvent(String str, Bundle bundle) {
        n nVar = (n) this.f31009b;
        if (nVar != null) {
            try {
                String str2 = "$A$:" + t(bundle, str);
                v6.p pVar = nVar.f38257a;
                pVar.getClass();
                pVar.f38274o.f38555a.a(new o(pVar, System.currentTimeMillis() - pVar.f38265d, str2, 0));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f31008a) {
            case 0:
                ((ClassifyActivity) this.f31009b).finish();
                break;
            case 11:
                ((GiftCardActivity) this.f31009b).finish();
                break;
            case 14:
                ((H5Activity) this.f31009b).finish();
                break;
            case 18:
                ((HelpCenterActivity) this.f31009b).finish();
                break;
            case 27:
                ((PointInfoActivity) this.f31009b).finish();
                break;
            case 28:
                ((PointTaskActivity) this.f31009b).finish();
                break;
            default:
                ((RewardActivity) this.f31009b).finish();
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        ((f9.e) this.f31009b).f31929c.onUserEarnedReward();
    }

    @Override // ka.InterfaceC3819n
    public Object p(C4070h c4070h, Object obj) {
        return h(c4070h, obj);
    }

    @Override // n.I0
    public void q(MenuC3888m menuC3888m, C3890o c3890o) {
        ((ViewOnKeyListenerC3882g) this.f31009b).f34333f.removeCallbacksAndMessages(menuC3888m);
    }

    public h6.h0 r() {
        Map mapE = ((AbstractC3622t) this.f31009b).e();
        g0 g0Var = new g0();
        h6.h0 h0Var = new h6.h0();
        if (!mapE.isEmpty()) {
            throw new IllegalArgumentException();
        }
        h0Var.f32740d = mapE;
        h0Var.f32720f = g0Var;
        return h0Var;
    }

    public void s(int i7, long j) throws H {
        C3349d c3349d = (C3349d) this.f31009b;
        c3349d.getClass();
        if (i7 == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingOrder ");
            sb2.append(j);
            sb2.append(" not supported");
            throw H.a(sb2.toString(), null);
        }
        if (i7 == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(55);
            sb3.append("ContentEncodingScope ");
            sb3.append(j);
            sb3.append(" not supported");
            throw H.a(sb3.toString(), null);
        }
        int i9 = 3;
        switch (i7) {
            case 131:
                c3349d.e(i7);
                c3349d.f31395u.f31325d = (int) j;
                return;
            case 136:
                c3349d.e(i7);
                c3349d.f31395u.f31318V = j == 1;
                return;
            case 155:
                c3349d.f31358I = c3349d.j(j);
                return;
            case 159:
                c3349d.e(i7);
                c3349d.f31395u.f31311O = (int) j;
                return;
            case 176:
                c3349d.e(i7);
                c3349d.f31395u.f31332m = (int) j;
                return;
            case 179:
                c3349d.a(i7);
                c3349d.f31353C.e(c3349d.j(j));
                return;
            case 186:
                c3349d.e(i7);
                c3349d.f31395u.f31333n = (int) j;
                return;
            case 215:
                c3349d.e(i7);
                c3349d.f31395u.f31324c = (int) j;
                return;
            case 231:
                c3349d.f31352B = c3349d.j(j);
                return;
            case 238:
                c3349d.f31365P = (int) j;
                return;
            case 241:
                if (c3349d.f31355E) {
                    return;
                }
                c3349d.a(i7);
                c3349d.f31354D.e(j);
                c3349d.f31355E = true;
                return;
            case 251:
                c3349d.f31366Q = true;
                return;
            case 16871:
                c3349d.e(i7);
                c3349d.f31395u.f31328g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(50);
                sb4.append("ContentCompAlgo ");
                sb4.append(j);
                sb4.append(" not supported");
                throw H.a(sb4.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb5 = new StringBuilder(53);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw H.a(sb5.toString(), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(50);
                sb6.append("EBMLReadVersion ");
                sb6.append(j);
                sb6.append(" not supported");
                throw H.a(sb6.toString(), null);
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(49);
                sb7.append("ContentEncAlgo ");
                sb7.append(j);
                sb7.append(" not supported");
                throw H.a(sb7.toString(), null);
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(56);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(j);
                sb8.append(" not supported");
                throw H.a(sb8.toString(), null);
            case 21420:
                c3349d.f31398x = j + c3349d.f31391q;
                return;
            case 21432:
                int i10 = (int) j;
                c3349d.e(i7);
                if (i10 == 0) {
                    c3349d.f31395u.f31342w = 0;
                    return;
                }
                if (i10 == 1) {
                    c3349d.f31395u.f31342w = 2;
                    return;
                } else if (i10 == 3) {
                    c3349d.f31395u.f31342w = 1;
                    return;
                } else {
                    if (i10 != 15) {
                        return;
                    }
                    c3349d.f31395u.f31342w = 3;
                    return;
                }
            case 21680:
                c3349d.e(i7);
                c3349d.f31395u.f31334o = (int) j;
                return;
            case 21682:
                c3349d.e(i7);
                c3349d.f31395u.f31336q = (int) j;
                return;
            case 21690:
                c3349d.e(i7);
                c3349d.f31395u.f31335p = (int) j;
                return;
            case 21930:
                c3349d.e(i7);
                c3349d.f31395u.f31317U = j == 1;
                return;
            case 21998:
                c3349d.e(i7);
                c3349d.f31395u.f31327f = (int) j;
                return;
            case 22186:
                c3349d.e(i7);
                c3349d.f31395u.f31314R = j;
                return;
            case 22203:
                c3349d.e(i7);
                c3349d.f31395u.f31315S = j;
                return;
            case 25188:
                c3349d.e(i7);
                c3349d.f31395u.f31312P = (int) j;
                return;
            case 30321:
                c3349d.e(i7);
                int i11 = (int) j;
                if (i11 == 0) {
                    c3349d.f31395u.f31337r = 0;
                    return;
                }
                if (i11 == 1) {
                    c3349d.f31395u.f31337r = 1;
                    return;
                } else if (i11 == 2) {
                    c3349d.f31395u.f31337r = 2;
                    return;
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    c3349d.f31395u.f31337r = 3;
                    return;
                }
            case 2352003:
                c3349d.e(i7);
                c3349d.f31395u.f31326e = (int) j;
                return;
            case 2807729:
                c3349d.f31392r = j;
                return;
            default:
                switch (i7) {
                    case 21945:
                        c3349d.e(i7);
                        int i12 = (int) j;
                        if (i12 == 1) {
                            c3349d.f31395u.f31298A = 2;
                            return;
                        } else {
                            if (i12 != 2) {
                                return;
                            }
                            c3349d.f31395u.f31298A = 1;
                            return;
                        }
                    case 21946:
                        c3349d.e(i7);
                        int i13 = (int) j;
                        if (i13 != 1) {
                            if (i13 == 16) {
                                i9 = 6;
                            } else if (i13 == 18) {
                                i9 = 7;
                            } else if (i13 != 6 && i13 != 7) {
                                i9 = -1;
                            }
                        }
                        if (i9 != -1) {
                            c3349d.f31395u.f31345z = i9;
                            return;
                        }
                        return;
                    case 21947:
                        c3349d.e(i7);
                        c3349d.f31395u.f31343x = true;
                        int iA = C4646h.a((int) j);
                        if (iA != -1) {
                            c3349d.f31395u.f31344y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        c3349d.e(i7);
                        c3349d.f31395u.f31299B = (int) j;
                        return;
                    case 21949:
                        c3349d.e(i7);
                        c3349d.f31395u.f31300C = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        if (((D6.c) obj) == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        j jVar = (j) this.f31009b;
        Task taskA = l.a(jVar.f38235e);
        l lVar = jVar.f38235e;
        return Tasks.whenAll((Task<?>[]) new Task[]{taskA, lVar.f38249m.I(lVar.f38243e.f38555a, null)});
    }

    public void u(int i7, long j, long j9) throws H {
        C3349d c3349d = (C3349d) this.f31009b;
        A0.b.h(c3349d.f31377a0);
        if (i7 == 160) {
            c3349d.f31366Q = false;
            return;
        }
        if (i7 != 174) {
            if (i7 == 187) {
                c3349d.f31355E = false;
                return;
            }
            if (i7 == 19899) {
                c3349d.f31397w = -1;
                c3349d.f31398x = -1L;
                return;
            }
            if (i7 == 20533) {
                c3349d.e(i7);
                c3349d.f31395u.f31329h = true;
                return;
            }
            if (i7 == 21968) {
                c3349d.e(i7);
                c3349d.f31395u.f31343x = true;
                return;
            }
            if (i7 == 408125543) {
                long j10 = c3349d.f31391q;
                if (j10 != -1 && j10 != j) {
                    throw H.a("Multiple Segment elements not supported", null);
                }
                c3349d.f31391q = j;
                c3349d.f31390p = j9;
                return;
            }
            if (i7 == 475249515) {
                c3349d.f31353C = new A0.o(0);
                c3349d.f31354D = new A0.o(0);
                return;
            } else {
                if (i7 == 524531317 && !c3349d.f31396v) {
                    if (c3349d.f31380d && c3349d.f31400z != -1) {
                        c3349d.f31399y = true;
                        return;
                    } else {
                        c3349d.f31377a0.h(new r(c3349d.f31394t));
                        c3349d.f31396v = true;
                        return;
                    }
                }
                return;
            }
        }
        C3348c c3348c = new C3348c();
        c3348c.f31332m = -1;
        c3348c.f31333n = -1;
        c3348c.f31334o = -1;
        c3348c.f31335p = -1;
        c3348c.f31336q = 0;
        c3348c.f31337r = -1;
        c3348c.f31338s = 0.0f;
        c3348c.f31339t = 0.0f;
        c3348c.f31340u = 0.0f;
        c3348c.f31341v = null;
        c3348c.f31342w = -1;
        c3348c.f31343x = false;
        c3348c.f31344y = -1;
        c3348c.f31345z = -1;
        c3348c.f31298A = -1;
        c3348c.f31299B = 1000;
        c3348c.f31300C = 200;
        c3348c.f31301D = -1.0f;
        c3348c.f31302E = -1.0f;
        c3348c.f31303F = -1.0f;
        c3348c.f31304G = -1.0f;
        c3348c.H = -1.0f;
        c3348c.f31305I = -1.0f;
        c3348c.f31306J = -1.0f;
        c3348c.f31307K = -1.0f;
        c3348c.f31308L = -1.0f;
        c3348c.f31309M = -1.0f;
        c3348c.f31311O = 1;
        c3348c.f31312P = -1;
        c3348c.f31313Q = 8000;
        c3348c.f31314R = 0L;
        c3348c.f31315S = 0L;
        c3348c.f31318V = true;
        c3348c.f31319W = "eng";
        c3349d.f31395u = c3348c;
    }

    public /* synthetic */ C3303a(Object obj, int i7) {
        this.f31008a = i7;
        this.f31009b = obj;
    }

    public C3303a(G container) {
        this.f31008a = 2;
        Intrinsics.checkNotNullParameter(container, "container");
        this.f31009b = container;
    }

    public C3303a(EditText editText) {
        this.f31008a = 21;
        this.f31009b = new J(editText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3303a(W9.p pVar) {
        this.f31008a = 23;
        this.f31009b = (P9.j) pVar;
    }

    public C3303a(j jVar, String str) {
        this.f31008a = 26;
        this.f31009b = jVar;
    }
}
