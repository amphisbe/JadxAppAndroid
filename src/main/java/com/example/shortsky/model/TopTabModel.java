package com.example.shortsky.model;

import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ4\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Lcom/example/shortsky/model/TopTabModel;", "Lh0/a;", "", "name", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "createFragment", ITTVideoEngineEventSource.KEY_TAG, "<init>", "(Ljava/lang/String;LW9/a;Ljava/lang/String;)V", "", "isShowTag", "()Z", "component1", "()Ljava/lang/String;", "component2", "()LW9/a;", "component3", "copy", "(Ljava/lang/String;LW9/a;Ljava/lang/String;)Lcom/example/shortsky/model/TopTabModel;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "LW9/a;", "getCreateFragment", "getTag", "setTag", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TopTabModel extends AbstractC3562a {
    private final W9.a createFragment;
    private String name;
    private String tag;

    public /* synthetic */ TopTabModel(String str, W9.a aVar, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aVar, (i7 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ TopTabModel copy$default(TopTabModel topTabModel, String str, W9.a aVar, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = topTabModel.name;
        }
        if ((i7 & 2) != 0) {
            aVar = topTabModel.createFragment;
        }
        if ((i7 & 4) != 0) {
            str2 = topTabModel.tag;
        }
        return topTabModel.copy(str, aVar, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final W9.a getCreateFragment() {
        return this.createFragment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final TopTabModel copy(String name, W9.a createFragment, String tag) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createFragment, "createFragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new TopTabModel(name, createFragment, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopTabModel)) {
            return false;
        }
        TopTabModel topTabModel = (TopTabModel) other;
        return Intrinsics.areEqual(this.name, topTabModel.name) && Intrinsics.areEqual(this.createFragment, topTabModel.createFragment) && Intrinsics.areEqual(this.tag, topTabModel.tag);
    }

    public final W9.a getCreateFragment() {
        return this.createFragment;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return this.tag.hashCode() + ((this.createFragment.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public final boolean isShowTag() {
        return this.tag.length() > 0;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public String toString() {
        String str = this.name;
        W9.a aVar = this.createFragment;
        String str2 = this.tag;
        StringBuilder sb2 = new StringBuilder("TopTabModel(name=");
        sb2.append(str);
        sb2.append(", createFragment=");
        sb2.append(aVar);
        sb2.append(", tag=");
        return e.i(sb2, str2, ")");
    }

    public TopTabModel(String name, W9.a createFragment, String tag) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createFragment, "createFragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.name = name;
        this.createFragment = createFragment;
        this.tag = tag;
    }
}
