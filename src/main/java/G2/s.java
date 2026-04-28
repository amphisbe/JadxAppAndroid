package g2;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import q2.C4249f;

/* JADX INFO: loaded from: classes.dex */
public final class s implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f32207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f32208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f32209c;

    public s(Ref.ObjectRef objectRef, v vVar, Ref.BooleanRef booleanRef) {
        this.f32207a = objectRef;
        this.f32208b = vVar;
        this.f32209c = booleanRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onHeaderDecoded(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32207a.element = decoder;
        Size size = info.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        p2.l lVar = this.f32208b.f32216b;
        C4249f c4249f = lVar.f35897d;
        C4249f c4249f2 = C4249f.f36172c;
        int iB0 = Intrinsics.areEqual(c4249f, c4249f2) ? width : Yb.l.b0(c4249f.f36173a, lVar.f35898e);
        p2.l lVar2 = this.f32208b.f32216b;
        C4249f c4249f3 = lVar2.f35897d;
        int iB02 = Intrinsics.areEqual(c4249f3, c4249f2) ? height : Yb.l.b0(c4249f3.f36174b, lVar2.f35898e);
        if (width > 0 && height > 0 && (width != iB0 || height != iB02)) {
            double dB = I4.d.b(width, height, iB0, iB02, this.f32208b.f32216b.f35898e);
            Ref.BooleanRef booleanRef = this.f32209c;
            boolean z3 = dB < 1.0d;
            booleanRef.element = z3;
            if (z3 || !this.f32208b.f32216b.f35899f) {
                decoder.setTargetSize(M4.l.A(((double) width) * dB), M4.l.A(dB * ((double) height)));
            }
        }
        p2.l lVar3 = this.f32208b.f32216b;
        decoder.setAllocator(lVar3.f35895b == Bitmap.Config.HARDWARE ? 3 : 1);
        decoder.setMemorySizePolicy(!lVar3.f35900g ? 1 : 0);
        ColorSpace colorSpace = lVar3.f35896c;
        if (colorSpace != null) {
            decoder.setTargetColorSpace(colorSpace);
        }
        decoder.setUnpremultipliedRequired(!lVar3.f35901h);
        if (lVar3.f35903l.f35908a.get("coil#animated_transformation") != null) {
            throw new ClassCastException();
        }
        decoder.setPostProcessor(null);
    }
}
