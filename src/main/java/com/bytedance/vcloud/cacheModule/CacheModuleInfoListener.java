package com.bytedance.vcloud.cacheModule;

import com.bytedance.vcloud.cacheModule.info.PlaylistCacheInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CacheModuleInfoListener {
    public static final int HIT_TYPE_CACHE = 1;
    public static final int HIT_TYPE_DOWNLOAD = 2;
    public static final int HIT_TYPE_UNKNOWN = 0;
    static final int INFO_TYPE_CACHE = 2;
    static final int INFO_TYPE_HIT = 1;
    static final int INFO_TYPE_UNKNOWN = 0;

    public static class HitInfo {
        public String fileKey;
        public int hitType;

        private HitInfo() {
        }
    }

    private HitInfo parseHitInfo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HitInfo hitInfo = new HitInfo();
            hitInfo.fileKey = jSONObject.optString("fileKey", "");
            hitInfo.hitType = jSONObject.optInt("hitType", 0);
            return hitInfo;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void cacheHit(String str, int i7) {
    }

    public void cacheUrlInfo(PlaylistCacheInfo playlistCacheInfo) {
    }

    public void onInfoListener(int i7, String str) {
        PlaylistCacheInfo playlistCacheInfo;
        if (i7 == 1) {
            HitInfo hitInfo = parseHitInfo(str);
            if (hitInfo != null) {
                cacheHit(hitInfo.fileKey, hitInfo.hitType);
                return;
            }
            return;
        }
        if (i7 != 2 || (playlistCacheInfo = PlaylistCacheInfo.parsePlaylistCacheInfo(str)) == null) {
            return;
        }
        cacheUrlInfo(playlistCacheInfo);
    }
}
