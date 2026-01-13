package w3;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h0 extends p {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f3674i = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f3675f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3676g;

    /* renamed from: h, reason: collision with root package name */
    public e3.k f3677h;

    public final void m(boolean z4) {
        long j4 = this.f3675f - (z4 ? 4294967296L : 1L);
        this.f3675f = j4;
        if (j4 <= 0 && this.f3676g) {
            shutdown();
        }
    }

    public final void n(z zVar) {
        e3.k kVar = this.f3677h;
        if (kVar == null) {
            kVar = new e3.k();
            this.f3677h = kVar;
        }
        kVar.addLast(zVar);
    }

    public abstract void shutdown();

    public abstract Thread u();

    public final void v(boolean z4) {
        this.f3675f = (z4 ? 4294967296L : 1L) + this.f3675f;
        if (z4) {
            return;
        }
        this.f3676g = true;
    }

    public abstract long w();

    public final boolean x() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        e3.k kVar = this.f3677h;
        if (kVar == null) {
            return false;
        }
        z zVar = (z) (kVar.isEmpty() ? null : kVar.removeFirst());
        if (zVar == null) {
            return false;
        }
        zVar.run();
        return true;
    }

    public void y(long j4, e0 e0Var) {
        v.f3727m.D(j4, e0Var);
    }
}
