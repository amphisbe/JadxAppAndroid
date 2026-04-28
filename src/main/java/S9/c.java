package s9;

import F0.C0470q;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import b6.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f37283i = new ArrayList();
    public boolean j;
    public C0470q k;

    public abstract void a(d dVar, Object obj);

    public d b(ViewGroup viewGroup, View view) {
        return new d(view);
    }

    public abstract int c();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!this.j || this.f37283i.size() <= 1) {
            return this.f37283i.size();
        }
        return 1000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i7) {
        com.bumptech.glide.e.s(i7, this.f37283i.size());
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        Object obj = this.f37283i.get(com.bumptech.glide.e.s(i7, this.f37283i.size()));
        this.f37283i.size();
        a((d) viewHolder, obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(c(), viewGroup, false);
        d dVarB = b(viewGroup, viewInflate);
        viewInflate.setOnClickListener(new g(2, this, dVarB));
        return dVarB;
    }
}
