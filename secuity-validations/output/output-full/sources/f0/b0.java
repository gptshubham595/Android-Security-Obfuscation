package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b0 extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public z.b f1144c;

    /* renamed from: d, reason: collision with root package name */
    public int f1145d;

    /* renamed from: e, reason: collision with root package name */
    public int f1146e;

    public b0(long j4, z.b bVar) {
        super(j4);
        this.f1144c = bVar;
    }

    @Override // f0.e0
    public final void a(e0 e0Var) {
        synchronized (v.f1223a) {
            p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f1144c = ((b0) e0Var).f1144c;
            this.f1145d = ((b0) e0Var).f1145d;
            this.f1146e = ((b0) e0Var).f1146e;
        }
    }

    @Override // f0.e0
    public final e0 b(long j4) {
        return new b0(j4, this.f1144c);
    }
}
