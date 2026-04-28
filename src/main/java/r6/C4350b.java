package r6;

import C1.w;
import H2.q;
import H2.r;
import H2.y;
import K2.E;
import K9.F;
import L0.T;
import Q2.f;
import Q2.g;
import R0.B;
import R5.k;
import Yb.d;
import Za.J;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.view.View;
import c6.j;
import c7.m;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.modules.h5.H5Activity;
import com.facebook.C2986b;
import com.facebook.C3014k;
import com.facebook.InterfaceC2989e;
import com.facebook.internal.C3007n;
import com.facebook.v;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dc.AbstractC3330a;
import dc.C3340k;
import h1.InterfaceC3583h;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import n2.i;
import org.json.JSONArray;
import org.json.JSONObject;
import x0.C4584b;

/* JADX INFO: renamed from: r6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C4350b implements G1.c, r, E, T, f, Y2.c, m, InterfaceC2989e, InterfaceC3583h, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C4350b f36973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C4350b f36974b;

    public static J k(Context context, String[] strArr, String str, a2.f fVar) {
        String[] strArr2;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr3 = applicationInfo.splitSourceDirs;
        int i7 = 1;
        if (strArr3 == null || strArr3.length == 0) {
            strArr2 = new String[]{applicationInfo.sourceDir};
        } else {
            strArr2 = new String[strArr3.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr3, 0, strArr2, 1, strArr3.length);
        }
        int length = strArr2.length;
        ZipFile zipFile = null;
        int i9 = 0;
        while (i9 < length) {
            String str2 = strArr2[i9];
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), i7);
                    break;
                } catch (IOException unused) {
                    i10 = i11;
                }
            }
            if (zipFile != null) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (i12 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb2 = new StringBuilder("lib");
                            char c5 = File.separatorChar;
                            sb2.append(c5);
                            sb2.append(str3);
                            sb2.append(c5);
                            sb2.append(str);
                            String string = sb2.toString();
                            fVar.getClass();
                            a2.f.d("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                J j = new J(7, false);
                                j.f8936b = zipFile;
                                j.f8937c = entry;
                                return j;
                            }
                        }
                        i12 = i13;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i9++;
            i7 = 1;
        }
        return null;
    }

    public static void l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static RectF n(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f20326D || !(view instanceof j)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        j jVar = (j) view;
        int contentWidth = jVar.getContentWidth();
        int contentHeight = jVar.getContentHeight();
        int iD = (int) k.d(jVar.getContext(), 24);
        if (contentWidth < iD) {
            contentWidth = iD;
        }
        int right = (jVar.getRight() + jVar.getLeft()) / 2;
        int bottom = (jVar.getBottom() + jVar.getTop()) / 2;
        int i7 = contentWidth / 2;
        return new RectF(right - i7, bottom - (contentHeight / 2), i7 + right, (right / 2) + bottom);
    }

    public static C3340k o(String str) {
        int i7;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = AbstractC3330a.f31208a;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i9 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i9];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if ('A' <= cCharAt2 && cCharAt2 < '[') {
                    i7 = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                    i7 = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                    i7 = cCharAt2 + 4;
                } else if (cCharAt2 != '+' && cCharAt2 != '-') {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                            break;
                        }
                        i10++;
                    } else {
                        i7 = 63;
                    }
                } else {
                    i7 = 62;
                }
                int i14 = i7 | (i12 << 6);
                i11++;
                if (i11 % 4 == 0) {
                    bArrCopyOf[i13] = (byte) (i14 >> 16);
                    int i15 = i13 + 2;
                    bArrCopyOf[i13 + 1] = (byte) (i14 >> 8);
                    i13 += 3;
                    bArrCopyOf[i15] = (byte) i14;
                }
                i12 = i14;
                i10++;
            } else {
                int i16 = i11 % 4;
                if (i16 != 1) {
                    if (i16 == 2) {
                        bArrCopyOf[i13] = (byte) ((i12 << 12) >> 16);
                        i13 = 1 + i13;
                    } else if (i16 == 3) {
                        int i17 = i12 << 6;
                        int i18 = 1 + i13;
                        bArrCopyOf[i13] = (byte) (i17 >> 16);
                        i13 += 2;
                        bArrCopyOf[i18] = (byte) (i17 >> 8);
                    }
                    if (i13 != i9) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i13);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
                    }
                }
            }
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new C3340k(bArrCopyOf);
        }
        return null;
    }

    public static C3340k q(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i9 = i7 * 2;
            bArr[i7] = (byte) (ec.b.a(str.charAt(i9 + 1)) + (ec.b.a(str.charAt(i9)) << 4));
        }
        return new C3340k(bArr);
    }

    public static C3340k r(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        C3340k c3340k = new C3340k(bytes);
        c3340k.f31227c = str;
        return c3340k;
    }

    public static C3007n t() {
        return new C3007n(null, F.z(new J9.j(2, null), new J9.j(4, null), new J9.j(9, null), new J9.j(17, null), new J9.j(341, null)), F.z(new J9.j(102, null), new J9.j(190, null), new J9.j(412, null)), null, null, null);
    }

    public static C3340k v(byte[] bArr) {
        C3340k c3340k = C3340k.f31224d;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        P4.f.i(bArr.length, 0, length);
        return new C3340k(d.M(0, length, bArr));
    }

    public static void w(Context context, String url, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("url", url), new J9.j(CampaignEx.JSON_KEY_TITLE, title)}, 2);
        Intent intent = new Intent(context, (Class<?>) H5Activity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public static HashMap x(JSONObject jSONObject) {
        int iOptInt;
        HashSet hashSet;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        int length = jSONArrayOptJSONArray.length();
        if (length > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt(Module.ResponseKey.Code)) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = jSONArrayOptJSONArray2.length();
                        if (length2 > 0) {
                            int i10 = 0;
                            while (true) {
                                int i11 = i10 + 1;
                                int iOptInt2 = jSONArrayOptJSONArray2.optInt(i10);
                                if (iOptInt2 != 0) {
                                    hashSet.add(Integer.valueOf(iOptInt2));
                                }
                                if (i11 >= length2) {
                                    break;
                                }
                                i10 = i11;
                            }
                        }
                    }
                    map.put(Integer.valueOf(iOptInt), hashSet);
                }
                if (i9 >= length) {
                    break;
                }
                i7 = i9;
            }
        }
        return map;
    }

    @Override // n2.i
    public void a(int i7) {
    }

    @Override // n2.i
    public n2.c b(n2.b bVar) {
        return null;
    }

    @Override // n2.i
    public void c(n2.b bVar, Bitmap bitmap, Map map, int i7) {
    }

    @Override // c7.m
    public Object construct() {
        return new ConcurrentSkipListMap();
    }

    @Override // h1.InterfaceC3583h
    public B createSeekMap() {
        return new R0.r(-9223372036854775807L);
    }

    @Override // com.facebook.InterfaceC2989e
    public String d() {
        return "ig_refresh_token";
    }

    @Override // Y2.c
    public void e(Object obj) {
    }

    @Override // L0.T
    public int f(qc.c cVar, E0.f fVar, int i7) {
        fVar.f827b = 4;
        return -4;
    }

    @Override // Q2.f
    public void g(g gVar) {
    }

    @Override // h1.InterfaceC3583h
    public long h(R0.k kVar) {
        return -1L;
    }

    @Override // Q2.f
    public void i(g gVar) {
        gVar.onStart();
    }

    @Override // L0.T
    public boolean isReady() {
        return true;
    }

    @Override // G1.c
    public G1.d j(G1.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new H1.i((Context) configuration.f3228c, (String) configuration.f3229d, (w) configuration.f3230e, configuration.f3227b);
    }

    @Override // K2.E
    public void m(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // L0.T
    public void maybeThrowError() {
    }

    @Override // com.facebook.InterfaceC2989e
    public String p() {
        return "refresh_access_token";
    }

    @Override // H2.r
    public q q0(H2.w wVar) {
        return new y(wVar.a(H2.f.class, InputStream.class), 1);
    }

    public synchronized C3007n s() {
        C3007n c3007n;
        try {
            if (C3007n.f19698e == null) {
                C3007n.f19698e = t();
            }
            c3007n = C3007n.f19698e;
            if (c3007n == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            }
        } catch (Throwable th) {
            throw th;
        }
        return c3007n;
    }

    @Override // L0.T
    public int skipData(long j) {
        return 0;
    }

    @Override // h1.InterfaceC3583h
    public void startSeek(long j) {
    }

    public synchronized C3014k u() {
        C3014k c3014k;
        try {
            if (C3014k.f19780g == null) {
                C4584b c4584bA = C4584b.a(v.a());
                Intrinsics.checkNotNullExpressionValue(c4584bA, "getInstance(applicationContext)");
                C3014k.f19780g = new C3014k(c4584bA, new C2986b(1));
            }
            c3014k = C3014k.f19780g;
            if (c3014k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c3014k;
    }

    public void y(TabLayout tabLayout, View view, View view2, float f5, Drawable drawable) {
        RectF rectFN = n(tabLayout, view);
        RectF rectFN2 = n(tabLayout, view2);
        drawable.setBounds(D5.a.c(f5, (int) rectFN.left, (int) rectFN2.left), drawable.getBounds().top, D5.a.c(f5, (int) rectFN.right, (int) rectFN2.right), drawable.getBounds().bottom);
    }
}
