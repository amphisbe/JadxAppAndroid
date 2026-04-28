package com.ss.ttvideoengine.fetcher;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherListener;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MDLFetcher implements AVMDLURLFetcherInterface {
    private static final String TAG = "MDLFetcher";
    private Context mContext;
    private String mFallbackAPI;
    private VideoInfoFetcher mFetcher;
    private String mFileHash;
    private String mKeyseed;
    private AVMDLURLFetcherListener mListener;
    private String[] mNewUrls = null;
    private String mOldUrl;
    private String mVideoID;

    public static class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
        private final WeakReference<MDLFetcher> mFetcherRef;

        public MyFetcherListener(MDLFetcher mDLFetcher) {
            this.mFetcherRef = new WeakReference<>(mDLFetcher);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) {
            TTVideoEngineLog.i(MDLFetcher.TAG, "onCompletion model " + videoModel + ", error " + error);
            MDLFetcher mDLFetcher = this.mFetcherRef.get();
            if (mDLFetcher == null) {
                TTVideoEngineLog.i(MDLFetcher.TAG, "onCompletion but fetcher is null");
                return;
            }
            if (videoModel == null || error != null) {
                int i7 = error != null ? error.code : Error.ResultEmpty;
                if (mDLFetcher.mListener != null) {
                    mDLFetcher.mListener.onCompletion(i7, mDLFetcher.mVideoID, mDLFetcher.mFileHash, null);
                    return;
                }
                return;
            }
            mDLFetcher.mNewUrls = mDLFetcher._getUrlsFromVideoModelByFileHash(videoModel, mDLFetcher.mFileHash);
            TTVideoEngineLog.i(MDLFetcher.TAG, "onCompletion newUrls " + Arrays.toString(mDLFetcher.mNewUrls));
            if (MDLFetcher.isNewUrlsValid(mDLFetcher.mNewUrls, mDLFetcher.mOldUrl)) {
                TTVideoEngineLog.i(MDLFetcher.TAG, "onCompletion success");
                if (mDLFetcher.mListener != null) {
                    mDLFetcher.mListener.onCompletion(0, mDLFetcher.mVideoID, mDLFetcher.mFileHash, mDLFetcher.mNewUrls);
                    return;
                }
                return;
            }
            TTVideoEngineLog.i(MDLFetcher.TAG, "onCompletion invalid");
            if (mDLFetcher.mListener != null) {
                mDLFetcher.mListener.onCompletion(-1, mDLFetcher.mVideoID, mDLFetcher.mFileHash, null);
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i7, String str) {
            MDLFetcher mDLFetcher = this.mFetcherRef.get();
            if (mDLFetcher == null) {
                TTVideoEngineLog.i(MDLFetcher.TAG, "onStatusException but fetcher is null");
            } else if (mDLFetcher.mListener != null) {
                mDLFetcher.mListener.onCompletion(i7, mDLFetcher.mVideoID, mDLFetcher.mFileHash, null);
            }
        }
    }

    public MDLFetcher(Context context, String str, String str2) {
        this.mContext = context;
        this.mFallbackAPI = TTVideoEngineUtils.BuildHttpsApi(str);
        this.mKeyseed = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public String[] _getUrlsFromVideoModelByFileHash(VideoModel videoModel, String str) {
        if (videoModel == null || TextUtils.isEmpty(str)) {
            e.s("_getUrlsFromVideoModel videoModel is null or fileHash is empty ", str, TAG);
            return null;
        }
        HashMap map = new HashMap();
        map.put(15, str);
        VideoInfo videoInfo = videoModel.getVideoInfo(map);
        if (videoInfo == null) {
            TTVideoEngineLog.d(TAG, "_getUrlsFromVideoModel videoInfo is null");
            return null;
        }
        String[] valueStrArr = videoInfo.getValueStrArr(16);
        e.w(new StringBuilder("_getUrlsFromVideoModel "), Arrays.toString(valueStrArr), TAG);
        if (valueStrArr == null || valueStrArr.length <= 0) {
            return null;
        }
        return valueStrArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNewUrlsValid(String[] strArr, String str) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                TTVideoEngineLog.d(TAG, "new urls is invalid");
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public void close() {
        VideoInfoFetcher videoInfoFetcher = this.mFetcher;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
            this.mFetcher = null;
        }
        this.mNewUrls = null;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public String[] getURLs() {
        String[] strArr = this.mNewUrls;
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        e.B(new StringBuilder("get urls from cache. + urls.length = "), this.mNewUrls.length, TAG);
        return this.mNewUrls;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int start(java.lang.String r8, java.lang.String r9, java.lang.String r10, com.ss.mediakit.fetcher.AVMDLURLFetcherListener r11) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.fetcher.MDLFetcher.start(java.lang.String, java.lang.String, java.lang.String, com.ss.mediakit.fetcher.AVMDLURLFetcherListener):int");
    }
}
