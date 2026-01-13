package w3;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a extends u0 implements h3.d, s {

    /* renamed from: f, reason: collision with root package name */
    public final h3.i f3648f;

    public a(h3.i iVar, boolean z4) {
        super(z4);
        K((n0) iVar.c(q.f3700e));
        this.f3648f = iVar.t(this);
    }

    @Override // w3.u0
    public final void J(d3.d dVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        u.g(this.f3648f, dVar);
    }

    @Override // w3.u0
    public final void Q(Object obj) {
        if (!(obj instanceof m)) {
            Z(obj);
        } else {
            m mVar = (m) obj;
            Y(mVar.f3690a, m.f3689b.get(mVar) != 0);
        }
    }

    public final void a0(t tVar, a aVar, o3.e eVar) {
        Object objG;
        int iOrdinal = tVar.ordinal();
        d3.n nVar = d3.n.f1059a;
        if (iOrdinal == 0) {
            try {
                b4.a.h(r3.a.D(r3.a.n(aVar, this, eVar)), nVar);
                return;
            } finally {
                n(r3.a.o(th));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                p3.g.e(eVar, "<this>");
                r3.a.D(r3.a.n(aVar, this, eVar)).n(nVar);
                return;
            }
            if (iOrdinal != 3) {
                throw new d3.d();
            }
            try {
                h3.i iVar = this.f3648f;
                Object objL = b4.a.l(iVar, null);
                try {
                    if (eVar instanceof j3.a) {
                        p3.q.b(2, eVar);
                        objG = eVar.g(aVar, this);
                    } else {
                        objG = r3.a.Q(eVar, aVar, this);
                    }
                    b4.a.g(iVar, objL);
                    if (objG != i3.a.f1753d) {
                        n(objG);
                    }
                } catch (Throwable th) {
                    b4.a.g(iVar, objL);
                    throw th;
                }
            } catch (Throwable th2) {
            }
        }
    }

    @Override // h3.d
    public final h3.i j() {
        return this.f3648f;
    }

    @Override // w3.s
    public final h3.i m() {
        return this.f3648f;
    }

    @Override // h3.d
    public final void n(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable thA = d3.k.a(obj);
        if (thA != null) {
            obj = new m(thA, false);
        }
        Object objN = N(obj);
        if (objN == u.f3719e) {
            return;
        }
        v(objN);
    }

    @Override // w3.u0
    public final String z() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void Z(Object obj) {
    }

    public void Y(Throwable th, boolean z4) {
    }
}
