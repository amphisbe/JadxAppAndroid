package B8;

import A0.w;
import D2.B;
import J0.k;
import J0.l;
import J0.r;
import K2.D;
import K2.E;
import K9.t;
import N9.h;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import c7.m;
import com.applovin.impl.N;
import com.facebook.H;
import com.facebook.appevents.e;
import com.facebook.p;
import com.facebook.v;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.DataLoaderHelper;
import dc.A;
import dc.C3337h;
import dc.C3340k;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import k7.C3783b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.AbstractC3930a;
import n6.C4034b;
import n7.C4041c;
import o7.f;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;
import y0.C4655q;
import y0.G;
import y2.g;

/* JADX INFO: loaded from: classes3.dex */
public class c implements A0.c, h, Y2.a, E2.a, k, E, B2.k, m, h7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f574a;

    public /* synthetic */ c(int i7) {
        this.f574a = i7;
    }

    public static final String f(String str) {
        HashSet hashSet = e.f19506f;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(charsetName)");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
            return O4.e.a(bArrDigest);
        } catch (UnsupportedEncodingException unused) {
            v vVar = v.f19952a;
            return "1";
        } catch (NoSuchAlgorithmException unused2) {
            v vVar2 = v.f19952a;
            return "0";
        }
    }

    public static final void g(String input) {
        boolean zContains;
        HashSet hashSet = e.f19506f;
        if (input == null || input.length() == 0 || input.length() > 40) {
            if (input == null) {
                input = "<None Provided>";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{input, 40}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            throw new p(str);
        }
        HashSet hashSet2 = e.f19506f;
        synchronized (hashSet2) {
            zContains = hashSet2.contains(input);
        }
        if (zContains) {
            return;
        }
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$", "pattern", "^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        if (!patternM.matcher(input).matches()) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            throw new p(N.m("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", "java.lang.String.format(format, *args)", 1, new Object[]{input}));
        }
        synchronized (hashSet2) {
            hashSet2.add(input);
        }
    }

    public static String j(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    public static A l(String str, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        C3340k c3340k = ec.c.f31644a;
        Intrinsics.checkNotNullParameter(str, "<this>");
        C3337h c3337h = new C3337h();
        c3337h.c0(str);
        return ec.c.d(c3337h, z3);
    }

    public static A n(File file) {
        String str = A.f31173b;
        Intrinsics.checkNotNullParameter(file, "<this>");
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return l(string, false);
    }

    public static void o(H behavior, String tag, String string) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(string, "string");
        q(behavior, tag, string);
    }

    public static void p(H behavior, String tag, String format, Object... args) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        v.h(behavior);
    }

    public static void q(H behavior, String tag, String string) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(string, "string");
        v.h(behavior);
    }

    public static String r(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = data.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                arrayList.add(next);
            }
            List listY0 = t.Y0(new r(new B4.d(17), 2), arrayList);
            g.h("OfferwallBridge", "req keys " + listY0);
            String str = "";
            int size = listY0.size();
            for (int i7 = 0; i7 < size; i7++) {
                str = i7 == 0 ? listY0.get(i7) + "=" + data.get((String) listY0.get(i7)) : str + "&" + listY0.get(i7) + "=" + data.get((String) listY0.get(i7));
            }
            g.h("OfferwallBridge", "param to sign " + str + "2905ef0ae84a414d945005e51ae720cb -> sign " + s(str + "2905ef0ae84a414d945005e51ae720cb"));
            return s(str + "2905ef0ae84a414d945005e51ae720cb");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String s(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bytes = string.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String str = "";
            for (byte b8 : messageDigest.digest(bytes)) {
                String hexString = Integer.toHexString(b8 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                str = str + hexString;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // E2.a
    public void a(int i7) {
    }

    @Override // E2.a
    public Bitmap b(int i7, int i9, Bitmap.Config config) {
        return Bitmap.createBitmap(i7, i9, config);
    }

    @Override // E2.a
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f574a) {
            case 18:
                return new TreeSet();
            default:
                return new ConcurrentHashMap();
        }
    }

    @Override // Y2.a
    public Object create() {
        switch (this.f574a) {
            case 4:
                return new D2.A();
            default:
                return new ArrayList();
        }
    }

    @Override // E2.a
    public void d() {
    }

    @Override // E2.a
    public Bitmap e(int i7, int i9, Bitmap.Config config) {
        return Bitmap.createBitmap(i7, i9, config);
    }

    public w h(Looper looper, Handler.Callback callback) {
        return new w(new Handler(looper, callback));
    }

    @Override // h7.d
    public C3783b i(String str, int i7, EnumMap enumMap) {
        h7.d eVar;
        switch (AbstractC4428f.d(i7)) {
            case 0:
                eVar = new Z5.e(27);
                break;
            case 1:
                eVar = new o7.b();
                break;
            case 2:
                eVar = new o7.g(2);
                break;
            case 3:
                eVar = new o7.g(3);
                break;
            case 4:
                eVar = new o7.g(1);
                break;
            case 5:
                eVar = new Rb.c(29);
                break;
            case 6:
                eVar = new f(1);
                break;
            case 7:
                eVar = new f(0);
                break;
            case 8:
                eVar = new o7.g(0);
                break;
            case 9:
            case 12:
            case 13:
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
            case 10:
                eVar = new C4041c();
                break;
            case 11:
                eVar = new C4034b();
                break;
            case 14:
                eVar = new o7.h(0);
                break;
            case 15:
                eVar = new f(2);
                break;
        }
        return eVar.i(str, i7, enumMap);
    }

    @Override // J0.k
    public l k(A5.e eVar) {
        String string;
        if (A0.A.f7a < 31) {
            return new Rb.c(8).k(eVar);
        }
        int iE = G.e(((C4655q) eVar.f192d).f39178l);
        switch (iE) {
            case -2:
                string = DevicePublicKeyStringDef.NONE;
                break;
            case -1:
            default:
                if (iE < 10000) {
                    string = "?";
                } else {
                    StringBuilder sb2 = new StringBuilder(20);
                    sb2.append("custom (");
                    sb2.append(iE);
                    sb2.append(")");
                    string = sb2.toString();
                }
                break;
            case 0:
                string = DataLoaderHelper.PRELOAD_DEFAULT_SCENE;
                break;
            case 1:
                string = "audio";
                break;
            case 2:
                string = "video";
                break;
            case 3:
                string = MimeTypes.BASE_TYPE_TEXT;
                break;
            case 4:
                string = "image";
                break;
            case 5:
                string = TtmlNode.TAG_METADATA;
                break;
            case 6:
                string = "camera motion";
                break;
        }
        String strValueOf = String.valueOf(string);
        Log.i("DefaultMediaCodecAdapterFactory", strValueOf.length() != 0 ? "Creating an asynchronous MediaCodec adapter for track type ".concat(strValueOf) : new String("Creating an asynchronous MediaCodec adapter for track type "));
        return new qc.c(iE).k(eVar);
    }

    @Override // B2.b
    public boolean k0(Object obj, File file, B2.h hVar) throws Throwable {
        try {
            X2.b.b(((O2.g) ((O2.b) ((B) obj).get()).f6064a.f5245b).f6083a.f120d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            }
            return false;
        }
    }

    @Override // K2.E
    public void m(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new D((ByteBuffer) obj));
    }

    @Override // B2.k
    public int o0(B2.h hVar) {
        return 1;
    }

    public synchronized void t(String original) {
        Intrinsics.checkNotNullParameter(original, "accessToken");
        v vVar = v.f19952a;
        v.h(H.f19424b);
        synchronized (this) {
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter("ACCESS_TOKEN_REMOVED", "replace");
            com.facebook.internal.E.f19624d.put(original, "ACCESS_TOKEN_REMOVED");
        }
    }
}
