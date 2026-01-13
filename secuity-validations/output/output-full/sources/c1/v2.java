package c1;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v2 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y3.c f867a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(y3.c cVar, Handler handler) {
        super(handler);
        this.f867a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, Uri uri) {
        this.f867a.l(d3.n.f1059a);
    }
}
