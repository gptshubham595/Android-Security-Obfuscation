package y3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import w3.o0;
import w3.t0;
import w3.u;
import w3.u0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o extends w3.a implements p, g {

    /* renamed from: g, reason: collision with root package name */
    public final c f3819g;

    public o(h3.i iVar, c cVar) {
        super(iVar, true);
        this.f3819g = cVar;
    }

    @Override // w3.a
    public final void Y(Throwable th, boolean z4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f3819g.f(th, false) || z4) {
            return;
        }
        u.g(this.f3648f, th);
    }

    @Override // w3.a
    public final void Z(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f3819g.f(null, false);
    }

    @Override // w3.u0, w3.n0
    public final void a(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = u0.f3725d.get(this);
        if (obj instanceof w3.m) {
            return;
        }
        if ((obj instanceof t0) && ((t0) obj).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new o0(z(), null, this);
        }
        x(cancellationException);
    }

    @Override // y3.r
    public final Object i(h3.d dVar, Object obj) {
        return this.f3819g.i(dVar, obj);
    }

    @Override // y3.r
    public final Object l(Object obj) {
        return this.f3819g.l(d3.n.f1059a);
    }

    @Override // w3.u0
    public final void x(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f3819g.f(cancellationException, true);
        w(cancellationException);
    }
}
