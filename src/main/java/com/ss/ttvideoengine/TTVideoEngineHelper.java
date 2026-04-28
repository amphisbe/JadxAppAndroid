package com.ss.ttvideoengine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class TTVideoEngineHelper {
    private static final String TAG = "TTVideoEngine";

    @Nullable
    public static IVideoInfo infoFromBitrate(@NonNull IVideoModel iVideoModel, long j) {
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (j > 0 && videoInfoList != null) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && videoInfo.getMediatype() != VideoRef.TYPE_AUDIO && videoInfo.getResolution() != null && videoInfo.getValueInt(3) == j) {
                    return videoInfo;
                }
            }
        }
        return null;
    }

    public static boolean isMayUseP2P(String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.d(TAG, "url null, may not use p2p");
            return false;
        }
        if (str.contains("http://127.0.0.1") || str.contains(DataLoaderHelper.MDL_PREFIX)) {
            TTVideoEngineLog.d(TAG, "url  may use p2p");
            return true;
        }
        TTVideoEngineLog.d(TAG, "url not 127 or mdl protocol, may not use p2p");
        return false;
    }

    @Nullable
    public static Map<Integer, String> paramsFromVideoInfo(@Nullable IVideoInfo iVideoInfo) {
        if (iVideoInfo == null || TextUtils.isEmpty(iVideoInfo.getValueStr(32))) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(32, iVideoInfo.getValueStr(32));
        return map;
    }
}
