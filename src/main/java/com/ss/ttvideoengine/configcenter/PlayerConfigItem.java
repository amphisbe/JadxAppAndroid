package com.ss.ttvideoengine.configcenter;

/* JADX INFO: loaded from: classes4.dex */
public class PlayerConfigItem extends ConfigItem {
    public static final int STAGE_NONE = -1;
    public static final int STAGE_PLAYER_CREATE = 0;
    public static final int STAGE_PLAYER_REUSE = 1;
    protected int batchExecuteStage;

    public PlayerConfigItem(int i7, Object obj, int i9) {
        super(i7, obj, 0, i9, 1);
        this.batchExecuteStage = 0;
    }

    public PlayerConfigItem(int i7, Object obj, int i9, int i10) {
        super(i7, obj, 0, i9, 1);
        this.batchExecuteStage = i10;
    }
}
