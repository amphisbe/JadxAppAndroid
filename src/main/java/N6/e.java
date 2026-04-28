package N6;

import D2.j;
import E4.b0;
import J0.u;
import Z5.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import androidx.work.r;
import c7.m;
import com.adjust.sdk.Constants;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.internal.A;
import com.facebook.internal.C3007n;
import com.facebook.internal.x;
import com.facebook.v;
import com.hjq.gson.factory.ParseExceptionCallback;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import f7.C3471a;
import g7.EnumC3518b;
import i.InterfaceC3648b;
import java.security.MessageDigest;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import n6.C4034b;
import ob.AbstractC4133C;
import org.json.JSONObject;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements B2.f, D6.f, u, N3.a, Q2.e, ParseExceptionCallback, Y2.c, m, InterfaceC3648b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5957a;

    public /* synthetic */ e(int i7) {
        this.f5957a = i7;
    }

    public static e a(Context context, int i7) {
        L.f.b("Cannot create a CalendarItemStyle with a styleResId of 0", i7 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, C5.a.f942s);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 4);
        AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 9);
        AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        k.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new Z5.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        e eVar = new e(23);
        L.f.c(rect.left);
        L.f.c(rect.top);
        L.f.c(rect.right);
        L.f.c(rect.bottom);
        return eVar;
    }

    public static D6.c c(C4034b c4034b) {
        return new D6.c(System.currentTimeMillis() + ((long) Constants.ONE_HOUR), new r(8), new j(true, false, false), 10.0d, 1.2d, 60);
    }

    public static void j(String str) {
        b0 b0Var = b0.f2232a;
        throw new IllegalArgumentException(AbstractC3879d.m(b0.f(), str));
    }

    @Override // B2.f
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f5957a) {
            case 18:
                return new LinkedHashSet();
            default:
                return new TreeMap();
        }
    }

    @Override // J0.u
    public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // Y2.c
    public void e(Object obj) {
        ((List) obj).clear();
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    @Override // D6.f
    public D6.c g(C4034b c4034b, JSONObject jSONObject) {
        return c(c4034b);
    }

    @Override // J0.u
    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    @Override // J0.u
    public MediaCodecInfo getCodecInfoAt(int i7) {
        return MediaCodecList.getCodecInfoAt(i7);
    }

    @Override // J0.u
    public boolean h(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public synchronized C3007n i() {
        A a3 = A.f19612a;
        x xVarB = A.b(v.b());
        if (xVarB == null) {
            return C3007n.f19697d.s();
        }
        return xVarB.f19756e;
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // com.hjq.gson.factory.ParseExceptionCallback
    public void onParseListItemException(C3471a typeToken, String fieldName, EnumC3518b listItemJsonToken) {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(listItemJsonToken, "listItemJsonToken");
        j("解析 List 异常：" + typeToken + "#" + fieldName + "，后台返回的条目类型为：" + listItemJsonToken);
        throw null;
    }

    @Override // com.hjq.gson.factory.ParseExceptionCallback
    public void onParseMapItemException(C3471a typeToken, String fieldName, String mapItemKey, EnumC3518b mapItemJsonToken) {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(mapItemKey, "mapItemKey");
        Intrinsics.checkNotNullParameter(mapItemJsonToken, "mapItemJsonToken");
        j("解析 Map 异常：" + typeToken + "#" + fieldName + "，mapItemKey = " + mapItemKey + "，后台返回的条目类型为：" + mapItemJsonToken);
        throw null;
    }

    @Override // com.hjq.gson.factory.ParseExceptionCallback
    public void onParseObjectException(C3471a typeToken, String fieldName, EnumC3518b jsonToken) {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(jsonToken, "jsonToken");
        j("解析对象析异常：" + typeToken + "#" + fieldName + "，后台返回的类型为：" + jsonToken);
        throw null;
    }

    @Override // N3.a
    public void q(AdInfoModel model, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "error");
        String msg = "AdOpenTool onAdError: 开屏广告加载失败 " + model + " - " + errMsg;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        if (model != null) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 8, errMsg, null), 3);
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // J0.u
    public boolean secureDecodersExplicit() {
        return false;
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    @Override // N3.a
    public void v(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setLaqu(true);
        String msg = "AdOpenTool onAdLoad: 开屏广告加载成功 " + ad;
        String tag = (2 & 2) != 0 ? "http://test.test.test/log" : null;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }
}
