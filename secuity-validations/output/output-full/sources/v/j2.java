package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j2 extends f0.e0 {

    /* renamed from: c, reason: collision with root package name */
    public Object f3241c;

    public j2(long j4, Object obj) {
        super(j4);
        this.f3241c = obj;
    }

    @Override // f0.e0
    public final void a(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f3241c = ((j2) e0Var).f3241c;
    }

    @Override // f0.e0
    public final f0.e0 b(long j4) {
        return new j2(f0.p.k().g(), this.f3241c);
    }
}
