package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class RepeatModeUtil {
    public static final int REPEAT_TOGGLE_MODE_ALL = 2;
    public static final int REPEAT_TOGGLE_MODE_NONE = 0;
    public static final int REPEAT_TOGGLE_MODE_ONE = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatToggleModes {
    }

    private RepeatModeUtil() {
    }

    public static int getNextRepeatMode(int i7, int i9) {
        for (int i10 = 1; i10 <= 2; i10++) {
            int i11 = (i7 + i10) % 3;
            if (isRepeatModeEnabled(i11, i9)) {
                return i11;
            }
        }
        return i7;
    }

    public static boolean isRepeatModeEnabled(int i7, int i9) {
        if (i7 != 0) {
            return i7 != 1 ? i7 == 2 && (i9 & 2) != 0 : (i9 & 1) != 0;
        }
        return true;
    }
}
