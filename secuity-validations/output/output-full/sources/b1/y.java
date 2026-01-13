package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y extends s0 {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ z f562w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(zVar);
        this.f562w = zVar;
    }

    @Override // b1.r0
    public final int S(z0.h hVar) {
        int iC = l.c(this, hVar);
        this.f512v.h(iC, hVar);
        return iC;
    }

    @Override // z0.y
    public final z0.d0 c(long j4) {
        Q(j4);
        new w1.a(j4);
        z zVar = this.f562w;
        x xVar = zVar.P;
        k1 k1Var = zVar.f429r;
        p3.g.b(k1Var);
        s0 s0VarQ0 = k1Var.q0();
        p3.g.b(s0VarQ0);
        s0.h0(this, xVar.n(this, s0VarQ0, j4));
        return this;
    }
}
