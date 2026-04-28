package com.bytedance.vcloud.cacheModule;

import com.applovin.impl.N;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PlaylistLoaderItem {
    public static int BoolOption_TryNextEvenIfError = 0;
    public static int IntOption_TimeoutMs = 0;
    private static final String TAG = "PlaylistDownloaderItem";
    private long nativeHandler;

    public enum PlayListType {
        Unknown,
        MasterPlaylist,
        Live,
        Vod,
        Event
    }

    public enum PlaylistOption {
        CdnUrlStr
    }

    static {
        CacheModuleLoader.loadLibrary();
        IntOption_TimeoutMs = 0;
        BoolOption_TryNextEvenIfError = 1;
    }

    public PlaylistLoaderItem(String str) {
        this.nativeHandler = 0L;
        if (CacheModuleLoader.inited) {
            try {
                this.nativeHandler = _createLoader(str);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    private native void _cancel(long j);

    private native long _createLoader(String str);

    private native Object _getBestStreamIndex(long j);

    private native long _getExpireTime(long j);

    private native Object _getMasterPlaylistInfo(long j);

    private native int _getPlaylistType(long j);

    private native String _getStrOption(long j, int i7);

    private native Object _getSubUrls(long j);

    private native Object _getSubUrls(long j, String str);

    private native int _preload(long j);

    private native void _releaseLoader(long j);

    private native void _setIntOption(long j, int i7, int i9);

    private native void _writeHlsNodeInfo(long j, Object obj);

    private native void _writeTsNodeInfo(long j, Object obj);

    public void cancel() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _cancel(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public MasterPlaylist.BestStream getBestStreamIndex() {
        Object obj_getBestStreamIndex;
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                obj_getBestStreamIndex = _getBestStreamIndex(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
                obj_getBestStreamIndex = null;
            }
        } else {
            obj_getBestStreamIndex = null;
        }
        return (MasterPlaylist.BestStream) obj_getBestStreamIndex;
    }

    public long getExpireTime() {
        long j = this.nativeHandler;
        if (j == 0) {
            return 0L;
        }
        try {
            return _getExpireTime(j);
        } catch (UnsatisfiedLinkError e2) {
            N.y(e2, new StringBuilder("api-native not match: "), TAG);
            return 0L;
        }
    }

    public MasterPlaylist getMasterPlaylist() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return (MasterPlaylist) _getMasterPlaylistInfo(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
        return null;
    }

    public String getStrOption(PlaylistOption playlistOption) {
        long j = this.nativeHandler;
        if (j != 0) {
            return _getStrOption(j, playlistOption.ordinal());
        }
        return null;
    }

    public List<String> getSubUrls(String str) {
        Object obj_getSubUrls;
        long j = this.nativeHandler;
        if (j == 0) {
            return null;
        }
        try {
            obj_getSubUrls = _getSubUrls(j, str);
        } catch (UnsatisfiedLinkError e2) {
            N.y(e2, new StringBuilder("api-native not match: "), TAG);
            try {
                obj_getSubUrls = _getSubUrls(this.nativeHandler);
            } catch (UnsatisfiedLinkError e10) {
                N.y(e10, new StringBuilder("api-native not match: "), TAG);
                obj_getSubUrls = null;
            }
        }
        if (obj_getSubUrls == null) {
            return null;
        }
        return (LinkedList) obj_getSubUrls;
    }

    public PlayListType getType() {
        int i_getPlaylistType;
        long j = this.nativeHandler;
        if (j == 0) {
            return PlayListType.Unknown;
        }
        try {
            i_getPlaylistType = _getPlaylistType(j);
        } catch (UnsatisfiedLinkError e2) {
            N.y(e2, new StringBuilder("api-native not match: "), TAG);
            i_getPlaylistType = 0;
        }
        return i_getPlaylistType != 0 ? i_getPlaylistType != 1 ? i_getPlaylistType != 2 ? i_getPlaylistType != 3 ? i_getPlaylistType != 4 ? PlayListType.Unknown : PlayListType.Event : PlayListType.Vod : PlayListType.Live : PlayListType.MasterPlaylist : PlayListType.Unknown;
    }

    public int preload() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                return _preload(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
        return -1;
    }

    public void release() {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _releaseLoader(j);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
        this.nativeHandler = 0L;
    }

    public void setIntOption(int i7, int i9) {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _setIntOption(j, i7, i9);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public void writeHlsNodeInfo(CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo) {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _writeHlsNodeInfo(j, hlsCacheNodeInfo);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public void writeTsNodeInfo(CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo) {
        long j = this.nativeHandler;
        if (j != 0) {
            try {
                _writeTsNodeInfo(j, tsCacheNodeInfo);
            } catch (UnsatisfiedLinkError e2) {
                N.y(e2, new StringBuilder("api-native not match: "), TAG);
            }
        }
    }

    public List<String> getSubUrls() {
        return getSubUrls(null);
    }
}
