package com.example.shortsky.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/example/shortsky/model/PageModel;", "T", "", "hasMore", "", "models", "", "<init>", "(ZLjava/util/List;)V", "getHasMore", "()Z", "setHasMore", "(Z)V", "getModels", "()Ljava/util/List;", "setModels", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageModel<T> {
    private boolean hasMore;
    private List<? extends T> models;

    public PageModel(boolean z3, List<? extends T> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        this.hasMore = z3;
        this.models = models;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageModel copy$default(PageModel pageModel, boolean z3, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = pageModel.hasMore;
        }
        if ((i7 & 2) != 0) {
            list = pageModel.models;
        }
        return pageModel.copy(z3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<T> component2() {
        return this.models;
    }

    public final PageModel<T> copy(boolean hasMore, List<? extends T> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        return new PageModel<>(hasMore, models);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageModel)) {
            return false;
        }
        PageModel pageModel = (PageModel) other;
        return this.hasMore == pageModel.hasMore && Intrinsics.areEqual(this.models, pageModel.models);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<T> getModels() {
        return this.models;
    }

    public int hashCode() {
        return this.models.hashCode() + (Boolean.hashCode(this.hasMore) * 31);
    }

    public final void setHasMore(boolean z3) {
        this.hasMore = z3;
    }

    public final void setModels(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.models = list;
    }

    public String toString() {
        return "PageModel(hasMore=" + this.hasMore + ", models=" + this.models + ")";
    }
}
