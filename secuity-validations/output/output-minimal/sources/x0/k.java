package x0;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final x.c f5922a = new x.c(new j[16], 0);

    /* renamed from: b, reason: collision with root package name */
    private final i.j0 f5923b = new i.j0(10);

    public boolean a(i.v vVar, b1.i iVar, d dVar, boolean z4) {
        x.c cVar = this.f5922a;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        boolean z5 = false;
        for (int i5 = 0; i5 < iK; i5++) {
            z5 = ((j) objArr[i5]).a(vVar, iVar, dVar, z4) || z5;
        }
        return z5;
    }

    public void b(d dVar) {
        int iK = this.f5922a.k();
        while (true) {
            iK--;
            if (-1 >= iK) {
                return;
            }
            if (((j) this.f5922a.f5856m[iK]).l().f()) {
                this.f5922a.p(iK);
            }
        }
    }

    public final void c() {
        this.f5922a.h();
    }

    public void d() {
        x.c cVar = this.f5922a;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((j) objArr[i5]).d();
        }
    }

    public boolean e(d dVar) {
        x.c cVar = this.f5922a;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        boolean z4 = false;
        for (int i5 = 0; i5 < iK; i5++) {
            z4 = ((j) objArr[i5]).e(dVar) || z4;
        }
        b(dVar);
        return z4;
    }

    public boolean f(i.v vVar, b1.i iVar, d dVar, boolean z4) {
        x.c cVar = this.f5922a;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        boolean z5 = false;
        for (int i5 = 0; i5 < iK; i5++) {
            z5 = ((j) objArr[i5]).f(vVar, iVar, dVar, z4) || z5;
        }
        return z5;
    }

    public final x.c g() {
        return this.f5922a;
    }

    public void h(long j5, i.j0 j0Var) {
        x.c cVar = this.f5922a;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((j) objArr[i5]).h(j5, j0Var);
        }
    }

    public void i(k.c cVar) {
        this.f5923b.n();
        this.f5923b.k(this);
        while (this.f5923b.g()) {
            k kVar = (k) this.f5923b.r(r0.d() - 1);
            int i5 = 0;
            while (i5 < kVar.f5922a.k()) {
                j jVar = (j) kVar.f5922a.f5856m[i5];
                if (v3.n.a(jVar.k(), cVar)) {
                    kVar.f5922a.n(jVar);
                    jVar.d();
                } else {
                    this.f5923b.k(jVar);
                    i5++;
                }
            }
        }
    }
}
