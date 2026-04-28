package mb;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34557c;

    public /* synthetic */ s(int i7, Object obj, boolean z3) {
        this.f34555a = i7;
        this.f34557c = obj;
        this.f34556b = z3;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = this.f34555a;
        CharSequence DelimitedRangesSequence = (CharSequence) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i7) {
            case 0:
                Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iQ = u.Q(DelimitedRangesSequence, (char[]) this.f34557c, iIntValue, this.f34556b);
                if (iQ < 0) {
                    return null;
                }
                return new J9.j(Integer.valueOf(iQ), 1);
            default:
                Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                J9.j jVarK = u.K(DelimitedRangesSequence, (List) this.f34557c, iIntValue, this.f34556b);
                if (jVarK == null) {
                    return null;
                }
                return new J9.j(jVarK.f4471a, Integer.valueOf(((String) jVarK.f4472b).length()));
        }
    }
}
