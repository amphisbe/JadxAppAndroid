package g4;

import E4.b0;
import J9.A;
import b4.AbstractC0897h;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer;
import com.aliyun.player.nativeclass.PlayerConfig;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f32265a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, N9.d dVar) {
        super(2, dVar);
        this.f32265a = lVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f32265a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        fVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        PlayerConfig config;
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        c cVar = l.f32274T;
        l lVar = this.f32265a;
        lVar.getClass();
        try {
            AliPlayer aliPlayer = lVar.f32282N;
            if (aliPlayer != null) {
                aliPlayer.releaseAsync();
            }
            lVar.f32282N = null;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        AliPlayer aliPlayerCreateAliPlayer = AliPlayerFactory.createAliPlayer(com.example.shortsky.b.a());
        b0 b0Var = b0.f2232a;
        aliPlayerCreateAliPlayer.setTraceId(b0.f());
        lVar.f32282N = aliPlayerCreateAliPlayer;
        ((AbstractC0897h) lVar.m()).f11265x.setSurfaceTextureListener(new h(lVar));
        AliPlayer aliPlayer2 = lVar.f32282N;
        if (aliPlayer2 != null && (config = aliPlayer2.getConfig()) != null) {
            config.mNetworkRetryCount = 2;
            AliPlayer aliPlayer3 = lVar.f32282N;
            if (aliPlayer3 != null) {
                aliPlayer3.setConfig(config);
            }
        }
        AliPlayer aliPlayer4 = lVar.f32282N;
        if (aliPlayer4 != null) {
            aliPlayer4.setAutoPlay(false);
        }
        AliPlayer aliPlayer5 = lVar.f32282N;
        if (aliPlayer5 != null) {
            aliPlayer5.setLoop(false);
        }
        AliPlayer aliPlayer6 = lVar.f32282N;
        if (aliPlayer6 != null) {
            aliPlayer6.setScaleMode(IPlayer.ScaleMode.SCALE_ASPECT_FILL);
        }
        AliPlayer aliPlayer7 = lVar.f32282N;
        if (aliPlayer7 != null) {
            aliPlayer7.setOnErrorListener(new b(lVar));
        }
        AliPlayer aliPlayer8 = lVar.f32282N;
        if (aliPlayer8 != null) {
            aliPlayer8.setOnPreparedListener(new b(lVar));
        }
        AliPlayer aliPlayer9 = lVar.f32282N;
        if (aliPlayer9 != null) {
            aliPlayer9.setOnInfoListener(new b(lVar));
        }
        AliPlayer aliPlayer10 = lVar.f32282N;
        if (aliPlayer10 != null) {
            aliPlayer10.setOnStateChangedListener(new b(lVar));
        }
        AliPlayer aliPlayer11 = lVar.f32282N;
        if (aliPlayer11 != null) {
            aliPlayer11.setOnLoadingStatusListener(new i(lVar));
        }
        return A.f4453a;
    }
}
