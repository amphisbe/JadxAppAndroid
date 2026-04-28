package com.ss.ttm.player;

import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public abstract class HLSChooseStreamInterface extends TraitObject {
    private static final int Version0 = 0;

    public static class Playlist {
        public int mIndex = 0;
        public Rendition[] mRenditions = null;
    }

    public static class Rendition {
        public int mMediaTrackType = 0;
        public int mInfoId = -1;
        public String mGroupId = null;
        public String mLanguage = null;
        public String mName = null;
    }

    public static class Variant {
        public int mAverageBandwidth;
        public String mClosedCaptions;
        public String mCodecs;
        public float mFrameRate;
        public String mHDCPLevel;
        public int mHeight;
        public int mWidth;
        public int mBandWidth = 0;
        public String mAudioGroup = null;
        public String mVideoGroup = null;
        public String mSubtitlesGroup = null;
        public Playlist[] mPlaylists = null;
    }

    public HLSChooseStreamInterface() {
        super(7, 0, 0L);
    }

    private static int covertMediaType(int i7) {
        if (i7 == 0) {
            return 1;
        }
        if (i7 != 1) {
            return i7 != 3 ? 0 : 4;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Variant[] parseVariant(String str) {
        JSONArray jSONArray;
        Playlist[] playlistArr;
        JSONArray jSONArray2;
        Variant[] variantArr = null;
        Playlist[] playlistArr2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray3 = new JSONArray(str);
            int length = jSONArray3.length();
            Variant[] variantArr2 = new Variant[length];
            int i7 = 0;
            int i9 = 0;
            while (i9 < length) {
                try {
                    JSONObject jSONObject = jSONArray3.getJSONObject(i9);
                    Variant variant = new Variant();
                    variant.mBandWidth = jSONObject.optInt("bandwidth", i7);
                    variant.mAverageBandwidth = jSONObject.optInt("average_bandwidth", i7);
                    variant.mCodecs = jSONObject.optString("codecs", "");
                    variant.mWidth = jSONObject.optInt("width", i7);
                    variant.mHeight = jSONObject.optInt("height", i7);
                    variant.mFrameRate = (float) jSONObject.optDouble("frame_rate", 0.0d);
                    variant.mHDCPLevel = jSONObject.optString("HDCP_level", "");
                    variant.mClosedCaptions = jSONObject.optString("closed_captions", "");
                    variant.mAudioGroup = jSONObject.optString("audio_group", "");
                    variant.mVideoGroup = jSONObject.optString("video_group", "");
                    variant.mSubtitlesGroup = jSONObject.optString("subtitles_group", "");
                    int iOptInt = jSONObject.optInt("n_playlists", i7);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("playlists");
                    if (jSONArrayOptJSONArray == null || iOptInt <= 0) {
                        jSONArray = jSONArray3;
                        playlistArr = playlistArr2;
                        variant.mPlaylists = playlistArr;
                        variantArr2[i9] = variant;
                    } else {
                        variant.mPlaylists = new Playlist[iOptInt];
                        int i10 = i7;
                        while (i10 < iOptInt) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                            Playlist playlist = new Playlist();
                            playlist.mIndex = jSONObject2.optInt(TextureRenderKeys.KEY_IS_INDEX, i7);
                            int iOptInt2 = jSONObject2.optInt("n_renditions", i7);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("renditions");
                            if (iOptInt2 <= 0 || jSONArrayOptJSONArray2 == null) {
                                jSONArray2 = jSONArray3;
                                playlist.mRenditions = playlistArr2;
                                variant.mPlaylists[i10] = playlist;
                            } else {
                                playlist.mRenditions = new Rendition[iOptInt2];
                                int i11 = i7;
                                while (i11 < iOptInt2) {
                                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i11);
                                    Rendition rendition = new Rendition();
                                    rendition.mMediaTrackType = covertMediaType(jSONObject3.optInt("type", -1));
                                    rendition.mName = jSONObject3.optString("name", "");
                                    rendition.mInfoId = jSONObject3.optInt("info_id", -1);
                                    rendition.mGroupId = jSONObject3.optString(MetricsSQLiteCacheKt.METRICS_GROUP_ID, "");
                                    rendition.mLanguage = jSONObject3.optString(MediaFormat.KEY_LANGUAGE, "");
                                    playlist.mRenditions[i11] = rendition;
                                    i11++;
                                    jSONArray3 = jSONArray3;
                                }
                                jSONArray2 = jSONArray3;
                                variant.mPlaylists[i10] = playlist;
                            }
                            i10++;
                            jSONArray3 = jSONArray2;
                            playlistArr2 = null;
                            i7 = 0;
                        }
                        jSONArray = jSONArray3;
                        variantArr2[i9] = variant;
                        playlistArr = null;
                    }
                    i9++;
                    playlistArr2 = playlistArr;
                    jSONArray3 = jSONArray;
                    i7 = 0;
                } catch (JSONException e2) {
                    e = e2;
                    variantArr = variantArr2;
                    e.printStackTrace();
                    return variantArr;
                }
            }
            return variantArr2;
        } catch (JSONException e10) {
            e = e10;
        }
    }

    public abstract int chooseRenditionInfoId(int i7);

    public abstract int chooseVariantBandWidth();

    @CalledByNative
    public int choose_rendition_infoId(int i7) {
        return chooseRenditionInfoId(i7);
    }

    @CalledByNative
    public int choose_variant_bandWidth() {
        return chooseVariantBandWidth();
    }

    public abstract void streamInfos(Variant[] variantArr);

    @CalledByNative
    public void stream_info(String str) {
        Variant[] variant = parseVariant(str);
        if (variant == null) {
            return;
        }
        streamInfos(variant);
    }
}
