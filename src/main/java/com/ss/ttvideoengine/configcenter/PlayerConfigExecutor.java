package com.ss.ttvideoengine.configcenter;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.utils.TTVideoEngineInternalLog;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class PlayerConfigExecutor {
    public static final PlayerConfigExecutor EMPTY = new PlayerConfigExecutor();
    private static final String TAG = "PlayerConfigExecutor";
    private boolean mEnableOptionArray;
    private MediaPlayer mMediaPlayer;

    public PlayerConfigExecutor() {
    }

    private void executeUsingArray(Map<Integer, ConfigItem> map, int i7) {
        if (map == null || map.isEmpty()) {
            return;
        }
        int[] iArr = new int[map.size()];
        int[] iArr2 = new int[map.size()];
        int i9 = 0;
        for (ConfigItem configItem : map.values()) {
            if (configItem.moduleType == 1 && ((PlayerConfigItem) configItem).batchExecuteStage == i7) {
                int i10 = configItem.valueType;
                if (i10 == 1) {
                    iArr[i9] = configItem.configKey;
                    iArr2[i9] = ((Integer) configItem.itemValue).intValue();
                    i9++;
                } else if (i10 == 2) {
                    MediaPlayer mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer != null) {
                        mediaPlayer.setLongOption(configItem.configKey, ((Long) configItem.itemValue).longValue());
                    }
                } else if (i10 == 3) {
                    MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.setFloatOption(configItem.configKey, ((Float) configItem.itemValue).floatValue());
                    }
                } else if (i10 != 4) {
                    TTVideoEngineInternalLog.e(TAG, "unknown value type");
                } else {
                    MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                    if (mediaPlayer3 != null) {
                        mediaPlayer3.setStringOption(configItem.configKey, (String) configItem.itemValue);
                    }
                }
            }
        }
        if (i9 > 0) {
            this.mMediaPlayer.setIntOptionArray(Arrays.copyOf(iArr, i9), Arrays.copyOf(iArr2, i9));
        }
    }

    public void execute(Map<Integer, ConfigItem> map, int i7) {
        if (this.mEnableOptionArray) {
            executeUsingArray(map, i7);
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        for (ConfigItem configItem : map.values()) {
            if (configItem.moduleType == 1 && ((PlayerConfigItem) configItem).batchExecuteStage == i7) {
                execute(configItem.valueType, configItem.configKey, configItem.itemValue);
            }
        }
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.mMediaPlayer = mediaPlayer;
    }

    public PlayerConfigExecutor(boolean z3) {
        this.mEnableOptionArray = z3;
    }

    public void execute(ConfigItem configItem) {
        if (configItem == null || configItem.moduleType != 1) {
            return;
        }
        execute(configItem.valueType, configItem.configKey, configItem.itemValue);
    }

    public void execute(int i7, int i9, Object obj) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        if (i7 == 1) {
            mediaPlayer.setIntOption(i9, ((Integer) obj).intValue());
            return;
        }
        if (i7 == 2) {
            mediaPlayer.setLongOption(i9, ((Long) obj).longValue());
            return;
        }
        if (i7 == 3) {
            mediaPlayer.setFloatOption(i9, ((Float) obj).floatValue());
        } else if (i7 != 4) {
            TTVideoEngineInternalLog.e(TAG, "unknown value type");
        } else {
            mediaPlayer.setStringOption(i9, (String) obj);
        }
    }
}
