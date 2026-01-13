package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final d1.g0 f5877a;

    /* renamed from: b, reason: collision with root package name */
    private final c f5878b;

    /* renamed from: c, reason: collision with root package name */
    private final x f5879c = new x();

    /* renamed from: d, reason: collision with root package name */
    private final d1.u f5880d = new d1.u();

    /* renamed from: e, reason: collision with root package name */
    private boolean f5881e;

    public a0(d1.g0 g0Var) {
        this.f5877a = g0Var;
        this.f5878b = new c(g0Var.s());
    }

    public final void a() {
        this.f5878b.c();
    }

    public final int b(y yVar, g0 g0Var, boolean z4) {
        boolean z5;
        boolean z6;
        if (this.f5881e) {
            return b0.a(false, false, false);
        }
        boolean z7 = true;
        try {
            this.f5881e = true;
            d dVarB = this.f5879c.b(yVar, g0Var);
            int iJ = dVarB.b().j();
            for (int i5 = 0; i5 < iJ; i5++) {
                w wVar = (w) dVarB.b().k(i5);
                if (!wVar.g() && !wVar.j()) {
                }
                z5 = false;
                break;
            }
            z5 = true;
            int iJ2 = dVarB.b().j();
            for (int i6 = 0; i6 < iJ2; i6++) {
                w wVar2 = (w) dVarB.b().k(i6);
                if (z5 || o.a(wVar2)) {
                    d1.g0.H0(this.f5877a, wVar2.f(), this.f5880d, wVar2.k(), false, 8, null);
                    if (!this.f5880d.isEmpty()) {
                        this.f5878b.b(wVar2.e(), this.f5880d, o.a(wVar2));
                        this.f5880d.clear();
                    }
                }
            }
            boolean zD = this.f5878b.d(dVarB, z4);
            if (dVarB.d()) {
                z6 = false;
            } else {
                int iJ3 = dVarB.b().j();
                for (int i7 = 0; i7 < iJ3; i7++) {
                    w wVar3 = (w) dVarB.b().k(i7);
                    if (o.e(wVar3) && wVar3.m()) {
                        z6 = true;
                        break;
                    }
                }
                z6 = false;
            }
            int iJ4 = dVarB.b().j();
            int i8 = 0;
            while (true) {
                if (i8 >= iJ4) {
                    z7 = false;
                    break;
                }
                if (((w) dVarB.b().k(i8)).m()) {
                    break;
                }
                i8++;
            }
            int iA = b0.a(zD, z6, z7);
            this.f5881e = false;
            return iA;
        } catch (Throwable th) {
            this.f5881e = false;
            throw th;
        }
    }

    public final void c() {
        if (this.f5881e) {
            return;
        }
        this.f5879c.a();
        this.f5878b.e();
    }
}
