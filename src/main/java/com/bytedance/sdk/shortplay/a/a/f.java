package com.bytedance.sdk.shortplay.a.a;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends RecyclerView.Adapter<e> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PSSDK.DetailPageConfig f18707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f18708d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f18711g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f18705a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<e> f18706b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18709e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f18710f = true;

    public f(ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, h hVar) {
        this.f18707c = detailPageConfig;
        this.f18711g = hVar;
        a(shortPlay);
    }

    public final int a(int i7) {
        if (i7 <= 0) {
            return -1;
        }
        for (int i9 = i7 - 1; i9 < this.f18705a.size(); i9++) {
            c cVar = this.f18705a.get(i9);
            if ((cVar instanceof d) && ((d) cVar).f18704a.f18879b.index == i7) {
                return i9;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f18705a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i7) {
        return this.f18705a.get(i7).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i7) {
        e gVar;
        if (i7 == 2) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(-16777216);
            gVar = new a(frameLayout);
        } else {
            gVar = new g(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pssdk_play_detail_item, viewGroup, false), this, this.f18707c, this.f18711g);
        }
        this.f18706b.add(gVar);
        return gVar;
    }

    @Nullable
    public final i a() {
        e eVar = this.f18708d;
        if (eVar != null) {
            return eVar.h();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i7, @NonNull List list) {
        e eVar = (e) viewHolder;
        if (list == null || list.isEmpty()) {
            onBindViewHolder(eVar, i7);
        } else {
            eVar.a(this.f18705a.get(i7), list.get(0));
        }
    }

    public final void a(float f5) {
        e eVar = this.f18708d;
        if (eVar != null) {
            eVar.a(f5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull e eVar, int i7) {
        eVar.a(this.f18705a.get(i7), null);
        if (i7 == this.f18709e) {
            eVar.a();
            this.f18708d = eVar;
        }
    }

    public final void a(ShortPlay shortPlay) {
        this.f18705a.clear();
        if (this.f18707c.playSingleItem) {
            ArrayList<EpisodeData> arrayList = shortPlay.episodes;
            if (arrayList != null) {
                Iterator<EpisodeData> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EpisodeData next = it.next();
                    if (next.index == this.f18707c.startPlayIndex) {
                        this.f18705a.add(new d(shortPlay, next));
                        break;
                    }
                }
            }
            if (this.f18705a.isEmpty()) {
                this.f18705a.add(new d(shortPlay, new EpisodeData(this.f18707c.startPlayIndex)));
                return;
            }
            return;
        }
        for (int i7 = 1; i7 <= shortPlay.total; i7++) {
            this.f18705a.add(new d(shortPlay, new EpisodeData(i7)));
        }
        ArrayList<EpisodeData> arrayList2 = shortPlay.episodes;
        if (arrayList2 != null) {
            for (EpisodeData episodeData : arrayList2) {
                int i9 = episodeData.index;
                if (i9 > 0 && i9 <= this.f18705a.size()) {
                    ((d) this.f18705a.get(i9 - 1)).f18704a.f18879b = episodeData;
                }
            }
        }
    }

    public final void a(boolean z3) {
        if (z3 == this.f18710f) {
            return;
        }
        this.f18710f = z3;
        e eVar = this.f18708d;
        if (eVar instanceof g) {
            ((g) eVar).b(z3);
        }
    }
}
