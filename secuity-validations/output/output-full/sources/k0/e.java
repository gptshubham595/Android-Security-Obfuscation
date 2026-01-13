package k0;

import b1.e2;
import b1.w;
import h0.l;
import p3.g;
import p3.n;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends l implements e2, w {

    /* renamed from: r, reason: collision with root package name */
    public e f1862r;

    /* renamed from: s, reason: collision with root package name */
    public e f1863s;

    /* renamed from: t, reason: collision with root package name */
    public long f1864t;

    @Override // h0.l
    public final void S() {
        this.f1863s = null;
        this.f1862r = null;
    }

    public final boolean Y(a1.d dVar) {
        e eVar = this.f1862r;
        if (eVar != null) {
            return eVar.Y(dVar);
        }
        e eVar2 = this.f1863s;
        if (eVar2 != null) {
            return eVar2.Y(dVar);
        }
        return false;
    }

    public final void Z(a1.d dVar) {
        e eVar = this.f1863s;
        if (eVar != null) {
            eVar.Z(dVar);
            return;
        }
        e eVar2 = this.f1862r;
        if (eVar2 != null) {
            eVar2.Z(dVar);
        }
    }

    public final void a0(a1.d dVar) {
        e eVar = this.f1863s;
        if (eVar != null) {
            eVar.a0(dVar);
        }
        e eVar2 = this.f1862r;
        if (eVar2 != null) {
            eVar2.a0(dVar);
        }
        this.f1862r = null;
    }

    public final void b0(a1.d dVar) {
        e2 e2Var;
        e eVar;
        e eVar2 = this.f1862r;
        if (eVar2 == null || !a.a.d(eVar2, r3.a.B(dVar))) {
            if (this.f1354d.f1367q) {
                n nVar = new n();
                b1.l.s(this, new d(nVar, this, dVar, 0));
                e2Var = (e2) nVar.f2530d;
            } else {
                e2Var = null;
            }
            eVar = (e) e2Var;
        } else {
            eVar = eVar2;
        }
        if (eVar != null && eVar2 == null) {
            eVar.Z(dVar);
            eVar.b0(dVar);
            e eVar3 = this.f1863s;
            if (eVar3 != null) {
                eVar3.a0(dVar);
            }
        } else if (eVar == null && eVar2 != null) {
            e eVar4 = this.f1863s;
            if (eVar4 != null) {
                eVar4.Z(dVar);
                eVar4.b0(dVar);
            }
            eVar2.a0(dVar);
        } else if (!g.a(eVar, eVar2)) {
            if (eVar != null) {
                eVar.Z(dVar);
                eVar.b0(dVar);
            }
            if (eVar2 != null) {
                eVar2.a0(dVar);
            }
        } else if (eVar != null) {
            eVar.b0(dVar);
        } else {
            e eVar5 = this.f1863s;
            if (eVar5 != null) {
                eVar5.b0(dVar);
            }
        }
        this.f1862r = eVar;
    }

    public final void c0(a1.d dVar) {
        e eVar = this.f1863s;
        if (eVar != null) {
            eVar.c0(dVar);
            return;
        }
        e eVar2 = this.f1862r;
        if (eVar2 != null) {
            eVar2.c0(dVar);
        }
    }

    @Override // b1.e2
    public final Object h() {
        return c.f1857a;
    }

    @Override // b1.w
    public final void k(long j4) {
        this.f1864t = j4;
    }
}
