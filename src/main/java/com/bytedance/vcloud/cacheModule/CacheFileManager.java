package com.bytedance.vcloud.cacheModule;

import android.util.Log;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class CacheFileManager {
    private static final String TAG = "CacheFileManager";

    public enum CacheFileType {
        Unkown,
        Preload,
        Download
    }

    public static class HlsCacheNodeInfo {
        public int version = 1;
        public String fileKey = null;
        public int cacheStatus = NodeStatus.Cached.ordinal();
        public long expireTime = 0;
    }

    public enum NodeStatus {
        Cached,
        Caching
    }

    public static class TsCacheNodeInfo {
        public static final int KEY_TYPE_M3U8 = 1;
        public static final int KEY_TYPE_TS = 2;
        public static final int KEY_TYPE_UNKNOWN = 0;
        public int version = 1;
        public String fileKey = null;
        public int keyType = 0;
        public int cacheStatus = NodeStatus.Cached.ordinal();
    }

    static {
        CacheModuleLoader.loadLibrary();
    }

    @Deprecated
    private static native long _getAllHlsCacheSizeWithoutTs();

    private static native long _getAllHlsCacheSizeWithoutTs(int i7);

    @Deprecated
    private static native long _getHlsCacheSizeWithoutTs(String str);

    private static native long _getHlsCacheSizeWithoutTs(String str, int i7);

    @Deprecated
    private static native Object[] _getTsCacheInfos(String str);

    private static native Object[] _getTsCacheInfos(String str, int i7);

    @Deprecated
    private static native boolean _isCacheKey(String str);

    private static native boolean _isCacheKey(String str, int i7);

    @Deprecated
    private static native void _removeAllHlsCacheWithoutTs();

    private static native void _removeAllHlsCacheWithoutTs(int i7);

    @Deprecated
    private static native void _removeHlsCacheWithoutTs(String str);

    private static native void _removeHlsCacheWithoutTs(String str, int i7);

    public static void clearAllPlaylistCache(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeAllHlsCacheWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeAllHlsCacheWithoutTs();
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
    }

    private static TsCacheNodeInfo[] filterSameKey(TsCacheNodeInfo[] tsCacheNodeInfoArr) {
        if (tsCacheNodeInfoArr == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArr) {
            if (!map.containsKey(tsCacheNodeInfo.fileKey)) {
                map.put(tsCacheNodeInfo.fileKey, tsCacheNodeInfo);
            }
        }
        return (TsCacheNodeInfo[]) map.values().toArray(new TsCacheNodeInfo[0]);
    }

    public static long getAllPlaylistCacheSize(CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getAllHlsCacheSizeWithoutTs(cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getAllHlsCacheSizeWithoutTs();
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r6
  0x003e: PHI (r6v3 long) = (r6v2 long), (r6v5 long) binds: [B:17:0x003c, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long getCacheSize(java.lang.String r9, com.bytedance.vcloud.cacheModule.CacheFileManager.CacheFileType r10) {
        /*
            long r0 = getHlsCacheSizeWithoutTs(r9, r10)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lb
            goto Ld
        Lb:
            r0 = -1
        Ld:
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r9 = getTsCacheInfos(r9, r10)
            com.bytedance.vcloud.cacheModule.CacheFileManager$TsCacheNodeInfo[] r9 = filterSameKey(r9)
            if (r9 != 0) goto L18
            return r0
        L18:
            int r4 = r9.length
            r5 = 0
        L1a:
            if (r5 >= r4) goto L42
            r6 = r9[r5]
            int r7 = getKeyType(r6)
            r8 = 1
            if (r7 != r8) goto L30
            java.lang.String r6 = r6.fileKey
            long r6 = getCacheSize(r6, r10)
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L3f
            goto L3e
        L30:
            com.ss.mediakit.medialoader.AVMDLDataLoader r7 = com.ss.mediakit.medialoader.AVMDLDataLoader.getInstance()
            java.lang.String r6 = r6.fileKey
            long r6 = r7.getCacheSize(r6)
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L3f
        L3e:
            long r0 = r0 + r6
        L3f:
            int r5 = r5 + 1
            goto L1a
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.CacheFileManager.getCacheSize(java.lang.String, com.bytedance.vcloud.cacheModule.CacheFileManager$CacheFileType):long");
    }

    public static long getHlsCacheSizeWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _getHlsCacheSizeWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _getHlsCacheSizeWithoutTs(str);
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
        return 0L;
    }

    private static int getKeyType(TsCacheNodeInfo tsCacheNodeInfo) {
        int i7 = tsCacheNodeInfo.version;
        if (i7 == 2 || i7 == 3) {
            return tsCacheNodeInfo.keyType;
        }
        return 0;
    }

    public static TsCacheNodeInfo[] getTsCacheInfos(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return (TsCacheNodeInfo[]) _getTsCacheInfos(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return (TsCacheNodeInfo[]) _getTsCacheInfos(str);
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
        return null;
    }

    public static boolean isCacheKey(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                return _isCacheKey(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        return _isCacheKey(str);
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
        return false;
    }

    public static void removeFileCache(String str, CacheFileType cacheFileType) {
        TsCacheNodeInfo[] tsCacheNodeInfoArrFilterSameKey = filterSameKey(getTsCacheInfos(str, cacheFileType));
        removeHlsCacheWithoutTs(str, cacheFileType);
        if (tsCacheNodeInfoArrFilterSameKey == null) {
            return;
        }
        for (TsCacheNodeInfo tsCacheNodeInfo : tsCacheNodeInfoArrFilterSameKey) {
            if (getKeyType(tsCacheNodeInfo) == 1) {
                removeFileCache(tsCacheNodeInfo.fileKey, cacheFileType);
            } else {
                AVMDLDataLoader.getInstance().removeFileCache(tsCacheNodeInfo.fileKey);
            }
        }
    }

    private static void removeHlsCacheWithoutTs(String str, CacheFileType cacheFileType) {
        if (CacheModuleLoader.inited) {
            try {
                _removeHlsCacheWithoutTs(str, cacheFileType.ordinal());
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
                if (cacheFileType == CacheFileType.Preload) {
                    try {
                        _removeHlsCacheWithoutTs(str);
                    } catch (UnsatisfiedLinkError e10) {
                        Log.w(TAG, "api-native not match: " + e10.getMessage());
                    }
                }
            }
        }
    }
}
