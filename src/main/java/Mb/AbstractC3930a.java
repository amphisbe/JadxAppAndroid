package mb;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3930a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f34522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f34523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f34524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Charset f34525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Charset f34526e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f34522a = charsetForName;
        Intrinsics.checkNotNullExpressionValue(Charset.forName(C.UTF16_NAME), "forName(...)");
        Intrinsics.checkNotNullExpressionValue(Charset.forName("UTF-16BE"), "forName(...)");
        Intrinsics.checkNotNullExpressionValue(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName(C.ASCII_NAME);
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        f34523b = charsetForName2;
        Charset charsetForName3 = Charset.forName("ISO-8859-1");
        Intrinsics.checkNotNullExpressionValue(charsetForName3, "forName(...)");
        f34524c = charsetForName3;
    }
}
