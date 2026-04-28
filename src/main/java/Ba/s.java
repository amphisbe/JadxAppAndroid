package Ba;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static final s k = new s(false, false, false, false, false, new s(false, false, false, false, false, null, false, null, null, false, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD), false, null, null, false, 988);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f635i;
    public final boolean j;

    public s(boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, s sVar, boolean z13, s sVar2, s sVar3, boolean z14, int i7) {
        z3 = (i7 & 1) != 0 ? true : z3;
        z7 = (i7 & 2) != 0 ? true : z7;
        z10 = (i7 & 4) != 0 ? false : z10;
        z11 = (i7 & 8) != 0 ? false : z11;
        z12 = (i7 & 16) != 0 ? false : z12;
        sVar = (i7 & 32) != 0 ? null : sVar;
        z13 = (i7 & 64) != 0 ? true : z13;
        sVar2 = (i7 & 128) != 0 ? sVar : sVar2;
        sVar3 = (i7 & 256) != 0 ? sVar : sVar3;
        z14 = (i7 & 512) != 0 ? false : z14;
        this.f627a = z3;
        this.f628b = z7;
        this.f629c = z10;
        this.f630d = z11;
        this.f631e = z12;
        this.f632f = sVar;
        this.f633g = z13;
        this.f634h = sVar2;
        this.f635i = sVar3;
        this.j = z14;
    }
}
