package gb;

import K9.AbstractC0517a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3538b extends AbstractC0517a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32410c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3539c f32411d;

    public C3538b(C3539c c3539c) {
        this.f32411d = c3539c;
    }

    @Override // K9.AbstractC0517a
    public final void a() {
        int i7;
        Object[] objArr;
        do {
            i7 = this.f32410c + 1;
            this.f32410c = i7;
            objArr = this.f32411d.f32412a;
            if (i7 >= objArr.length) {
                break;
            }
        } while (objArr[i7] == null);
        if (i7 >= objArr.length) {
            this.f4866a = 2;
            return;
        }
        Object obj = objArr[i7];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f4867b = obj;
        this.f4866a = 1;
    }
}
