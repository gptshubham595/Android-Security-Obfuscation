package c1;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r0 implements ComponentCallbacks2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1.b f811d;

    public r0(g1.b bVar) {
        this.f811d = bVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        g1.b bVar = this.f811d;
        synchronized (bVar) {
            bVar.f1315a.c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        g1.b bVar = this.f811d;
        synchronized (bVar) {
            bVar.f1315a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        g1.b bVar = this.f811d;
        synchronized (bVar) {
            bVar.f1315a.c();
        }
    }
}
