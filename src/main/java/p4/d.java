package P4;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f6341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f6342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f6343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f6344h;

    public d(String useCase, String assetUri, String str, int i7, float[] fArr) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(assetUri, "assetUri");
        this.f6337a = useCase;
        this.f6338b = assetUri;
        this.f6339c = str;
        this.f6340d = i7;
        this.f6341e = fArr;
    }
}
