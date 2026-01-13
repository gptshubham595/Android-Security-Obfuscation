package z0;

import android.os.Handler;
import android.view.ViewGroup;
import b1.a1;
import b1.i1;
import b1.p1;
import b1.w0;
import c1.a3;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v implements v.i {

    /* renamed from: d, reason: collision with root package name */
    public final b1.k0 f3950d;

    /* renamed from: e, reason: collision with root package name */
    public v.u f3951e;

    /* renamed from: f, reason: collision with root package name */
    public int f3952f;

    /* renamed from: g, reason: collision with root package name */
    public int f3953g;

    /* renamed from: h, reason: collision with root package name */
    public final i.f0 f3954h;

    /* renamed from: i, reason: collision with root package name */
    public final i.f0 f3955i;

    /* renamed from: j, reason: collision with root package name */
    public final q f3956j;

    /* renamed from: k, reason: collision with root package name */
    public final n f3957k;

    /* renamed from: l, reason: collision with root package name */
    public final i.f0 f3958l;

    /* renamed from: m, reason: collision with root package name */
    public final i.q0 f3959m;

    /* renamed from: n, reason: collision with root package name */
    public final i.f0 f3960n;

    /* renamed from: o, reason: collision with root package name */
    public final x.e f3961o;

    /* renamed from: p, reason: collision with root package name */
    public int f3962p;

    /* renamed from: q, reason: collision with root package name */
    public int f3963q;

    public v(b1.k0 k0Var) {
        this.f3950d = k0Var;
        long[] jArr = i.m0.f1552a;
        this.f3954h = new i.f0();
        this.f3955i = new i.f0();
        this.f3956j = new q(this);
        this.f3957k = new n(this);
        this.f3958l = new i.f0();
        this.f3959m = new i.q0();
        this.f3960n = new i.f0();
        this.f3961o = new x.e(new Object[16]);
    }

    @Override // v.i
    public final void a() {
        e(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // v.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r17 = this;
            r0 = r17
            r1 = 1
            b1.k0 r2 = r0.f3950d
            r2.f419r = r1
            i.f0 r1 = r0.f3954h
            java.lang.Object[] r3 = r1.f1501c
            long[] r4 = r1.f1499a
            int r5 = r4.length
            int r5 = r5 + (-2)
            r6 = 0
            if (r5 < 0) goto L52
            r7 = r6
        L14:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L4d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L2e:
            if (r12 >= r10) goto L4b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L47
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            z0.o r13 = (z0.o) r13
            v.x r13 = r13.f3900c
            if (r13 == 0) goto L47
            r13.l()
        L47:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2e
        L4b:
            if (r10 != r11) goto L52
        L4d:
            if (r7 == r5) goto L52
            int r7 = r7 + 1
            goto L14
        L52:
            r2.N()
            r2.f419r = r6
            r1.a()
            i.f0 r1 = r0.f3955i
            r1.a()
            r0.f3963q = r6
            r0.f3962p = r6
            i.f0 r1 = r0.f3958l
            r1.a()
            r0.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.v.b():void");
    }

    public final void c(int i4) {
        boolean z4;
        boolean z5 = false;
        this.f3962p = 0;
        List listM = this.f3950d.m();
        x.b bVar = (x.b) listM;
        int i5 = (bVar.f3735d.f3743f - this.f3963q) - 1;
        if (i4 <= i5) {
            this.f3959m.clear();
            if (i4 <= i5) {
                int i6 = i4;
                while (true) {
                    Object objG = this.f3954h.g((b1.k0) bVar.get(i6));
                    p3.g.b(objG);
                    ((i.c0) this.f3959m.f1570e).a(((o) objG).f3898a);
                    if (i6 == i5) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f3959m.clear();
            f0.h hVar = (f0.h) f0.p.f1208b.o();
            o3.c cVarE = hVar != null ? hVar.e() : null;
            f0.h hVarF = f0.v.f(hVar);
            z4 = false;
            while (i5 >= i4) {
                try {
                    b1.k0 k0Var = (b1.k0) ((x.b) listM).get(i5);
                    Object objG2 = this.f3954h.g(k0Var);
                    p3.g.b(objG2);
                    o oVar = (o) objG2;
                    Object obj = oVar.f3898a;
                    if (((i.c0) this.f3959m.f1570e).c(obj)) {
                        this.f3962p++;
                        if (((Boolean) oVar.f3903f.getValue()).booleanValue()) {
                            b1.n0 n0Var = k0Var.G;
                            a1 a1Var = n0Var.f469p;
                            b1.g0 g0Var = b1.g0.f374f;
                            a1Var.f315o = g0Var;
                            w0 w0Var = n0Var.f470q;
                            if (w0Var != null) {
                                w0Var.f547m = g0Var;
                            }
                            f(oVar, false);
                            if (oVar.f3904g) {
                                z4 = true;
                            }
                        }
                    } else {
                        b1.k0 k0Var2 = this.f3950d;
                        k0Var2.f419r = true;
                        this.f3954h.j(k0Var);
                        v.x xVar = oVar.f3900c;
                        if (xVar != null) {
                            xVar.l();
                        }
                        this.f3950d.O(i5, 1);
                        k0Var2.f419r = false;
                    }
                    this.f3955i.j(obj);
                    i5--;
                } catch (Throwable th) {
                    f0.v.i(hVar, hVarF, cVarE);
                    throw th;
                }
            }
            f0.v.i(hVar, hVarF, cVarE);
        } else {
            z4 = false;
        }
        if (z4) {
            synchronized (f0.p.f1209c) {
                i.g0 g0Var2 = f0.p.f1216j.f1151h;
                if (g0Var2 != null) {
                    if (g0Var2.h()) {
                        z5 = true;
                    }
                }
            }
            if (z5) {
                f0.p.a();
            }
        }
        d();
    }

    public final void d() {
        int i4 = ((x.b) this.f3950d.m()).f3735d.f3743f;
        i.f0 f0Var = this.f3954h;
        if (f0Var.f1503e != i4) {
            y0.a.a("Inconsistency between the count of nodes tracked by the state (" + f0Var.f1503e + ") and the children count on the SubcomposeLayout (" + i4 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i4 - this.f3962p) - this.f3963q < 0) {
            y0.a.a("Incorrect state. Total children " + i4 + ". Reusable children " + this.f3962p + ". Precomposed children " + this.f3963q);
        }
        i.f0 f0Var2 = this.f3958l;
        if (f0Var2.f1503e == this.f3963q) {
            return;
        }
        y0.a.a("Incorrect state. Precomposed children " + this.f3963q + ". Map size " + f0Var2.f1503e);
    }

    public final void e(boolean z4) {
        this.f3963q = 0;
        this.f3958l.a();
        List listM = this.f3950d.m();
        int i4 = ((x.b) listM).f3735d.f3743f;
        if (this.f3962p != i4) {
            this.f3962p = i4;
            f0.h hVar = (f0.h) f0.p.f1208b.o();
            o3.c cVarE = hVar != null ? hVar.e() : null;
            f0.h hVarF = f0.v.f(hVar);
            for (int i5 = 0; i5 < i4; i5++) {
                try {
                    b1.k0 k0Var = (b1.k0) ((x.b) listM).get(i5);
                    o oVar = (o) this.f3954h.g(k0Var);
                    if (oVar != null && ((Boolean) oVar.f3903f.getValue()).booleanValue()) {
                        b1.n0 n0Var = k0Var.G;
                        a1 a1Var = n0Var.f469p;
                        b1.g0 g0Var = b1.g0.f374f;
                        a1Var.f315o = g0Var;
                        w0 w0Var = n0Var.f470q;
                        if (w0Var != null) {
                            w0Var.f547m = g0Var;
                        }
                        f(oVar, z4);
                        oVar.f3898a = i0.f3872a;
                    }
                } catch (Throwable th) {
                    f0.v.i(hVar, hVarF, cVarE);
                    throw th;
                }
            }
            f0.v.i(hVar, hVarF, cVarE);
            this.f3955i.a();
        }
        d();
    }

    public final void f(o oVar, boolean z4) {
        v.x xVar;
        if (z4 || !oVar.f3904g) {
            oVar.f3903f = v.y.k(Boolean.FALSE);
        } else {
            oVar.f3903f.setValue(Boolean.FALSE);
        }
        oVar.getClass();
        if (z4) {
            v.x xVar2 = oVar.f3900c;
            if (xVar2 != null) {
                xVar2.k();
                return;
            }
            return;
        }
        p1 outOfFrameExecutor = ((c1.w) b1.l.r(this.f3950d)).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (oVar.f3904g || (xVar = oVar.f3900c) == null) {
                return;
            }
            xVar.k();
            return;
        }
        b1.i0 i0Var = new b1.i0(9, oVar);
        Handler handler = ((c1.w) outOfFrameExecutor).getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        handler.postAtFrontOfQueue(new androidx.lifecycle.z(4, i0Var));
    }

    public final void g(b1.k0 k0Var, s.t tVar, o3.e eVar) {
        boolean z4;
        i.f0 f0Var = this.f3954h;
        Object objG = f0Var.g(k0Var);
        Object obj = objG;
        if (objG == null) {
            d0.f fVar = g.f3865a;
            o oVar = new o();
            oVar.f3898a = tVar;
            oVar.f3899b = fVar;
            oVar.f3900c = null;
            oVar.f3903f = v.y.k(Boolean.TRUE);
            f0Var.l(k0Var, oVar);
            obj = oVar;
        }
        o oVar2 = (o) obj;
        boolean z5 = oVar2.f3899b != eVar;
        v.x xVar = oVar2.f3900c;
        if (xVar != null) {
            synchronized (xVar.f3392g) {
                z4 = xVar.f3402q.f1503e > 0;
            }
        } else {
            z4 = true;
        }
        if (z5 || z4 || oVar2.f3901d) {
            oVar2.f3899b = eVar;
            f0.h hVar = (f0.h) f0.p.f1208b.o();
            o3.c cVarE = hVar != null ? hVar.e() : null;
            f0.h hVarF = f0.v.f(hVar);
            try {
                b1.k0 k0Var2 = this.f3950d;
                k0Var2.f419r = true;
                v.x xVar2 = oVar2.f3900c;
                v.u uVar = this.f3951e;
                if (uVar == null) {
                    y0.a.c("parent composition reference not set");
                    throw new d3.d();
                }
                int i4 = 3;
                if (xVar2 == null) {
                    ViewGroup.LayoutParams layoutParams = a3.f653a;
                    xVar2 = new v.x(uVar, new b1.m(k0Var));
                } else {
                    if (xVar2.f3409x == 3) {
                        ViewGroup.LayoutParams layoutParams2 = a3.f653a;
                        xVar2 = new v.x(uVar, new b1.m(k0Var));
                    }
                }
                oVar2.f3900c = xVar2;
                o3.e fVar2 = oVar2.f3899b;
                if (((c1.w) b1.l.r(this.f3950d)).getOutOfFrameExecutor() != null) {
                    oVar2.f3904g = false;
                } else {
                    oVar2.f3904g = true;
                    fVar2 = new d0.f(1524156494, true, new i1(i4, oVar2, fVar2));
                }
                if (oVar2.f3902e) {
                    xVar2.i();
                    xVar2.p();
                    v.q qVar = xVar2.f3408w;
                    qVar.f3322z = 100;
                    qVar.f3321y = true;
                    xVar2.f3389d.a(xVar2, fVar2);
                    qVar.r();
                } else {
                    xVar2.A(fVar2);
                }
                oVar2.f3902e = false;
                k0Var2.f419r = false;
                f0.v.i(hVar, hVarF, cVarE);
                oVar2.f3901d = false;
            } catch (Throwable th) {
                f0.v.i(hVar, hVarF, cVarE);
                throw th;
            }
        }
    }

    public final b1.k0 h(s.t tVar) {
        i.f0 f0Var;
        int i4;
        if (this.f3962p == 0) {
            return null;
        }
        b1.k0 k0Var = this.f3950d;
        x.b bVar = (x.b) k0Var.m();
        int i5 = bVar.f3735d.f3743f - this.f3963q;
        int i6 = i5 - this.f3962p;
        int i7 = i5 - 1;
        int i8 = i7;
        while (true) {
            f0Var = this.f3954h;
            if (i8 < i6) {
                i4 = -1;
                break;
            }
            Object objG = f0Var.g((b1.k0) bVar.get(i8));
            p3.g.b(objG);
            if (((o) objG).f3898a.equals(tVar)) {
                i4 = i8;
                break;
            }
            i8--;
        }
        if (i4 == -1) {
            while (true) {
                if (i7 < i6) {
                    i8 = i7;
                    break;
                }
                Object objG2 = f0Var.g((b1.k0) bVar.get(i7));
                p3.g.b(objG2);
                o oVar = (o) objG2;
                if (oVar.f3898a == i0.f3872a) {
                    oVar.f3898a = tVar;
                    i8 = i7;
                    i4 = i8;
                    break;
                }
                i7--;
            }
        }
        if (i4 == -1) {
            return null;
        }
        if (i8 != i6) {
            k0Var.f419r = true;
            k0Var.I(i8, i6, 1);
            k0Var.f419r = false;
        }
        this.f3962p--;
        b1.k0 k0Var2 = (b1.k0) bVar.get(i6);
        Object objG3 = f0Var.g(k0Var2);
        p3.g.b(objG3);
        o oVar2 = (o) objG3;
        oVar2.f3903f = v.y.k(Boolean.TRUE);
        oVar2.f3902e = true;
        oVar2.f3901d = true;
        return k0Var2;
    }
}
