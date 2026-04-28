package com.example.shortsky.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.DataLoaderHelper;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\"\u0010\u0013R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/example/shortsky/model/LanguageModel;", "Landroid/os/Parcelable;", "Lh0/a;", "", "displayName", "name", "sdkName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/LanguageModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "getName", "getSdkName", "checked", "Z", "getChecked", "()Z", "setChecked", "(Z)V", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LanguageModel extends AbstractC3562a implements Parcelable {
    private boolean checked;
    private final String displayName;
    private final String name;
    private final String sdkName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<LanguageModel> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/model/LanguageModel$Companion;", "", "<init>", "()V", DataLoaderHelper.PRELOAD_DEFAULT_SCENE, "Lcom/example/shortsky/model/LanguageModel;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLanguageModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageModel.kt\ncom/example/shortsky/model/LanguageModel$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
        /* JADX INFO: renamed from: default, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.example.shortsky.model.LanguageModel m23default() {
            /*
                r4 = this;
                com.example.shortsky.Config r0 = com.example.shortsky.Config.INSTANCE
                java.lang.String r0 = r0.getSystemLanguage()
                com.example.shortsky.common.language.LanUtil r1 = com.example.shortsky.common.language.LanUtil.INSTANCE
                com.example.shortsky.common.language.b r1 = r1.getLan()
                if (r1 == 0) goto L1d
                java.util.LinkedHashMap r1 = r1.f19208b
                boolean r2 = r1.containsKey(r0)
                if (r2 == 0) goto L17
                goto L18
            L17:
                r1 = 0
            L18:
                if (r1 == 0) goto L1d
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                java.lang.String r0 = "en_us"
            L1f:
                com.example.shortsky.model.LanguageModel r1 = new com.example.shortsky.model.LanguageModel
                java.lang.String r2 = ""
                java.lang.String r3 = "en"
                r1.<init>(r2, r0, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.model.LanguageModel.Companion.m23default():com.example.shortsky.model.LanguageModel");
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LanguageModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LanguageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LanguageModel(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LanguageModel[] newArray(int i7) {
            return new LanguageModel[i7];
        }
    }

    public LanguageModel(String displayName, String name, String sdkName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        this.displayName = displayName;
        this.name = name;
        this.sdkName = sdkName;
    }

    public static /* synthetic */ LanguageModel copy$default(LanguageModel languageModel, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = languageModel.displayName;
        }
        if ((i7 & 2) != 0) {
            str2 = languageModel.name;
        }
        if ((i7 & 4) != 0) {
            str3 = languageModel.sdkName;
        }
        return languageModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSdkName() {
        return this.sdkName;
    }

    public final LanguageModel copy(String displayName, String name, String sdkName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        return new LanguageModel(displayName, name, sdkName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageModel)) {
            return false;
        }
        LanguageModel languageModel = (LanguageModel) other;
        return Intrinsics.areEqual(this.displayName, languageModel.displayName) && Intrinsics.areEqual(this.name, languageModel.name) && Intrinsics.areEqual(this.sdkName, languageModel.sdkName);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSdkName() {
        return this.sdkName;
    }

    public int hashCode() {
        return this.sdkName.hashCode() + AbstractC3879d.f(this.displayName.hashCode() * 31, 31, this.name);
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
    }

    public String toString() {
        String str = this.displayName;
        String str2 = this.name;
        return e.i(Z1.a.q("LanguageModel(displayName=", str, ", name=", str2, ", sdkName="), this.sdkName, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.displayName);
        dest.writeString(this.name);
        dest.writeString(this.sdkName);
    }
}
