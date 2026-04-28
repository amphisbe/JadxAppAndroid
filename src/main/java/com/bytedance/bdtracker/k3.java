package com.bytedance.bdtracker;

import com.bytedance.applog.profile.UserProfileCallback;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17714a = {TTVideoEngineInterface.PLAY_API_KEY_APPID, TtmlNode.TAG_REGION, "os", "package", "app_version", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, "device_model", IVideoEventLogger.LOG_CALLBCK_RESOLUTION, MediaFormat.KEY_LANGUAGE, "timezone", "access", "display_name", "channel", "carrier", "app_language", "app_region", "tz_name", "tz_offset", "install_id", "openudid", "mcc_mnc", "rom", "manifest_version_code", "device_manufacturer", "clientudid", "sig_hash", "display_density", "os_api", TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, "density_dpi", TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, "sim_serial_number", "release_build", "udid", "cpu_abi", "google_aid"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f17715b = {"setOnce", "synchronize"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f17716c = {-1, -1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f17717d = {-1, -1};

    public static class a implements UserProfileCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f17718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f17719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ UserProfileCallback f17720c;

        public a(int i7, JSONObject jSONObject, UserProfileCallback userProfileCallback) {
            this.f17718a = i7;
            this.f17719b = jSONObject;
            this.f17720c = userProfileCallback;
        }

        @Override // com.bytedance.applog.profile.UserProfileCallback
        public void onFail(int i7) {
            this.f17720c.onFail(i7);
        }

        @Override // com.bytedance.applog.profile.UserProfileCallback
        public void onSuccess() {
            k3.f17716c[this.f17718a] = this.f17719b.toString().hashCode();
            k3.f17717d[this.f17718a] = System.currentTimeMillis();
            this.f17720c.onSuccess();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0107 A[Catch: JSONException -> 0x00eb, TryCatch #0 {JSONException -> 0x00eb, blocks: (B:41:0x00f6, B:43:0x0100, B:45:0x0107, B:46:0x011c, B:36:0x00e0, B:40:0x00f1), top: B:62:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.bytedance.bdtracker.e0 r25, int r26, org.json.JSONObject r27, com.bytedance.applog.profile.UserProfileCallback r28, android.os.Handler r29, boolean r30) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.k3.a(com.bytedance.bdtracker.e0, int, org.json.JSONObject, com.bytedance.applog.profile.UserProfileCallback, android.os.Handler, boolean):void");
    }
}
