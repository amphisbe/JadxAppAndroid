package J0;

import A0.A;
import F0.C0464k;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P0.g f4186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f4187c;

    public /* synthetic */ a(l lVar, P0.g gVar, int i7) {
        this.f4185a = i7;
        this.f4187c = lVar;
        this.f4186b = gVar;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j9) {
        switch (this.f4185a) {
            case 0:
                ((c) this.f4187c).getClass();
                P0.g gVar = this.f4186b;
                gVar.getClass();
                if (A.f7a < 30) {
                    Handler handler = gVar.f6203a;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    P0.h hVar = gVar.f6204b;
                    if (gVar == hVar.f6241k1) {
                        if (j == Long.MAX_VALUE) {
                            hVar.f4302w0 = true;
                        } else {
                            try {
                                hVar.j0(j);
                                hVar.r0();
                                hVar.f4306y0.getClass();
                                hVar.q0();
                                hVar.T(j);
                            } catch (C0464k e2) {
                                hVar.f4304x0 = e2;
                                return;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                ((com.facebook.applinks.a) this.f4187c).getClass();
                P0.g gVar2 = this.f4186b;
                gVar2.getClass();
                if (A.f7a < 30) {
                    Handler handler2 = gVar2.f6203a;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                } else {
                    P0.h hVar2 = gVar2.f6204b;
                    if (gVar2 == hVar2.f6241k1) {
                        if (j == Long.MAX_VALUE) {
                            hVar2.f4302w0 = true;
                        } else {
                            try {
                                hVar2.j0(j);
                                hVar2.r0();
                                hVar2.f4306y0.getClass();
                                hVar2.q0();
                                hVar2.T(j);
                            } catch (C0464k e10) {
                                hVar2.f4304x0 = e10;
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
