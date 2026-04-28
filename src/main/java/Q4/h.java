package q4;

import com.example.shortsky.modules.invite.InviteFriendsActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsActivity f36284f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(InviteFriendsActivity inviteFriendsActivity, int i7) {
        super(0);
        this.f36283e = i7;
        this.f36284f = inviteFriendsActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36283e) {
            case 0:
                return this.f36284f.getViewModelStore();
            default:
                return this.f36284f.getDefaultViewModelCreationExtras();
        }
    }
}
