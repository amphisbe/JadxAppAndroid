package com.vungle.ads.internal.network.converters;

import Fb.AbstractC0478b;
import Fb.f;
import J9.A;
import Pb.b0;
import W9.l;
import a.AbstractC0687a;
import androidx.exifinterface.media.ExifInterface;
import ba.InterfaceC0984A;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \f*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/vungle/ads/internal/network/converters/JsonConverter;", ExifInterface.LONGITUDE_EAST, "Lcom/vungle/ads/internal/network/converters/Converter;", "LPb/b0;", "Lba/A;", "kType", "<init>", "(Lba/A;)V", "responseBody", "convert", "(LPb/b0;)Ljava/lang/Object;", "Lba/A;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonConverter<E> implements Converter<b0, E> {
    private static final AbstractC0478b json = AbstractC0687a.a(new l() { // from class: com.vungle.ads.internal.network.converters.JsonConverter$Companion$json$1
        @Override // W9.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f) obj);
            return A.f4453a;
        }

        public final void invoke(f Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.f3092c = true;
            Json.f3090a = true;
            Json.f3091b = false;
            Json.f3094e = true;
        }
    });
    private final InterfaceC0984A kType;

    public JsonConverter(InterfaceC0984A kType) {
        Intrinsics.checkNotNullParameter(kType, "kType");
        this.kType = kType;
    }

    @Override // com.vungle.ads.internal.network.converters.Converter
    public E convert(b0 responseBody) throws IOException {
        if (responseBody != null) {
            try {
                String strString = responseBody.string();
                if (strString != null) {
                    E e2 = (E) json.a(M4.l.C(AbstractC0478b.f3080d.f3082b, this.kType), strString);
                    u0.e(responseBody, null);
                    return e2;
                }
            } finally {
            }
        }
        u0.e(responseBody, null);
        return null;
    }
}
