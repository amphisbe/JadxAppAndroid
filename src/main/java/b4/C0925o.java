package b4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.SectionIndexModel;
import com.example.shortsky.model.SectionPageModel;
import h0.AbstractC3574m;
import java.util.List;

/* JADX INFO: renamed from: b4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0925o extends AbstractC0921n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11449t;

    public C0925o(View view) {
        super((RecyclerView) AbstractC3574m.f(view, 1, null)[0], view);
        this.f11449t = -1L;
        this.f11423r.setTag(null);
        v(view);
        synchronized (this) {
            this.f11449t = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11449t;
            this.f11449t = 0L;
        }
        SectionPageModel sectionPageModel = this.f11424s;
        long j9 = j & 3;
        List<SectionIndexModel> list = (j9 == 0 || sectionPageModel == null) ? null : sectionPageModel.getList();
        if (j9 != 0) {
            Q3.b.a(this.f11423r, list);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11449t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        this.f11424s = (SectionPageModel) obj;
        synchronized (this) {
            this.f11449t |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
