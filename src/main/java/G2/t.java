package g2;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import dc.InterfaceC3339j;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class t extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f32210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f32211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, Ref.BooleanRef booleanRef) {
        super(0);
        this.f32210e = vVar;
        this.f32211f = booleanRef;
    }

    @Override // W9.a
    public final Object invoke() throws IOException {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        v vVar = this.f32210e;
        w zVar = vVar.f32215a;
        if (vVar.f32217c) {
            InterfaceC3339j interfaceC3339jL = zVar.l();
            if (interfaceC3339jL.N(0L, n.f32189b) || interfaceC3339jL.N(0L, n.f32188a)) {
                zVar = new z(U8.b.d(new m(zVar.l())), new x(vVar.f32216b.f35894a, 0), null);
            }
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(v.b(vVar, zVar), new s(objectRef, vVar, this.f32211f));
            Intrinsics.checkNotNullExpressionValue(drawableDecodeDrawable, "crossinline action: Imag…ction(info, source)\n    }");
            return drawableDecodeDrawable;
        } finally {
            ImageDecoder imageDecoderF = com.google.android.gms.internal.consent_sdk.a.f(objectRef.element);
            if (imageDecoderF != null) {
                imageDecoderF.close();
            }
            zVar.close();
        }
    }
}
