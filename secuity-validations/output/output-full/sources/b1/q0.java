package b1;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q0 implements z0.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f494b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f495c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3.c f496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3.h f497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f498f;

    /* JADX WARN: Multi-variable type inference failed */
    public q0(int i4, int i5, Map map, o3.c cVar, o3.c cVar2, r0 r0Var) {
        this.f493a = i4;
        this.f494b = i5;
        this.f495c = map;
        this.f496d = cVar;
        this.f497e = (p3.h) cVar2;
        this.f498f = r0Var;
    }

    @Override // z0.a0
    public final Map a() {
        return this.f495c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [o3.c, p3.h] */
    @Override // z0.a0
    public final void b() {
        this.f497e.h(this.f498f.f504n);
    }

    @Override // z0.a0
    public final int c() {
        return this.f493a;
    }

    @Override // z0.a0
    public final int d() {
        return this.f494b;
    }

    @Override // z0.a0
    public final o3.c e() {
        return this.f496d;
    }
}
