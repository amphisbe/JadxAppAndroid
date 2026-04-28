package q4;

import com.example.shortsky.modules.invite.InviteFriendsActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4270g extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsActivity f36282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4270g(InviteFriendsActivity inviteFriendsActivity) {
        super(0);
        this.f36282e = inviteFriendsActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f36282e.getDefaultViewModelProviderFactory();
    }
}
