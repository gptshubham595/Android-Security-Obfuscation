package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h2 extends f0.e0 {

    /* renamed from: c, reason: collision with root package name */
    public int f3228c;

    public h2(long j4, int i4) {
        super(j4);
        this.f3228c = i4;
    }

    @Override // f0.e0
    public final void a(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f3228c = ((h2) e0Var).f3228c;
    }

    @Override // f0.e0
    public final f0.e0 b(long j4) {
        return new h2(j4, this.f3228c);
    }
}
