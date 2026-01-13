package z0;

import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s extends b1.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3946a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3.e f3947b;

    public s(v vVar, o3.e eVar) {
        this.f3946a = vVar;
        this.f3947b = eVar;
    }

    @Override // z0.z
    public final a0 a(b1.r0 r0Var, List list, long j4) {
        v vVar = this.f3946a;
        q qVar = vVar.f3956j;
        qVar.f3923d = r0Var.getLayoutDirection();
        qVar.f3924e = r0Var.l();
        qVar.f3925f = r0Var.i();
        boolean zO = r0Var.o();
        o3.e eVar = this.f3947b;
        if (zO || vVar.f3950d.f411j == null) {
            vVar.f3952f = 0;
            a0 a0Var = (a0) eVar.g(qVar, new w1.a(j4));
            return new r(a0Var, vVar, vVar.f3952f, a0Var, 1);
        }
        vVar.f3953g = 0;
        a0 a0Var2 = (a0) eVar.g(vVar.f3957k, new w1.a(j4));
        return new r(a0Var2, vVar, vVar.f3953g, a0Var2, 0);
    }
}
