package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s0 extends r0 {

    /* renamed from: h, reason: collision with root package name */
    public final u0 f3702h;

    /* renamed from: i, reason: collision with root package name */
    public final t0 f3703i;

    /* renamed from: j, reason: collision with root package name */
    public final k f3704j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f3705k;

    public s0(u0 u0Var, t0 t0Var, k kVar, Object obj) {
        this.f3702h = u0Var;
        this.f3703i = t0Var;
        this.f3704j = kVar;
        this.f3705k = obj;
    }

    @Override // w3.r0
    public final boolean k() {
        return false;
    }

    @Override // w3.r0
    public final void l(Throwable th) {
        k kVar = this.f3704j;
        k kVarO = u0.O(kVar);
        u0 u0Var = this.f3702h;
        t0 t0Var = this.f3703i;
        Object obj = this.f3705k;
        if (kVarO == null || !u0Var.X(t0Var, kVarO, obj)) {
            t0Var.f3714d.e(new b4.i(2), 2);
            k kVarO2 = u0.O(kVar);
            if (kVarO2 == null || !u0Var.X(t0Var, kVarO2, obj)) {
                u0Var.u(u0Var.D(t0Var, obj));
            }
        }
    }
}
