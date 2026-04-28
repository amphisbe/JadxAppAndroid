package L2;

import K2.i;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.f;
import com.bumptech.glide.load.data.g;
import com.bumptech.glide.load.data.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5304a;

    @Override // com.bumptech.glide.load.data.f
    public final g a(Object obj) {
        switch (this.f5304a) {
            case 0:
                return new i((ByteBuffer) obj, 2);
            case 1:
                return new h(obj);
            default:
                return new h((ParcelFileDescriptor) obj);
        }
    }

    @Override // com.bumptech.glide.load.data.f
    public final Class b() {
        switch (this.f5304a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }
}
