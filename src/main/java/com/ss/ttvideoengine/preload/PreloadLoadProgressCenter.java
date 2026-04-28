package com.ss.ttvideoengine.preload;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadLoadProgressCenter {
    private static final String TAG = "MediaTaskCenter";
    private ConcurrentHashMap<String, DataLoaderHelper.DataLoaderTaskLoadProgress> mLoadProgress;

    public static class SingleBuilder {
        private static PreloadLoadProgressCenter center = new PreloadLoadProgressCenter();

        private SingleBuilder() {
        }
    }

    public static PreloadLoadProgressCenter center() {
        return SingleBuilder.center;
    }

    @Nullable
    public DataLoaderHelper.DataLoaderTaskLoadProgress getLoadProgressByRawKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.mLoadProgress.get(str);
        }
        TTVideoEngineLog.e(TAG, "[preload] get, param is invalid key is null");
        return null;
    }

    public void putByRawKey(String str, DataLoaderHelper.DataLoaderTaskLoadProgress dataLoaderTaskLoadProgress) {
        if (TextUtils.isEmpty(str) || dataLoaderTaskLoadProgress == null) {
            TTVideoEngineLog.e(TAG, "[preload] param is invalid");
        } else {
            this.mLoadProgress.put(str, dataLoaderTaskLoadProgress);
        }
    }

    public void removeLoadProgressByRawKey(String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e(TAG, "[preload] remove, param is invalid key is null");
        } else {
            this.mLoadProgress.remove(str);
        }
    }

    private PreloadLoadProgressCenter() {
        this.mLoadProgress = null;
        this.mLoadProgress = new ConcurrentHashMap<>();
    }
}
