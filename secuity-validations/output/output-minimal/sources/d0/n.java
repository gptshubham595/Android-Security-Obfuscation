package d0;

import i.m0;
import i.n0;
import i.x0;
import i.y0;
import i.z0;
import i3.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import v.l3;
import v.m3;
import v.n3;
import v.s4;
import v.w2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n implements l3 {

    /* renamed from: a, reason: collision with root package name */
    private Set f1541a;

    /* renamed from: b, reason: collision with root package name */
    private h0.f f1542b;

    /* renamed from: c, reason: collision with root package name */
    private final x.c f1543c;

    /* renamed from: d, reason: collision with root package name */
    private n0 f1544d;

    /* renamed from: e, reason: collision with root package name */
    private x.c f1545e;

    /* renamed from: f, reason: collision with root package name */
    private final x.c f1546f;

    /* renamed from: g, reason: collision with root package name */
    private final x.c f1547g;

    /* renamed from: h, reason: collision with root package name */
    private n0 f1548h;

    /* renamed from: i, reason: collision with root package name */
    private m0 f1549i;

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f1550j;

    /* renamed from: k, reason: collision with root package name */
    private y0 f1551k;

    public n() {
        x.c cVar = new x.c(new n3[16], 0);
        this.f1543c = cVar;
        this.f1544d = z0.b();
        this.f1545e = cVar;
        this.f1546f = new x.c(new Object[16], 0);
        this.f1547g = new x.c(new u3.a[16], 0);
    }

    private final void l(x.c cVar) {
        Set set = this.f1541a;
        if (set == null) {
            return;
        }
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            n3 n3Var = (n3) objArr[i5];
            m3 m3VarB = n3Var.b();
            set.remove(m3VarB);
            try {
                m3VarB.d();
                x xVar = x.f2830a;
            } catch (Throwable th) {
                h0.f fVar = this.f1542b;
                if (fVar != null) {
                    fVar.d(th, n3Var);
                }
                throw th;
            }
        }
    }

    private static final boolean p(n3 n3Var, x.c cVar) {
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            m3 m3VarB = ((n3) objArr[i5]).b();
            if (m3VarB instanceof i) {
                x.c cVarA = ((i) m3VarB).a();
                if (cVarA.n(n3Var) || p(n3Var, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object obj) {
        this.f1546f.b(obj);
    }

    @Override // v.l3
    public void a(u3.a aVar) {
        this.f1547g.b(aVar);
    }

    @Override // v.l3
    public void b(v.h hVar) {
        s(hVar);
    }

    @Override // v.l3
    public void c(w2 w2Var) {
        Set set = this.f1541a;
        if (set == null) {
            return;
        }
        i iVar = new i(set);
        m0 m0VarB = this.f1549i;
        if (m0VarB == null) {
            m0VarB = x0.b();
            this.f1549i = m0VarB;
        }
        m0VarB.w(w2Var, iVar);
        this.f1545e.b(new n3(iVar, null));
    }

    @Override // v.l3
    public void d(w2 w2Var) {
        x.c cVar;
        m0 m0Var = this.f1549i;
        if (m0Var == null || ((i) m0Var.e(w2Var)) == null) {
            return;
        }
        ArrayList arrayList = this.f1550j;
        if (arrayList != null && (cVar = (x.c) s4.i(arrayList)) != null) {
            this.f1545e = cVar;
        }
        m0Var.t(w2Var);
    }

    @Override // v.l3
    public void e(v.h hVar) {
        n0 n0VarB = this.f1548h;
        if (n0VarB == null) {
            n0VarB = z0.b();
            this.f1548h = n0VarB;
        }
        n0VarB.x(hVar);
        s(hVar);
    }

    @Override // v.l3
    public void f(n3 n3Var) {
        if (this.f1544d.a(n3Var)) {
            this.f1544d.y(n3Var);
            if (!this.f1545e.n(n3Var) && !this.f1543c.n(n3Var)) {
                p(n3Var, this.f1543c);
            }
            Set set = this.f1541a;
            if (set == null) {
                return;
            } else {
                set.add(n3Var.b());
            }
        }
        y0 y0Var = this.f1551k;
        if (y0Var == null || !y0Var.a(n3Var)) {
            s(n3Var);
        }
    }

    @Override // v.l3
    public void g(n3 n3Var) {
        this.f1545e.b(n3Var);
        this.f1544d.h(n3Var);
    }

    @Override // v.l3
    public void h(w2 w2Var) {
        m0 m0Var = this.f1549i;
        i iVar = m0Var != null ? (i) m0Var.e(w2Var) : null;
        if (iVar != null) {
            ArrayList arrayListC = this.f1550j;
            if (arrayListC == null) {
                arrayListC = s4.c(null, 1, null);
                this.f1550j = arrayListC;
            }
            s4.j(arrayListC, this.f1545e);
            this.f1545e = iVar.a();
        }
    }

    public final void i() {
        this.f1541a = null;
        this.f1542b = null;
        this.f1543c.h();
        this.f1544d.m();
        this.f1545e = this.f1543c;
        this.f1546f.h();
        this.f1547g.h();
        this.f1548h = null;
        this.f1549i = null;
        this.f1550j = null;
    }

    public final void j() {
        Set set = this.f1541a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = u.f1560a.a("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                m3 m3Var = (m3) it.next();
                it.remove();
                m3Var.g();
            }
            x xVar = x.f2830a;
            u.f1560a.b(objA);
        } catch (Throwable th) {
            u.f1560a.b(objA);
            throw th;
        }
    }

    public final void k(v.h hVar) {
        if (this.f1546f.n(hVar)) {
            hVar.l();
        }
    }

    public final void m() {
        Object objA;
        Set set = this.f1541a;
        if (set == null) {
            return;
        }
        this.f1551k = null;
        if (this.f1546f.k() != 0) {
            objA = u.f1560a.a("Compose:onForgotten");
            try {
                n0 n0Var = this.f1548h;
                int iK = this.f1546f.k();
                while (true) {
                    iK--;
                    if (-1 >= iK) {
                        break;
                    }
                    Object obj = this.f1546f.f5856m[iK];
                    try {
                        if (obj instanceof n3) {
                            m3 m3VarB = ((n3) obj).b();
                            set.remove(m3VarB);
                            m3VarB.i();
                        }
                        if (obj instanceof v.h) {
                            if (n0Var == null || !n0Var.a(obj)) {
                                ((v.h) obj).l();
                            } else {
                                ((v.h) obj).i();
                            }
                        }
                        x xVar = x.f2830a;
                    } catch (Throwable th) {
                        h0.f fVar = this.f1542b;
                        if (fVar != null) {
                            fVar.d(th, obj);
                        }
                        throw th;
                    }
                }
                x xVar2 = x.f2830a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f1543c.k() != 0) {
            u uVar = u.f1560a;
            objA = uVar.a("Compose:onRemembered");
            try {
                l(this.f1543c);
                x xVar3 = x.f2830a;
                uVar.b(objA);
            } finally {
                u.f1560a.b(objA);
            }
        }
    }

    public final void n() {
        if (this.f1547g.k() != 0) {
            Object objA = u.f1560a.a("Compose:sideeffects");
            try {
                x.c cVar = this.f1547g;
                Object[] objArr = cVar.f5856m;
                int iK = cVar.k();
                for (int i5 = 0; i5 < iK; i5++) {
                    ((u3.a) objArr[i5]).a();
                }
                this.f1547g.h();
                x xVar = x.f2830a;
                u.f1560a.b(objA);
            } catch (Throwable th) {
                u.f1560a.b(objA);
                throw th;
            }
        }
    }

    public final y0 o() {
        if (!this.f1544d.e()) {
            return null;
        }
        n0 n0Var = this.f1544d;
        this.f1544d = z0.b();
        this.f1543c.h();
        return n0Var;
    }

    public final void q(y0 y0Var) {
        this.f1551k = y0Var;
    }

    public final void r(Set set, h0.f fVar) {
        i();
        this.f1541a = set;
        this.f1542b = fVar;
    }
}
