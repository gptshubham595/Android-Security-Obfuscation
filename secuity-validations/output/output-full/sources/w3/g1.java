package w3;

import c1.s2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g1 extends b4.r {

    /* renamed from: h, reason: collision with root package name */
    public final ThreadLocal f3672h;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public g1(h3.i iVar, s2 s2Var) {
        h1 h1Var = h1.f3678d;
        super(iVar.c(h1Var) == null ? iVar.t(h1Var) : iVar, s2Var);
        this.f3672h = new ThreadLocal();
        h3.i iVar2 = s2Var.f1845e;
        p3.g.b(iVar2);
        if (iVar2.c(h3.e.f1456d) instanceof p) {
            return;
        }
        Object objL = b4.a.l(iVar, null);
        b4.a.g(iVar, objL);
        c0(iVar, objL);
    }

    public final boolean b0() {
        boolean z4 = this.threadLocalIsSet && this.f3672h.get() == null;
        this.f3672h.remove();
        return !z4;
    }

    public final void c0(h3.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f3672h.set(new d3.h(iVar, obj));
    }

    @Override // b4.r, w3.u0
    public final void v(Object obj) {
        if (this.threadLocalIsSet) {
            d3.h hVar = (d3.h) this.f3672h.get();
            if (hVar != null) {
                b4.a.g((h3.i) hVar.f1052d, hVar.f1053e);
            }
            this.f3672h.remove();
        }
        Object objJ = u.j(obj);
        j3.c cVar = this.f630g;
        h3.i iVarJ = cVar.j();
        Object objL = b4.a.l(iVarJ, null);
        g1 g1VarN = objL != b4.a.f592d ? u.n(cVar, iVarJ, objL) : null;
        try {
            this.f630g.n(objJ);
            if (g1VarN == null || g1VarN.b0()) {
                b4.a.g(iVarJ, objL);
            }
        } catch (Throwable th) {
            if (g1VarN == null || g1VarN.b0()) {
                b4.a.g(iVarJ, objL);
            }
            throw th;
        }
    }
}
