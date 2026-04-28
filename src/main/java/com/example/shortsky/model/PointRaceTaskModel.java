package com.example.shortsky.model;

import android.app.Application;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;
import com.formal.shortsky.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import mb.e;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\u0005J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006*"}, d2 = {"Lcom/example/shortsky/model/PointRaceTaskModel;", "", RewardPlus.ICON, "", "type", "", CampaignEx.JSON_KEY_TITLE, "", CampaignEx.JSON_KEY_DESC, NotificationCompat.CATEGORY_PROGRESS, AppLovinMediationProvider.MAX, "state", "<init>", "(ILjava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;III)V", "getIcon", "()I", "getType", "()Ljava/lang/String;", "getTitle", "()Ljava/lang/CharSequence;", "getDesc", "getProgress", "getMax", "getState", "isDone", "", "getBtnBg", "getBtnTextColor", "getBtnText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointRaceTaskModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointRaceTaskModel.kt\ncom/example/shortsky/model/PointRaceTaskModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,118:1\n470#2:119\n470#2:120\n*S KotlinDebug\n*F\n+ 1 PointRaceTaskModel.kt\ncom/example/shortsky/model/PointRaceTaskModel\n*L\n103#1:119\n105#1:120\n*E\n"})
public final /* data */ class PointRaceTaskModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TYPE_INVITE = "invite";
    public static final String TYPE_TASK = "task";
    private final CharSequence desc;
    private final int icon;
    private final int max;
    private final int progress;
    private final int state;
    private final CharSequence title;
    private final String type;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ&\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/example/shortsky/model/PointRaceTaskModel$Companion;", "", "<init>", "()V", "TYPE_TASK", "", "TYPE_INVITE", "doTaskModel", "Lcom/example/shortsky/model/PointRaceTaskModel;", "needEnergyStr", "points", NotificationCompat.CATEGORY_PROGRESS, "", AppLovinMediationProvider.MAX, "state", "inviteModel", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPointRaceTaskModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointRaceTaskModel.kt\ncom/example/shortsky/model/PointRaceTaskModel$Companion\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n*L\n1#1,118:1\n13#2,6:119\n*S KotlinDebug\n*F\n+ 1 PointRaceTaskModel.kt\ncom/example/shortsky/model/PointRaceTaskModel$Companion\n*L\n46#1:119,6\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object doTaskModel$lambda$0(e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C3.b("#FF2E4F");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object inviteModel$lambda$1(e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C3.b("#FF2E4F");
        }

        public final PointRaceTaskModel doTaskModel(String needEnergyStr, String points, int progress, int max, int state) {
            Intrinsics.checkNotNullParameter(needEnergyStr, "needEnergyStr");
            Intrinsics.checkNotNullParameter(points, "points");
            CharSequence charSequenceU = C8.a.u("KeyLan.tasksPoints.tr()(" + progress + "/" + max + ")", String.valueOf(progress), new W3.a(14));
            String strM = AbstractC3879d.m(com.example.shortsky.common.language.e.b("KeyLan.earnPoints", needEnergyStr), " ");
            Application context = com.example.shortsky.b.a();
            Intrinsics.checkNotNullParameter(context, "context");
            C3.a aVar = new C3.a(context, R.drawable.points_list_icon_energy);
            aVar.f857b = new Rect();
            aVar.f858c = new Rect();
            aVar.f860e = new Rect();
            aVar.f861f = new Rect();
            aVar.f862g = 2;
            new Rect();
            aVar.f856a = AbstractC4667b.p(10);
            WeakReference weakReference = aVar.f859d;
            if (weakReference != null) {
                weakReference.clear();
            }
            SpannableStringBuilder spannableStringBuilderB = C8.a.b(strM, "image", aVar);
            String text = com.example.shortsky.common.language.e.b("KeyLan.earnPoints1", points);
            Intrinsics.checkNotNullParameter(spannableStringBuilderB, "<this>");
            Intrinsics.checkNotNullParameter(text, "text");
            return new PointRaceTaskModel(R.drawable.points_list_icon_task, PointRaceTaskModel.TYPE_TASK, charSequenceU, C8.a.b(spannableStringBuilderB, text, null), progress, max, state);
        }

        public final PointRaceTaskModel inviteModel(String points, int progress, int max, int state) {
            Intrinsics.checkNotNullParameter(points, "points");
            return new PointRaceTaskModel(R.drawable.points_list_icon_invite, "invite", C8.a.u(com.example.shortsky.common.language.e.a("KeyLan.inviteEarnPoints") + "(" + progress + "/" + max + ")", String.valueOf(progress), new W3.a(15)), AbstractC3879d.m(com.example.shortsky.common.language.e.b("KeyLan.inviteEarnPoints1", points), " "), progress, max, state);
        }

        private Companion() {
        }
    }

    public PointRaceTaskModel(int i7, String type, CharSequence title, CharSequence desc, int i9, int i10, int i11) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.icon = i7;
        this.type = type;
        this.title = title;
        this.desc = desc;
        this.progress = i9;
        this.max = i10;
        this.state = i11;
    }

    public static /* synthetic */ PointRaceTaskModel copy$default(PointRaceTaskModel pointRaceTaskModel, int i7, String str, CharSequence charSequence, CharSequence charSequence2, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i7 = pointRaceTaskModel.icon;
        }
        if ((i12 & 2) != 0) {
            str = pointRaceTaskModel.type;
        }
        String str2 = str;
        if ((i12 & 4) != 0) {
            charSequence = pointRaceTaskModel.title;
        }
        CharSequence charSequence3 = charSequence;
        if ((i12 & 8) != 0) {
            charSequence2 = pointRaceTaskModel.desc;
        }
        CharSequence charSequence4 = charSequence2;
        if ((i12 & 16) != 0) {
            i9 = pointRaceTaskModel.progress;
        }
        int i13 = i9;
        if ((i12 & 32) != 0) {
            i10 = pointRaceTaskModel.max;
        }
        int i14 = i10;
        if ((i12 & 64) != 0) {
            i11 = pointRaceTaskModel.state;
        }
        return pointRaceTaskModel.copy(i7, str2, charSequence3, charSequence4, i13, i14, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final PointRaceTaskModel copy(int icon, String type, CharSequence title, CharSequence desc, int progress, int max, int state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new PointRaceTaskModel(icon, type, title, desc, progress, max, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointRaceTaskModel)) {
            return false;
        }
        PointRaceTaskModel pointRaceTaskModel = (PointRaceTaskModel) other;
        return this.icon == pointRaceTaskModel.icon && Intrinsics.areEqual(this.type, pointRaceTaskModel.type) && Intrinsics.areEqual(this.title, pointRaceTaskModel.title) && Intrinsics.areEqual(this.desc, pointRaceTaskModel.desc) && this.progress == pointRaceTaskModel.progress && this.max == pointRaceTaskModel.max && this.state == pointRaceTaskModel.state;
    }

    public final int getBtnBg() {
        return isDone() ? R.drawable.point_race_task_btn_selected_bg : R.drawable.point_race_task_btn_default_bg;
    }

    public final String getBtnText() {
        int i7 = this.state;
        return i7 != 0 ? i7 != 1 ? com.example.shortsky.common.language.e.a("button_finished") : com.example.shortsky.common.language.e.a("button_claim") : com.example.shortsky.common.language.e.a("button_go");
    }

    public final int getBtnTextColor() {
        return isDone() ? Color.parseColor("#FFFFFF") : Color.parseColor("#A17C7C");
    }

    public final CharSequence getDesc() {
        return this.desc;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getState() {
        return this.state;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + com.mbridge.msdk.video.bt.component.e.a(this.max, com.mbridge.msdk.video.bt.component.e.a(this.progress, (this.desc.hashCode() + ((this.title.hashCode() + AbstractC3879d.f(Integer.hashCode(this.icon) * 31, 31, this.type)) * 31)) * 31, 31), 31);
    }

    public final boolean isDone() {
        return this.state == 1;
    }

    public String toString() {
        int i7 = this.icon;
        String str = this.type;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.desc;
        int i9 = this.progress;
        int i10 = this.max;
        int i11 = this.state;
        StringBuilder sbP = Z1.a.p(i7, "PointRaceTaskModel(icon=", ", type=", str, ", title=");
        sbP.append((Object) charSequence);
        sbP.append(", desc=");
        sbP.append((Object) charSequence2);
        sbP.append(", progress=");
        com.mbridge.msdk.video.bt.component.e.v(sbP, i9, ", max=", i10, ", state=");
        return AbstractC3879d.p(sbP, i11, ")");
    }
}
