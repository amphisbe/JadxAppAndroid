package Fb;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements W9.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f3116f = new l(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f3117g = new l(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3118e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i7, int i9) {
        super(i7);
        this.f3118e = i9;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f3118e) {
            case 0:
                Cb.a buildSerialDescriptor = (Cb.a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                Cb.a.a(buildSerialDescriptor, "JsonPrimitive", new n(k.f3111f));
                Cb.a.a(buildSerialDescriptor, "JsonNull", new n(k.f3112g));
                Cb.a.a(buildSerialDescriptor, "JsonLiteral", new n(k.f3113h));
                Cb.a.a(buildSerialDescriptor, "JsonObject", new n(k.f3114i));
                Cb.a.a(buildSerialDescriptor, "JsonArray", new n(k.j));
                return J9.A.f4453a;
            default:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
                String str = (String) entry.getKey();
                j jVar = (j) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                Gb.z.a(str, sb2);
                sb2.append(':');
                sb2.append(jVar);
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return string;
        }
    }
}
