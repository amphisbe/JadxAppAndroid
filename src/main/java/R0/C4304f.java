package r0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: renamed from: r0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4304f extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f36589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4302d f36590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36591e = true;

    public C4304f(TextView textView) {
        this.f36589c = textView;
        this.f36590d = new C4302d(textView);
    }

    @Override // android.support.v4.media.session.a
    public final boolean E() {
        return this.f36591e;
    }

    @Override // android.support.v4.media.session.a
    public final void N(boolean z3) {
        if (z3) {
            V();
        }
    }

    @Override // android.support.v4.media.session.a
    public final void O(boolean z3) {
        this.f36591e = z3;
        V();
        TextView textView = this.f36589c;
        textView.setFilters(w(textView.getFilters()));
    }

    public final void V() {
        TextView textView = this.f36589c;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.f36591e) {
            if (!(transformationMethod instanceof C4308j) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new C4308j(transformationMethod);
            }
        } else if (transformationMethod instanceof C4308j) {
            transformationMethod = ((C4308j) transformationMethod).f36597a;
        }
        textView.setTransformationMethod(transformationMethod);
    }

    @Override // android.support.v4.media.session.a
    public final InputFilter[] w(InputFilter[] inputFilterArr) {
        if (!this.f36591e) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i7 = 0; i7 < inputFilterArr.length; i7++) {
                InputFilter inputFilter = inputFilterArr[i7];
                if (inputFilter instanceof C4302d) {
                    sparseArray.put(i7, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (sparseArray.indexOfKey(i10) < 0) {
                    inputFilterArr2[i9] = inputFilterArr[i10];
                    i9++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i11 = 0;
        while (true) {
            C4302d c4302d = this.f36590d;
            if (i11 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c4302d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i11] == c4302d) {
                return inputFilterArr;
            }
            i11++;
        }
    }
}
