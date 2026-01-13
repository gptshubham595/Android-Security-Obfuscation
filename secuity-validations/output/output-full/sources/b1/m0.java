package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m0 implements p0.d {

    /* renamed from: d, reason: collision with root package name */
    public final p0.b f452d = new p0.b();

    /* renamed from: e, reason: collision with root package name */
    public n f453e;

    @Override // p0.d
    public final m A() {
        return this.f452d.f2497e;
    }

    @Override // w1.c
    public final long C(float f4) {
        return this.f452d.C(f4);
    }

    @Override // p0.d
    public final long D() {
        return this.f452d.D();
    }

    @Override // w1.c
    public final float G(int i4) {
        return this.f452d.G(i4);
    }

    @Override // w1.c
    public final float I(long j4) {
        return this.f452d.I(j4);
    }

    @Override // w1.c
    public final float J(float f4) {
        return f4 / this.f452d.l();
    }

    public final void a(n0.j jVar, long j4, k1 k1Var, n nVar, q0.b bVar) {
        n nVar2 = this.f453e;
        this.f453e = nVar;
        w1.i iVar = k1Var.f428q.f427z;
        p0.b bVar2 = this.f452d;
        m mVar = bVar2.f2497e;
        p0.a aVar = ((p0.b) mVar.f451c).f2496d;
        w1.c cVar = aVar.f2492a;
        w1.i iVar2 = aVar.f2493b;
        n0.j jVarP = mVar.p();
        m mVar2 = bVar2.f2497e;
        long jQ = mVar2.q();
        q0.b bVar3 = (q0.b) mVar2.f450b;
        mVar2.x(k1Var);
        mVar2.y(iVar);
        mVar2.w(jVar);
        mVar2.z(j4);
        mVar2.f450b = bVar;
        jVar.b();
        try {
            nVar.e(this);
            jVar.a();
            mVar2.x(cVar);
            mVar2.y(iVar2);
            mVar2.w(jVarP);
            mVar2.z(jQ);
            mVar2.f450b = bVar3;
            this.f453e = nVar2;
        } catch (Throwable th) {
            jVar.a();
            mVar2.x(cVar);
            mVar2.y(iVar2);
            mVar2.w(jVarP);
            mVar2.z(jQ);
            mVar2.f450b = bVar3;
            throw th;
        }
    }

    public final void b(n0.g gVar, long j4, p0.c cVar) {
        p0.b bVar = this.f452d;
        bVar.f2496d.f2494c.e(gVar, p0.b.a(bVar, j4, cVar, 3));
    }

    @Override // w1.c
    public final int d(float f4) {
        return this.f452d.d(f4);
    }

    @Override // w1.c
    public final float i() {
        return this.f452d.i();
    }

    @Override // w1.c
    public final float l() {
        return this.f452d.l();
    }

    @Override // w1.c
    public final long r(long j4) {
        return this.f452d.r(j4);
    }

    @Override // w1.c
    public final long s(float f4) {
        return this.f452d.s(f4);
    }

    @Override // p0.d
    public final void t(long j4, long j5, long j6, p0.c cVar, int i4) {
        this.f452d.t(j4, j5, j6, cVar, i4);
    }

    @Override // w1.c
    public final float u(float f4) {
        return this.f452d.l() * f4;
    }

    @Override // w1.c
    public final float v(long j4) {
        return this.f452d.v(j4);
    }
}
