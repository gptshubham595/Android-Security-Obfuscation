package z0;

import b1.a1;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n implements m0, b0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f3894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3895e;

    public n(v vVar) {
        this.f3895e = vVar;
        this.f3894d = vVar.f3956j;
    }

    @Override // w1.c
    public final long C(float f4) {
        return this.f3894d.C(f4);
    }

    @Override // w1.c
    public final float G(int i4) {
        return this.f3894d.G(i4);
    }

    @Override // w1.c
    public final float I(long j4) {
        return this.f3894d.I(j4);
    }

    @Override // w1.c
    public final float J(float f4) {
        return f4 / this.f3894d.l();
    }

    @Override // z0.m0
    public final List N(Object obj, o3.e eVar) {
        v vVar = this.f3895e;
        b1.k0 k0Var = vVar.f3950d;
        i.f0 f0Var = vVar.f3955i;
        b1.k0 k0Var2 = (b1.k0) f0Var.g(obj);
        if (k0Var2 != null && ((x.b) k0Var.m()).f3735d.i(k0Var2) < vVar.f3952f) {
            return k0Var2.G.f469p.R();
        }
        i.f0 f0Var2 = vVar.f3960n;
        i.f0 f0Var3 = vVar.f3958l;
        x.e eVar2 = vVar.f3961o;
        if (eVar2.f3743f < vVar.f3953g) {
            y0.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int i4 = eVar2.f3743f;
        int i5 = vVar.f3953g;
        if (i4 == i5) {
            eVar2.b(obj);
        } else {
            Object[] objArr = eVar2.f3741d;
            Object obj2 = objArr[i5];
            objArr[i5] = obj;
        }
        vVar.f3953g++;
        if (f0Var3.b(obj)) {
            b1.k0 k0Var3 = (b1.k0) f0Var3.g(obj);
            o oVar = k0Var3 != null ? (o) vVar.f3954h.g(k0Var3) : null;
            if (oVar != null && oVar.f3901d) {
                vVar.g(k0Var3, (s.t) obj, eVar);
            }
        } else {
            if (k0Var.F()) {
                vVar.d();
                if (!f0Var.c(obj)) {
                    f0Var2.j(obj);
                    Object objG = f0Var3.g(obj);
                    if (objG == null) {
                        objG = vVar.h((s.t) obj);
                        if (objG != null) {
                            int i6 = ((x.b) k0Var.m()).f3735d.i(objG);
                            int i7 = ((x.b) k0Var.m()).f3735d.f3743f;
                            k0Var.f419r = true;
                            k0Var.I(i6, i7, 1);
                            k0Var.f419r = false;
                            vVar.f3963q++;
                        } else {
                            int i8 = ((x.b) k0Var.m()).f3735d.f3743f;
                            b1.k0 k0Var4 = new b1.k0(2);
                            k0Var.f419r = true;
                            k0Var.y(i8, k0Var4);
                            k0Var.f419r = false;
                            vVar.f3963q++;
                            objG = k0Var4;
                        }
                        f0Var3.l(obj, objG);
                    }
                    vVar.g((b1.k0) objG, (s.t) obj, eVar);
                }
            }
            f0Var2.l(obj, !k0Var.F() ? new t() : new u(vVar, (s.t) obj));
            if (k0Var.G.f457d == b1.e0.f344f) {
                k0Var.P(true);
            } else {
                b1.k0.Q(k0Var, true, 6);
            }
        }
        b1.k0 k0Var5 = (b1.k0) f0Var3.g(obj);
        if (k0Var5 == null) {
            return e3.u.f1130d;
        }
        List listR = k0Var5.G.f469p.R();
        x.b bVar = (x.b) listR;
        int i9 = bVar.f3735d.f3743f;
        for (int i10 = 0; i10 < i9; i10++) {
            ((a1) bVar.get(i10)).f309i.f455b = true;
        }
        return listR;
    }

    @Override // w1.c
    public final int d(float f4) {
        return this.f3894d.d(f4);
    }

    @Override // z0.b0
    public final a0 f(int i4, int i5, Map map, o3.c cVar) {
        return this.f3894d.g(i4, i5, map, null, cVar);
    }

    @Override // z0.b0
    public final a0 g(int i4, int i5, Map map, o3.c cVar, o3.c cVar2) {
        return this.f3894d.g(i4, i5, map, cVar, cVar2);
    }

    @Override // z0.b0
    public final w1.i getLayoutDirection() {
        return this.f3894d.f3923d;
    }

    @Override // w1.c
    public final float i() {
        return this.f3894d.f3925f;
    }

    @Override // w1.c
    public final float l() {
        return this.f3894d.f3924e;
    }

    @Override // z0.b0
    public final boolean o() {
        return this.f3894d.o();
    }

    @Override // w1.c
    public final long r(long j4) {
        return this.f3894d.r(j4);
    }

    @Override // w1.c
    public final long s(float f4) {
        return this.f3894d.s(f4);
    }

    @Override // w1.c
    public final float u(float f4) {
        return this.f3894d.l() * f4;
    }

    @Override // w1.c
    public final float v(long j4) {
        return this.f3894d.v(j4);
    }
}
