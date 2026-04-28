package w7;

import F2.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;
import v7.AbstractC4530b;
import v7.g;
import v7.i;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f38561a;

    public b(i iVar) {
        this.f38561a = iVar;
    }

    public static b b(AbstractC4530b abstractC4530b) {
        i iVar = (i) abstractC4530b;
        android.support.v4.media.session.a.a(abstractC4530b, "AdSession is null");
        if (g.NATIVE != ((g) iVar.f38335b.f10326b)) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
        if (iVar.f38339f) {
            throw new IllegalStateException("AdSession is started");
        }
        android.support.v4.media.session.a.e(iVar);
        A7.a aVar = iVar.f38338e;
        if (aVar.f241d != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
        b bVar = new b(iVar);
        aVar.f241d = bVar;
        return bVar;
    }

    public final void a() {
        EnumC4567a enumC4567a = EnumC4567a.CLICK;
        i iVar = this.f38561a;
        android.support.v4.media.session.a.c(iVar);
        JSONObject jSONObject = new JSONObject();
        B7.b.b(jSONObject, "interactionType", enumC4567a);
        iVar.f38338e.a("adUserInteraction", jSONObject);
    }

    public final void c() {
        i iVar = this.f38561a;
        android.support.v4.media.session.a.c(iVar);
        iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_RESUME, null);
    }

    public final void d(float f5, float f10) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        i iVar = this.f38561a;
        android.support.v4.media.session.a.c(iVar);
        JSONObject jSONObject = new JSONObject();
        B7.b.b(jSONObject, "duration", Float.valueOf(f5));
        B7.b.b(jSONObject, "mediaPlayerVolume", Float.valueOf(f10));
        B7.b.b(jSONObject, "deviceVolume", Float.valueOf(f.d().f2915b));
        iVar.f38338e.a("start", jSONObject);
    }

    public final void e(float f5) {
        if (f5 < 0.0f || f5 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        i iVar = this.f38561a;
        android.support.v4.media.session.a.c(iVar);
        JSONObject jSONObject = new JSONObject();
        B7.b.b(jSONObject, "mediaPlayerVolume", Float.valueOf(f5));
        B7.b.b(jSONObject, "deviceVolume", Float.valueOf(f.d().f2915b));
        iVar.f38338e.a("volumeChange", jSONObject);
    }
}
