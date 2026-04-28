package com.ss.ttvideoengine.abr;

import com.bytedance.vcloud.abrmodule.ISegmentItem;
import com.ss.ttvideoengine.utils.TTHelper;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class SegmentItem implements ISegmentItem {
    private static final String PLAYER_SIDX_ITEM_NAME = "com.ss.ttm.player.SidxListObject$SidxItem";
    private static boolean loadClassFailed = false;
    private static Method sidxItemGetDuration;
    private static Method sidxItemGetIndex;
    private static Method sidxItemGetOffset;
    private static Method sidxItemGetSize;
    private static Method sidxItemGetTimeStamp;
    private static Class<?> sidxItemObjectClass;
    private boolean loadObjectSucceed;
    private Long mDuration;
    private Integer mIndex;
    private Long mOffset;
    private Long mSize;
    private Long mTimeStamp;
    private Object playerSidxItem;

    public SegmentItem(Object obj) {
        this.loadObjectSucceed = false;
        this.playerSidxItem = obj;
        Class<?> cls = sidxItemObjectClass;
        if (cls == null && !loadClassFailed) {
            try {
                Class<?> clzUsingPluginLoader = TTHelper.getClzUsingPluginLoader(200, PLAYER_SIDX_ITEM_NAME);
                sidxItemObjectClass = clzUsingPluginLoader;
                sidxItemGetIndex = clzUsingPluginLoader.getMethod("getIndex", null);
                sidxItemGetOffset = sidxItemObjectClass.getMethod("getOffset", null);
                sidxItemGetTimeStamp = sidxItemObjectClass.getMethod("getTimestamp", null);
                sidxItemGetDuration = sidxItemObjectClass.getMethod("getDuration", null);
                sidxItemGetSize = sidxItemObjectClass.getMethod("getSize", null);
            } catch (Exception unused) {
                this.playerSidxItem = null;
                loadClassFailed = true;
            }
        } else if (cls == null) {
            this.playerSidxItem = null;
        }
        Object obj2 = this.playerSidxItem;
        if (obj2 == null || !obj2.getClass().equals(sidxItemObjectClass)) {
            return;
        }
        this.loadObjectSucceed = true;
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
    public long getDuration() {
        Method method;
        Long l9 = this.mDuration;
        if (l9 != null) {
            return l9.longValue();
        }
        if (!this.loadObjectSucceed || (method = sidxItemGetDuration) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) method.invoke(this.playerSidxItem, null);
            this.mDuration = l10;
            return l10.longValue();
        } catch (Exception unused) {
            this.mDuration = -1L;
            return -1L;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
    public int getIndex() {
        Method method;
        Integer num = this.mIndex;
        if (num != null) {
            return num.intValue();
        }
        if (!this.loadObjectSucceed || (method = sidxItemGetIndex) == null) {
            return -1;
        }
        try {
            Integer num2 = (Integer) method.invoke(this.playerSidxItem, null);
            this.mIndex = num2;
            return num2.intValue();
        } catch (Exception unused) {
            this.mIndex = -1;
            return -1;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
    public long getOffset() {
        Method method;
        Long l9 = this.mOffset;
        if (l9 != null) {
            return l9.longValue();
        }
        if (!this.loadObjectSucceed || (method = sidxItemGetOffset) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) method.invoke(this.playerSidxItem, null);
            this.mOffset = l10;
            return l10.longValue();
        } catch (Exception unused) {
            this.mOffset = -1L;
            return -1L;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
    public long getSize() {
        Method method;
        Long l9 = this.mSize;
        if (l9 != null) {
            return l9.longValue();
        }
        if (!this.loadObjectSucceed || (method = sidxItemGetSize) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) method.invoke(this.playerSidxItem, null);
            this.mSize = l10;
            return l10.longValue();
        } catch (Exception unused) {
            this.mSize = -1L;
            return -1L;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
    public long getTimestamp() {
        Method method;
        Long l9 = this.mTimeStamp;
        if (l9 != null) {
            return l9.longValue();
        }
        if (!this.loadObjectSucceed || (method = sidxItemGetTimeStamp) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) method.invoke(this.playerSidxItem, null);
            this.mTimeStamp = l10;
            return l10.longValue();
        } catch (Exception unused) {
            this.mTimeStamp = -1L;
            return -1L;
        }
    }
}
