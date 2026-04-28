package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.BareVideoInfo;
import com.ss.ttvideoengine.model.BareVideoModel;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.model.VideoAdaptiveInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.source.VideoModelSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static a f19040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f19041b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f19042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f19043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f19044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f19045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f19046e;

        public static a a(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            a aVar = new a();
            try {
                aVar.f19042a = jSONObject.optString("Id");
                aVar.f19043b = jSONObject.optInt("Type");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Modules");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 1 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    aVar.f19044c = jSONObjectOptJSONObject.optString("Edition");
                    aVar.f19045d = jSONObjectOptJSONObject.optLong("StartTime");
                    aVar.f19046e = jSONObjectOptJSONObject.optLong("ExpireTime");
                }
            } catch (Exception e2) {
                e.a("parse lic exception", e2);
            }
            return aVar;
        }

        public final String toString() {
            return "id='" + this.f19042a + "', type=" + this.f19043b + ", edition='" + this.f19044c + "', startTime=" + this.f19045d + ", expireTime=" + this.f19046e;
        }
    }

    @Nullable
    public static com.bytedance.sdk.shortplay.a.c.a a(String str, JSONArray jSONArray) {
        if (TextUtils.isEmpty(str) || jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jOptLong = 0;
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
            if (jSONObjectOptJSONObject != null) {
                jOptLong = jSONObjectOptJSONObject.optLong("Duration");
                String strOptString = jSONObjectOptJSONObject.optString(VideoAdaptiveInfo.KEY_MAIN_PLAY_URL);
                String strOptString2 = jSONObjectOptJSONObject.optString(VideoAdaptiveInfo.KEY_BACKUP_PLAY_URL);
                arrayList.add(new BareVideoInfo.Builder().spadea(jSONObjectOptJSONObject.optString("PlayAuth")).duration(jOptLong).mediaType(VideoRef.TYPE_VIDEO).urls(Arrays.asList(strOptString, strOptString2)).fileHash(g.c(strOptString + strOptString2)).bitrate(jSONObjectOptJSONObject.optLong(BarrageMaskInfo.KEY_VER4_MASK_BITRATE)).resolution(a(jSONObjectOptJSONObject.optString("Definition"))).vWidth(jSONObjectOptJSONObject.optInt("Width")).vHeight(jSONObjectOptJSONObject.optInt("Height")).format(jSONObjectOptJSONObject.optString(SubInfo.KEY_FORMAT)).codecType(jSONObjectOptJSONObject.optString("Codec")).build());
            }
        }
        BareVideoModel bareVideoModelBuild = !arrayList.isEmpty() ? new BareVideoModel.Builder().vid(str).duration(jOptLong).setVideoInfos(arrayList).adaptive(true).build() : null;
        if (bareVideoModelBuild == null) {
            return null;
        }
        return new com.bytedance.sdk.shortplay.a.c.a(bareVideoModelBuild, jOptLong);
    }

    private static Resolution b(i iVar) {
        BareVideoModel bareVideoModel;
        Resolution[] supportResolutions;
        com.bytedance.sdk.shortplay.a.c.a aVar = iVar.f18880c;
        if (aVar == null || (bareVideoModel = aVar.f18775a) == null || (supportResolutions = bareVideoModel.getSupportResolutions()) == null || supportResolutions.length <= 0) {
            return null;
        }
        Resolution resolution = m.f18916a;
        if (resolution != null) {
            for (Resolution resolution2 : supportResolutions) {
                if (resolution == resolution2) {
                    return resolution;
                }
            }
        }
        if (supportResolutions.length > 1) {
            Arrays.sort(supportResolutions, new Comparator<Resolution>() { // from class: com.bytedance.sdk.shortplay.a.s.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Resolution resolution3, Resolution resolution4) {
                    return resolution4.getIndex() - resolution3.getIndex();
                }
            });
            int iB = com.bytedance.sdk.shortplay.a.e.a.b();
            if (iB == 0) {
                int iA = com.bytedance.sdk.shortplay.a.e.a.a();
                if (iA == 5) {
                    return supportResolutions[1];
                }
                if (iA == 4 && supportResolutions.length > 2) {
                    return supportResolutions[2];
                }
            } else if (iB == 1) {
                return supportResolutions[0];
            }
        }
        return supportResolutions[supportResolutions.length - 1];
    }

    private static Resolution a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (Resolution resolution : Resolution.getAllResolutions()) {
                if (resolution.toString(VideoRef.TYPE_VIDEO).equalsIgnoreCase(str)) {
                    return resolution;
                }
            }
        }
        return Resolution.Undefine;
    }

    @Nullable
    public static TTVideoEngine a(Context context, i iVar, boolean z3) {
        VideoModelSource videoModelSourceA;
        TTVideoEngine tTVideoEngineA;
        if (a() || (videoModelSourceA = a(iVar)) == null) {
            return null;
        }
        if (!z3 && (tTVideoEngineA = q.a(iVar)) != null) {
            return tTVideoEngineA;
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0);
        tTVideoEngine.setIntOption(21, 1);
        tTVideoEngine.setIntOption(602, 200);
        tTVideoEngine.setIntOption(5000, 1);
        tTVideoEngine.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SEG_ERROR, 1);
        tTVideoEngine.setLooping(true);
        tTVideoEngine.setStrategySource(videoModelSourceA);
        return tTVideoEngine;
    }

    @Nullable
    private static VideoModelSource a(i iVar) {
        com.bytedance.sdk.shortplay.a.c.a aVar;
        if (iVar == null || TextUtils.isEmpty(iVar.f18879b.vid) || (aVar = iVar.f18880c) == null || aVar.f18775a == null) {
            return null;
        }
        return new VideoModelSource.Builder().setVid(iVar.f18879b.vid).setVideoModel(iVar.f18880c.f18775a).setResolution(b(iVar)).build();
    }

    private static boolean a() {
        boolean z3 = A8.b.a() == null;
        if (z3) {
            e.a("vod sdk not init");
        }
        return z3;
    }
}
