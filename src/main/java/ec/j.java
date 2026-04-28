package ec;

import J9.A;
import W9.p;
import dc.D;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f31667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f31668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f31669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D f31670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f31671i;
    public final /* synthetic */ Ref.LongRef j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Ref.BooleanRef booleanRef, long j, Ref.LongRef longRef, D d9, Ref.LongRef longRef2, Ref.LongRef longRef3) {
        super(2);
        this.f31667e = booleanRef;
        this.f31668f = j;
        this.f31669g = longRef;
        this.f31670h = d9;
        this.f31671i = longRef2;
        this.j = longRef3;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            Ref.BooleanRef booleanRef = this.f31667e;
            if (booleanRef.element) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            booleanRef.element = true;
            if (jLongValue < this.f31668f) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            Ref.LongRef longRef = this.f31669g;
            long jM = longRef.element;
            D d9 = this.f31670h;
            if (jM == 4294967295L) {
                jM = d9.m();
            }
            longRef.element = jM;
            Ref.LongRef longRef2 = this.f31671i;
            longRef2.element = longRef2.element == 4294967295L ? d9.m() : 0L;
            Ref.LongRef longRef3 = this.j;
            longRef3.element = longRef3.element == 4294967295L ? d9.m() : 0L;
        }
        return A.f4453a;
    }
}
