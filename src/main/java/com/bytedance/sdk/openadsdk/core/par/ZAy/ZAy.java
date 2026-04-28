package com.bytedance.sdk.openadsdk.core.par.ZAy;

import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public enum ZAy {
    XML_PARSING_ERROR(100),
    SCHEMA_VALIDATION_ERROR(101),
    WRAPPER_TIMEOUT(301),
    NO_ADS_VAST_RESPONSE(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN),
    GENERAL_LINEAR_AD_ERROR(400),
    GENERAL_COMPANION_AD_ERROR(600),
    UNDEFINED_ERROR(AVMDLDataLoader.KeyIsMaxIpCountEachDomain);

    private final int CjQ;

    ZAy(int i7) {
        this.CjQ = i7;
    }

    public String ZAy() {
        return String.valueOf(this.CjQ);
    }
}
