package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e0 extends f0.d0 implements n2 {

    /* renamed from: e, reason: collision with root package name */
    public final o3.a f3185e;

    /* renamed from: f, reason: collision with root package name */
    public d0 f3186f = new d0(f0.p.k().g());

    public e0(o3.a aVar) {
        this.f3185e = aVar;
    }

    @Override // f0.c0
    public final f0.e0 a() {
        return this.f3186f;
    }

    @Override // f0.c0
    public final void c(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f3186f = (d0) e0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v.d0 g(v.d0 r22, f0.h r23, boolean r24, o3.a r25) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.e0.g(v.d0, f0.h, boolean, o3.a):v.d0");
    }

    @Override // v.n2
    public final Object getValue() {
        o3.c cVarE = f0.p.k().e();
        if (cVarE != null) {
            cVarE.h(this);
        }
        f0.h hVarK = f0.p.k();
        return g((d0) f0.p.j(this.f3186f, hVarK), hVarK, true, this.f3185e).f3176f;
    }

    public final d0 h() {
        f0.h hVarK = f0.p.k();
        return g((d0) f0.p.j(this.f3186f, hVarK), hVarK, false, this.f3185e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        d0 d0Var = (d0) f0.p.i(this.f3186f);
        sb.append(d0Var.c(this, f0.p.k()) ? String.valueOf(d0Var.f3176f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
