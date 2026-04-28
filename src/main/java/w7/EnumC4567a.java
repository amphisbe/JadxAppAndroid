package w7;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: w7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC4567a {
    CLICK(CampaignEx.JSON_NATIVE_VIDEO_CLICK),
    /* JADX INFO: Fake field, exist only in values array */
    INVITATION_ACCEPTED("invitationAccept");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38560a;

    EnumC4567a(String str) {
        this.f38560a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f38560a;
    }
}
