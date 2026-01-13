package v;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class s1 implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3355f;

    public /* synthetic */ s1(int i4, Object obj, Object obj2) {
        this.f3353d = i4;
        this.f3354e = obj;
        this.f3355f = obj2;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f3353d) {
            case 0:
                x xVar = (x) this.f3354e;
                i.g0 g0Var = (i.g0) this.f3355f;
                xVar.z(obj);
                if (g0Var != null) {
                    g0Var.a(obj);
                }
                return d3.n.f1059a;
            case 1:
                y1 y1Var = (y1) this.f3354e;
                Throwable th = (Throwable) this.f3355f;
                Throwable th2 = (Throwable) obj;
                synchronized (y1Var.f3426b) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                r3.a.g(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    y1Var.f3428d = th;
                    z3.b0 b0Var = y1Var.f3444t;
                    t1 t1Var = t1.f3357d;
                    b0Var.getClass();
                    b0Var.i(null, t1Var);
                    break;
                }
            default:
                ((x3.c) this.f3354e).f3760f.removeCallbacks((b4.g) this.f3355f);
                break;
        }
        return d3.n.f1059a;
    }
}
