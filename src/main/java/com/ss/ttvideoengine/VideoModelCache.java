package com.ss.ttvideoengine;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class VideoModelCache {
    public static final int CACHE_NB = 100;
    private static final int TIME_OUT = 3600;
    private static final List<String> TOB_VIDEO_MODEL_KEYS = Arrays.asList(TTVideoEngineInterface.PLAY_API_KEY_ACTION, "Version", "Vid", SubInfo.KEY_FORMAT, "Codec", "Definition", "Quality", "FileType", "Ssl", "NeedThumbs", "NeedBarrageMask", "HDRDefinition", "UnionInfo", "DrmExpireTimestamp", "PlayScene");
    private static int mCacheNB = 100;
    private static VideoModelCache mInstance = null;
    private static int mTimeOutSetByUser = -1;
    private ConcurrentHashMap<String, VideoModelCacheInfo> mVideoModelCache = new ConcurrentHashMap<>();

    public static class VideoModelCacheInfo {
        public VideoModel model = null;
        public long modelGotTime = 0;
        public boolean isExpired = false;
    }

    public static VideoModelCache getInstance() {
        if (mInstance == null) {
            synchronized (VideoModelCache.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new VideoModelCache();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    private String getVideoModelCacheKey(String str, String str2) {
        return VodSettings.getVodInt(VodSettingsKey.KEY_VIDEO_MODEL_CACHE_ENABLE_KEY_OPT, 1) == 1 ? getVideoModelCacheKeyForTob(str, str2) : getVideoModelCacheKeyForInner(str, str2);
    }

    private String getVideoModelCacheKeyForInner(String str, String str2) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String strSubstring5;
        String strSubstring6;
        String strSubstring7;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String strSubstring8 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArrSplit = str2.split("[?]");
        if (strArrSplit.length >= 2) {
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
            strSubstring = null;
            for (String str3 : strArrSplit[1].split("&")) {
                int iIndexOf = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_CODEC);
                if (iIndexOf == 0) {
                    strSubstring8 = str3.substring(iIndexOf + 11);
                } else {
                    int iIndexOf2 = str3.indexOf("CodecType");
                    if (iIndexOf2 == 0) {
                        strSubstring8 = str3.substring(iIndexOf2 + 10);
                    } else {
                        int iIndexOf3 = str3.indexOf("Codec");
                        if (iIndexOf3 == 0) {
                            strSubstring8 = str3.substring(iIndexOf3 + 6);
                        } else {
                            int iIndexOf4 = str3.indexOf("format_type");
                            if (iIndexOf4 == 0) {
                                strSubstring = str3.substring(iIndexOf4 + 12);
                            } else {
                                int iIndexOf5 = str3.indexOf("FormatType");
                                if (iIndexOf5 == 0) {
                                    strSubstring = str3.substring(iIndexOf5 + 11);
                                } else {
                                    int iIndexOf6 = str3.indexOf(SubInfo.KEY_FORMAT);
                                    if (iIndexOf6 == 0) {
                                        strSubstring = str3.substring(iIndexOf6 + 7);
                                    } else {
                                        int iIndexOf7 = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_PTOKEN);
                                        if (iIndexOf7 == 0) {
                                            strSubstring2 = str3.substring(iIndexOf7 + 7);
                                        } else {
                                            int iIndexOf8 = str3.indexOf("PToken");
                                            if (iIndexOf8 == 0) {
                                                strSubstring2 = str3.substring(iIndexOf8 + 7);
                                            } else {
                                                int iIndexOf9 = str3.indexOf(TTVideoEngineInterface.PLAY_API_KEY_SSL);
                                                if (iIndexOf9 == 0) {
                                                    strSubstring3 = str3.substring(iIndexOf9 + 4);
                                                } else {
                                                    int iIndexOf10 = str3.indexOf("Ssl");
                                                    if (iIndexOf10 == 0) {
                                                        strSubstring3 = str3.substring(iIndexOf10 + 4);
                                                    } else {
                                                        int iIndexOf11 = str3.indexOf("HDRDefinition");
                                                        if (iIndexOf11 == 0) {
                                                            strSubstring4 = str3.substring(iIndexOf11 + 14);
                                                        } else {
                                                            int iIndexOf12 = str3.indexOf("FileType");
                                                            if (iIndexOf12 == 0) {
                                                                strSubstring5 = str3.substring(iIndexOf12 + 9);
                                                            } else if (str3.indexOf("UnionInfo") == 0) {
                                                                strSubstring6 = str3.substring(10);
                                                            } else if (str3.indexOf("DrmExpireTimestamp") == 0) {
                                                                strSubstring7 = str3.substring(19);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            strSubstring = null;
            strSubstring2 = null;
            strSubstring3 = null;
            strSubstring4 = null;
            strSubstring5 = null;
            strSubstring6 = null;
            strSubstring7 = null;
        }
        sb2.append(str);
        if (!TextUtils.isEmpty(strSubstring8)) {
            sb2.append("/" + strSubstring8);
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            sb2.append("/" + strSubstring);
        }
        if (!TextUtils.isEmpty(strSubstring2)) {
            sb2.append("/" + strSubstring2);
        }
        if (!TextUtils.isEmpty(strSubstring3)) {
            sb2.append("/" + strSubstring3);
        }
        if (!TextUtils.isEmpty(strSubstring4)) {
            sb2.append("/" + Z1.a.l("hdr_", strSubstring4));
        }
        if (!TextUtils.isEmpty(strSubstring5)) {
            sb2.append("/" + strSubstring5);
        }
        if (!TextUtils.isEmpty(strSubstring6)) {
            sb2.append("/" + strSubstring6);
        }
        if (!TextUtils.isEmpty(strSubstring7)) {
            sb2.append("/" + strSubstring7);
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getVideoModelCacheKeyForTob(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L7
            return r9
        L7:
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            r0 = 0
            if (r9 == 0) goto Lf
            return r0
        Lf:
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)     // Catch: java.lang.IllegalArgumentException -> L24
            Pb.E r9 = new Pb.E     // Catch: java.lang.IllegalArgumentException -> L24
            r9.<init>()     // Catch: java.lang.IllegalArgumentException -> L24
            r9.d(r10, r0)     // Catch: java.lang.IllegalArgumentException -> L24
            Pb.F r9 = r9.a()     // Catch: java.lang.IllegalArgumentException -> L24
            goto L25
        L24:
            r9 = r0
        L25:
            if (r9 != 0) goto L28
            return r0
        L28:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.util.List<java.lang.String> r1 = com.ss.ttvideoengine.VideoModelCache.TOB_VIDEO_MODEL_KEYS
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.util.ArrayList r3 = r9.f6419g
            if (r3 != 0) goto L4a
        L48:
            r3 = r0
            goto L7d
        L4a:
            r4 = 0
            int r5 = r3.size()
            aa.f r4 = S3.b.O(r4, r5)
            r5 = 2
            aa.d r4 = S3.b.M(r4, r5)
            int r5 = r4.f9126a
            int r6 = r4.f9127b
            int r4 = r4.f9128c
            if (r4 <= 0) goto L62
            if (r5 <= r6) goto L66
        L62:
            if (r4 >= 0) goto L48
            if (r6 > r5) goto L48
        L66:
            java.lang.Object r7 = r3.get(r5)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r7 == 0) goto L79
            int r5 = r5 + 1
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            goto L7d
        L79:
            if (r5 == r6) goto L48
            int r5 = r5 + r4
            goto L66
        L7d:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L33
            java.lang.String r4 = "="
            java.lang.String r5 = "&"
            m.AbstractC3879d.w(r10, r2, r4, r3, r5)
            goto L33
        L8b:
            java.lang.String r9 = r10.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoModelCache.getVideoModelCacheKeyForTob(java.lang.String, java.lang.String):java.lang.String");
    }

    public synchronized void clear() {
        mTimeOutSetByUser = -1;
        mCacheNB = 100;
        ConcurrentHashMap<String, VideoModelCacheInfo> concurrentHashMap = this.mVideoModelCache;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
    }

    public synchronized VideoModelCacheInfo get(String str, String str2) {
        try {
            if (this.mVideoModelCache != null) {
                String videoModelCacheKey = getVideoModelCacheKey(str, str2);
                if (TextUtils.isEmpty(videoModelCacheKey)) {
                    return null;
                }
                VideoModelCacheInfo videoModelCacheInfo = this.mVideoModelCache.get(videoModelCacheKey);
                if (videoModelCacheInfo != null) {
                    int videoRefInt = mTimeOutSetByUser;
                    if (videoRefInt <= 0) {
                        VideoModel videoModel = videoModelCacheInfo.model;
                        videoRefInt = videoModel != null ? videoModel.getVideoRefInt(3) + 3300 : TIME_OUT;
                    }
                    if (SystemClock.elapsedRealtime() - videoModelCacheInfo.modelGotTime > videoRefInt * 1000) {
                        videoModelCacheInfo.isExpired = true;
                    } else {
                        videoModelCacheInfo.isExpired = false;
                    }
                    return videoModelCacheInfo;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void put(String str, String str2, VideoModel videoModel) {
        if (this.mVideoModelCache != null && str != null && str2 != null) {
            VideoModelCacheInfo videoModelCacheInfo = new VideoModelCacheInfo();
            videoModelCacheInfo.model = videoModel;
            videoModelCacheInfo.modelGotTime = SystemClock.elapsedRealtime();
            put(str, str2, videoModelCacheInfo);
        }
    }

    public synchronized void remove(String str, String str2) {
        if (this.mVideoModelCache != null) {
            String videoModelCacheKey = getVideoModelCacheKey(str, str2);
            if (TextUtils.isEmpty(videoModelCacheKey)) {
            } else {
                this.mVideoModelCache.remove(videoModelCacheKey);
            }
        }
    }

    public void setCacheNb(int i7) {
        mCacheNB = i7;
    }

    public void setTimeOutInSec(int i7) {
        mTimeOutSetByUser = i7;
    }

    public synchronized void put(String str, String str2, VideoModelCacheInfo videoModelCacheInfo) {
        try {
            String videoModelCacheKey = getVideoModelCacheKey(str, str2);
            if (TextUtils.isEmpty(videoModelCacheKey)) {
                return;
            }
            this.mVideoModelCache.put(videoModelCacheKey, videoModelCacheInfo);
            if (this.mVideoModelCache.size() > mCacheNB) {
                long j = Long.MAX_VALUE;
                String key = null;
                for (Map.Entry<String, VideoModelCacheInfo> entry : this.mVideoModelCache.entrySet()) {
                    long j9 = entry.getValue().modelGotTime;
                    if (j9 < j) {
                        key = entry.getKey();
                        j = j9;
                    }
                }
                if (key != null) {
                    this.mVideoModelCache.remove(key);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
