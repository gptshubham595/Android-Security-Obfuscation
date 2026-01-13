package z0;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f3917c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3.c f3918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f3919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f3920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p3.h f3921g;

    /* JADX WARN: Multi-variable type inference failed */
    public p(int i4, int i5, Map map, o3.c cVar, q qVar, v vVar, o3.c cVar2) {
        this.f3915a = i4;
        this.f3916b = i5;
        this.f3917c = map;
        this.f3918d = cVar;
        this.f3919e = qVar;
        this.f3920f = vVar;
        this.f3921g = (p3.h) cVar2;
    }

    @Override // z0.a0
    public final Map a() {
        return this.f3917c;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [o3.c, p3.h] */
    @Override // z0.a0
    public final void b() {
        b1.r rVar;
        b1.k0 k0Var = this.f3920f.f3950d;
        boolean zO = this.f3919e.o();
        ?? r22 = this.f3921g;
        if (!zO || (rVar = k0Var.F.f378c.Q) == null) {
            r22.h(k0Var.F.f378c.f504n);
        } else {
            r22.h(rVar.f504n);
        }
    }

    @Override // z0.a0
    public final int c() {
        return this.f3915a;
    }

    @Override // z0.a0
    public final int d() {
        return this.f3916b;
    }

    @Override // z0.a0
    public final o3.c e() {
        return this.f3918d;
    }
}
