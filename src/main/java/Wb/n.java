package Wb;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8195e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f8196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f8198h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, q qVar, int i7, List list) {
        super(str, true);
        this.f8196f = qVar;
        this.f8197g = i7;
        this.f8198h = list;
    }

    @Override // Sb.a
    public final long a() {
        switch (this.f8195e) {
            case 0:
                B b8 = this.f8196f.k;
                List responseHeaders = this.f8198h;
                b8.getClass();
                Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
                try {
                    this.f8196f.f8227w.i(this.f8197g, EnumC0635b.CANCEL);
                    synchronized (this.f8196f) {
                        this.f8196f.f8229y.remove(Integer.valueOf(this.f8197g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                B b10 = this.f8196f.k;
                List requestHeaders = this.f8198h;
                b10.getClass();
                Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
                try {
                    this.f8196f.f8227w.i(this.f8197g, EnumC0635b.CANCEL);
                    synchronized (this.f8196f) {
                        this.f8196f.f8229y.remove(Integer.valueOf(this.f8197g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, q qVar, int i7, List list, boolean z3) {
        super(str, true);
        this.f8196f = qVar;
        this.f8197g = i7;
        this.f8198h = list;
    }
}
