package w3;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 extends e0 {

    /* renamed from: f, reason: collision with root package name */
    public final g f3655f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f3656g;

    public d0(g0 g0Var, long j4, g gVar) {
        this.f3656g = g0Var;
        this.f3660d = j4;
        this.f3661e = -1;
        this.f3655f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f3655f.z(this.f3656g);
    }

    @Override // w3.e0
    public final String toString() {
        return super.toString() + this.f3655f;
    }
}
