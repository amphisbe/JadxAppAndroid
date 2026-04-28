package N0;

import A0.A;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import y0.Z;
import y0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends e0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f5868L = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f5869A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f5870B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f5871C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f5872D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f5873E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f5874F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f5875G;
    public final boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f5876I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final SparseArray f5877J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final SparseBooleanArray f5878K;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5879y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f5880z;

    static {
        new e(new f());
    }

    public e(f fVar) {
        super(fVar);
        this.f5880z = fVar.f5888u;
        this.f5869A = fVar.f5889v;
        this.f5870B = fVar.f5890w;
        this.f5871C = fVar.f5891x;
        this.f5872D = fVar.f5892y;
        this.f5873E = fVar.f5893z;
        this.f5874F = fVar.f5881A;
        this.f5879y = fVar.f5882B;
        this.f5875G = fVar.f5883C;
        this.H = fVar.f5884D;
        this.f5876I = fVar.f5885E;
        this.f5877J = fVar.f5886F;
        this.f5878K = fVar.f5887G;
    }

    @Override // y0.e0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (super.equals(eVar) && this.f5880z == eVar.f5880z && this.f5869A == eVar.f5869A && this.f5870B == eVar.f5870B && this.f5871C == eVar.f5871C && this.f5872D == eVar.f5872D && this.f5873E == eVar.f5873E && this.f5874F == eVar.f5874F && this.f5879y == eVar.f5879y && this.f5875G == eVar.f5875G && this.H == eVar.H && this.f5876I == eVar.f5876I) {
            SparseBooleanArray sparseBooleanArray = this.f5878K;
            int size = sparseBooleanArray.size();
            SparseBooleanArray sparseBooleanArray2 = eVar.f5878K;
            if (sparseBooleanArray2.size() == size) {
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        SparseArray sparseArray = this.f5877J;
                        int size2 = sparseArray.size();
                        SparseArray sparseArray2 = eVar.f5877J;
                        if (sparseArray2.size() == size2) {
                            for (int i9 = 0; i9 < size2; i9++) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i9));
                                if (iIndexOfKey >= 0) {
                                    Map map = (Map) sparseArray.valueAt(i9);
                                    Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                    if (map2.size() == map.size()) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            Z z3 = (Z) entry.getKey();
                                            if (!map2.containsKey(z3) || !A.a(entry.getValue(), map2.get(z3))) {
                                            }
                                        }
                                    }
                                }
                            }
                            return true;
                        }
                    } else {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i7)) < 0) {
                            break;
                        }
                        i7++;
                    }
                }
            }
        }
        return false;
    }

    @Override // y0.e0
    public final int hashCode() {
        return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f5880z ? 1 : 0)) * 31) + (this.f5869A ? 1 : 0)) * 31) + (this.f5870B ? 1 : 0)) * 31) + (this.f5871C ? 1 : 0)) * 31) + (this.f5872D ? 1 : 0)) * 31) + (this.f5873E ? 1 : 0)) * 31) + (this.f5874F ? 1 : 0)) * 31) + this.f5879y) * 31) + (this.f5875G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.f5876I ? 1 : 0);
    }
}
