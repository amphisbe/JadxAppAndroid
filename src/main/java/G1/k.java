package g1;

import R0.E;
import R0.F;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f32090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f32092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f32093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32094e;

    public k(o oVar, r rVar, E e2) {
        this.f32090a = oVar;
        this.f32091b = rVar;
        this.f32092c = e2;
        this.f32093d = MimeTypes.AUDIO_TRUEHD.equals(oVar.f32127f.f39178l) ? new F() : null;
    }
}
