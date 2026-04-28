package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;

/* JADX INFO: loaded from: classes3.dex */
final class Cea708Cue extends Cue implements Comparable<Cea708Cue> {
    public static final int PRIORITY_UNSET = -1;
    public final int priority;

    public Cea708Cue(CharSequence charSequence, Layout.Alignment alignment, float f5, int i7, int i9, float f10, int i10, float f11, boolean z3, int i11, int i12) {
        super(charSequence, alignment, f5, i7, i9, f10, i10, f11, z3, i11);
        this.priority = i12;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull Cea708Cue cea708Cue) {
        int i7 = cea708Cue.priority;
        int i9 = this.priority;
        if (i7 < i9) {
            return -1;
        }
        return i7 > i9 ? 1 : 0;
    }
}
