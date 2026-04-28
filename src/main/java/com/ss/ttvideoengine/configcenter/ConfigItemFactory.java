package com.ss.ttvideoengine.configcenter;

import androidx.annotation.Nullable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigItemFactory {
    private static final String TAG = "ConfigItemFactory";

    public static boolean isCommonPlayerOption(int i7) {
        return i7 >= 40000 && i7 < 50000;
    }

    @Nullable
    public ConfigItem createFloatOption(int i7, float f5) {
        if (isCommonPlayerOption(i7)) {
            return new PlayerConfigItem(i7, Float.valueOf(f5), 3);
        }
        switch (i7) {
            case 325:
                return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN, Float.valueOf(f5), 3, -1);
            case 326:
                return new PlayerConfigItem(304, Float.valueOf(f5), 3, -1);
            case 327:
                return new PlayerConfigItem(305, Float.valueOf(f5), 3, -1);
            case 328:
                return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, Float.valueOf(f5), 3, -1);
            default:
                switch (i7) {
                    case 344:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, Float.valueOf(f5), 3, -1);
                    case 345:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, Float.valueOf(f5), 3, -1);
                    case 346:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, Float.valueOf(f5), 3, -1);
                    case 347:
                        break;
                    case 348:
                        return new PlayerConfigItem(1151, Float.valueOf(f5), 3, -1);
                    case 349:
                        return new PlayerConfigItem(1152, Float.valueOf(f5), 3, -1);
                    case TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG /* 350 */:
                        return new PlayerConfigItem(1153, Float.valueOf(f5), 3, -1);
                    case 351:
                        return new PlayerConfigItem(1154, Float.valueOf(f5), 3, -1);
                    case 352:
                        return new PlayerConfigItem(1155, Float.valueOf(f5), 3, -1);
                    case 353:
                        return new PlayerConfigItem(1156, Float.valueOf(f5), 3, -1);
                    case 354:
                        return new PlayerConfigItem(1157, Float.valueOf(f5), 3, -1);
                    default:
                        switch (i7) {
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER /* 527 */:
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER /* 528 */:
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER /* 529 */:
                                break;
                            default:
                                TTVideoEngineLog.w(TAG, "unknown option key: " + i7 + ", value: " + f5);
                                return null;
                        }
                        break;
                }
                return new EngineConfigItem(i7, Float.valueOf(f5), 3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0cbf  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0ded  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0ded A[FALL_THROUGH] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.configcenter.ConfigItem createIntOption(int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 4966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.configcenter.ConfigItemFactory.createIntOption(int, int):com.ss.ttvideoengine.configcenter.ConfigItem");
    }

    @Nullable
    public ConfigItem createLongOption(int i7, long j) {
        if (isCommonPlayerOption(i7)) {
            return new PlayerConfigItem(i7, Long.valueOf(j), 2);
        }
        if (i7 == 709) {
            return new PlayerConfigItem(668, Long.valueOf(j), 2);
        }
        TTVideoEngineLog.w(TAG, "unknown option key: " + i7 + ", value: " + j);
        return null;
    }

    @Nullable
    public ConfigItem createStringOption(int i7, String str) {
        if (isCommonPlayerOption(i7)) {
            return new PlayerConfigItem(i7, str, 4);
        }
        if (i7 == 355) {
            return new PlayerConfigItem(1158, str, 4, -1);
        }
        if (i7 != 531) {
            if (i7 == 662) {
                return new PlayerConfigItem(202, str, 4, -1);
            }
            if (i7 != 1000) {
                if (i7 == 360) {
                    return new PlayerConfigItem(1161, str, 4, -1);
                }
                if (i7 == 361) {
                    return new PlayerConfigItem(1162, str, 4, -1);
                }
                switch (i7) {
                    case 538:
                    case 539:
                    case 540:
                        break;
                    default:
                        switch (i7) {
                            case 545:
                            case 546:
                            case 547:
                                break;
                            default:
                                switch (i7) {
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_LOAD_CONFIG /* 1410 */:
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG /* 1411 */:
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_BUFFER_CONFIG /* 1412 */:
                                        break;
                                    default:
                                        TTVideoEngineLog.w(TAG, "unknown option key: " + i7 + ", value: " + str);
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
        }
        return new EngineConfigItem(i7, str, 4);
    }
}
